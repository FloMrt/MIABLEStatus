package org.apache.olingo.odata2.api.uri;

import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmProperty;

/* JADX INFO: loaded from: classes5.dex */
public interface SelectItem {
    List<NavigationPropertySegment> getNavigationPropertySegments();

    EdmProperty getProperty();

    boolean isStar();
}
