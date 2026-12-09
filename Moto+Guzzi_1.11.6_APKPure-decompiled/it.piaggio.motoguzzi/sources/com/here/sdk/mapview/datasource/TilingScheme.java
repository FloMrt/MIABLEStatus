package com.here.sdk.mapview.datasource;

/* JADX INFO: loaded from: classes4.dex */
public enum TilingScheme {
    HALF_QUAD_TREE_IDENTITY(0),
    HALF_QUAD_TREE_MERCATOR(1),
    HALF_QUAD_TREE_EQUIRECTANGULAR(2),
    QUAD_TREE_IDENTITY(3),
    QUAD_TREE_MERCATOR(4),
    QUAD_TREE_EQUIRECTANGULAR(5);

    public final int value;

    TilingScheme(int i) {
        this.value = i;
    }
}
