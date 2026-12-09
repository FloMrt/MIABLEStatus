package com.here.sdk.core.engine;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class DesiredCatalog {
    public CatalogIdentifier id;

    private static native DesiredCatalog make(String str, CatalogVersionHint catalogVersionHint);

    public DesiredCatalog(String str, CatalogVersionHint catalogVersionHint) {
        this.id = make(str, catalogVersionHint).id;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof DesiredCatalog) {
            return Objects.equals(this.id, ((DesiredCatalog) obj).id);
        }
        return false;
    }

    public int hashCode() {
        CatalogIdentifier catalogIdentifier = this.id;
        return 217 + (catalogIdentifier != null ? catalogIdentifier.hashCode() : 0);
    }
}
