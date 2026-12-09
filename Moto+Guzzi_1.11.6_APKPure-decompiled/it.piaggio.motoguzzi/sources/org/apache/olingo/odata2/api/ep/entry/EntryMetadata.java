package org.apache.olingo.odata2.api.ep.entry;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface EntryMetadata {
    List<String> getAssociationUris(String str);

    String getEtag();

    String getId();

    String getUri();
}
