package com.otaliastudios.cameraview.controls;

/* JADX INFO: loaded from: classes4.dex */
public enum Mode implements Control {
    PICTURE(0),
    VIDEO(1);

    private int value;
    static final Mode DEFAULT = PICTURE;

    Mode(int i) {
        this.value = i;
    }

    int value() {
        return this.value;
    }

    static Mode fromValue(int i) {
        for (Mode mode : values()) {
            if (mode.value() == i) {
                return mode;
            }
        }
        return DEFAULT;
    }
}
