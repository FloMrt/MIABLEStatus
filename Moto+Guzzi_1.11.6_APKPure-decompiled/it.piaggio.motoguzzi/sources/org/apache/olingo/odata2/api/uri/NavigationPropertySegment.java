package org.apache.olingo.odata2.api.uri;

import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;

/* JADX INFO: loaded from: classes5.dex */
public interface NavigationPropertySegment {
    EdmNavigationProperty getNavigationProperty();

    EdmEntitySet getTargetEntitySet();
}
