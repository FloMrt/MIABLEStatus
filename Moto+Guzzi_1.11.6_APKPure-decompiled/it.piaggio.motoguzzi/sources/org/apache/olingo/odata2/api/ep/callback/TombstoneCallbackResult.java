package org.apache.olingo.odata2.api.ep.callback;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class TombstoneCallbackResult {
    private List<Map<String, Object>> deletedEntriesData;
    private String deltaLink;

    public List<Map<String, Object>> getDeletedEntriesData() {
        return this.deletedEntriesData;
    }

    public void setDeletedEntriesData(List<Map<String, Object>> list) {
        this.deletedEntriesData = list;
    }

    public String getDeltaLink() {
        return this.deltaLink;
    }

    public void setDeltaLink(String str) {
        this.deltaLink = str;
    }
}
