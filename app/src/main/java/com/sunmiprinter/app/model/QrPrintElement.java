package com.sunmiprinter.app.model;

import android.graphics.Bitmap;

import com.sunmiprinter.app.utils.QrCodeGenerator;

public class QrPrintElement extends PrintElement {
    private String content;
    private int size;
    private String imagePath;
    private transient Bitmap bitmap;

    public QrPrintElement(String id, int alignment, String content, int size) {
        super(id, alignment);
        this.content = content;
        this.size = size > 0 ? size : 200;
        regenerateBitmap();
    }

    public QrPrintElement(String id, int alignment, String content, int size, String imagePath) {
        super(id, alignment);
        this.content = content;
        this.size = size > 0 ? size : 200;
        this.imagePath = imagePath;
        regenerateBitmap();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
        regenerateBitmap();
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size > 0 ? size : 200;
        regenerateBitmap();
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public Bitmap getBitmap() {
        if (bitmap == null && content != null && !content.isEmpty()) {
            regenerateBitmap();
        }
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public void regenerateBitmap() {
        if (content != null && !content.isEmpty()) {
            int s = size > 0 ? size : 200;
            this.bitmap = QrCodeGenerator.generateQrCode(content, s, s);
        } else {
            this.bitmap = null;
        }
    }

    @Override
    public String getType() {
        return "QR";
    }
}
