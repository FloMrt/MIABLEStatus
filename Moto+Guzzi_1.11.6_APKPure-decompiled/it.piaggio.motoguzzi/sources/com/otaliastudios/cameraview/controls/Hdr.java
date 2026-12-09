package com.otaliastudios.cameraview.controls;

/* JADX INFO: loaded from: classes4.dex */
public enum Hdr implements Control {
    OFF(0),
    ON(1);

    private int value;
    static final Hdr DEFAULT = OFF;

    Hdr(int i) {
        this.value = i;
    }

    int value() {
        return this.value;
    }

    static Hdr fromValue(int i) {
        for (Hdr hdr : values()) {
            if (hdr.value() == i) {
                return hdr;
            }
        }
        return DEFAULT;
    }
}
