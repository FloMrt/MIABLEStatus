package com.otaliastudios.cameraview.filter;

/* JADX INFO: loaded from: classes4.dex */
public final class NoFilter extends BaseFilter {
    @Override // com.otaliastudios.cameraview.filter.Filter
    public String getFragmentShader() {
        return createDefaultFragmentShader();
    }
}
