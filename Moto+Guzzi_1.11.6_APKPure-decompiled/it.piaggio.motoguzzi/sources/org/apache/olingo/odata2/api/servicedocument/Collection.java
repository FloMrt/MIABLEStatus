package org.apache.olingo.odata2.api.servicedocument;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface Collection {
    List<Accept> getAcceptElements();

    List<Categories> getCategories();

    CommonAttributes getCommonAttributes();

    List<ExtensionElement> getExtesionElements();

    String getHref();

    Title getTitle();
}
