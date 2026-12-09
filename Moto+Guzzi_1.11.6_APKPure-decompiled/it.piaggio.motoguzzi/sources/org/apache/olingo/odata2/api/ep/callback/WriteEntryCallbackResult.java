package org.apache.olingo.odata2.api.ep.callback;

import java.util.Map;
import org.apache.olingo.odata2.api.ep.EntityProviderWriteProperties;

/* JADX INFO: loaded from: classes5.dex */
public class WriteEntryCallbackResult {
    EntityProviderWriteProperties inlineProperties;
    Map<String, Object> oneEntryData;

    public EntityProviderWriteProperties getInlineProperties() {
        return this.inlineProperties;
    }

    public void setInlineProperties(EntityProviderWriteProperties entityProviderWriteProperties) {
        this.inlineProperties = entityProviderWriteProperties;
    }

    public Map<String, Object> getEntryData() {
        return this.oneEntryData;
    }

    public void setEntryData(Map<String, Object> map) {
        this.oneEntryData = map;
    }
}
