package org.apache.olingo.odata2.core.ep.entry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.ep.entry.EntryMetadata;

/* JADX INFO: loaded from: classes5.dex */
public class EntryMetadataImpl implements EntryMetadata {
    private Map<String, List<String>> associationUris = new HashMap();
    private String etag;
    private String id;
    private String uri;

    @Override // org.apache.olingo.odata2.api.ep.entry.EntryMetadata
    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.EntryMetadata
    public String getEtag() {
        return this.etag;
    }

    public void setEtag(String str) {
        this.etag = str;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.EntryMetadata
    public String getUri() {
        return this.uri;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.EntryMetadata
    public List<String> getAssociationUris(String str) {
        List<String> list = this.associationUris.get(str);
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return Collections.unmodifiableList(list);
    }

    public void putAssociationUri(String str, String str2) {
        List<String> arrayList = this.associationUris.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(str2);
        this.associationUris.put(str, arrayList);
    }

    public String toString() {
        return "EntryMetadataImpl [id=" + this.id + ", etag=" + this.etag + ", uri=" + this.uri + ", associationUris=" + this.associationUris + "]";
    }
}
