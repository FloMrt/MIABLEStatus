package com.otaliastudios.cameraview.filter;

/* JADX INFO: loaded from: classes4.dex */
public interface Filter {
    Filter copy();

    void draw(long j, float[] fArr);

    String getFragmentShader();

    String getVertexShader();

    void onCreate(int i);

    void onDestroy();

    void setSize(int i, int i2);
}
