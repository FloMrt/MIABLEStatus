package com.here.sdk.core.engine;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
interface AssetsLoader {
    boolean checkAssetAvailability(String str);

    String getAssetsPath();

    List<String> getSubfolderNames(String str);

    String loadAsset(String str);

    byte[] loadAssetBlob(String str);
}
