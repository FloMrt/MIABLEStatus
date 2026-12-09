package org.apache.olingo.odata2.api.servicedocument;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ExtensionElement {
    List<ExtensionAttribute> getAttributes();

    List<ExtensionElement> getElements();

    String getName();

    String getNamespace();

    String getPrefix();

    String getText();
}
