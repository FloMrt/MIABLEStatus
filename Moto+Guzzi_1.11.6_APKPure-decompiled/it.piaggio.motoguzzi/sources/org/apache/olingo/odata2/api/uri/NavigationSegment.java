package org.apache.olingo.odata2.api.uri;

import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;

/* JADX INFO: loaded from: classes5.dex */
public interface NavigationSegment {
    EdmEntitySet getEntitySet();

    List<KeyPredicate> getKeyPredicates();

    EdmNavigationProperty getNavigationProperty();
}
