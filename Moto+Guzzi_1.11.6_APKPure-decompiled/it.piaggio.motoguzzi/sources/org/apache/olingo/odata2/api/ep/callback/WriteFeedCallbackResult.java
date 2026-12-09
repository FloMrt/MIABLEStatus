package org.apache.olingo.odata2.api.ep.callback;

import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.ep.EntityProviderWriteProperties;

/* JADX INFO: loaded from: classes5.dex */
public class WriteFeedCallbackResult {
    List<Map<String, Object>> feedData;
    EntityProviderWriteProperties inlineProperties;

    public EntityProviderWriteProperties getInlineProperties() {
        return this.inlineProperties;
    }

    public void setInlineProperties(EntityProviderWriteProperties entityProviderWriteProperties) {
        this.inlineProperties = entityProviderWriteProperties;
    }

    public List<Map<String, Object>> getFeedData() {
        return this.feedData;
    }

    public void setFeedData(List<Map<String, Object>> list) {
        this.feedData = list;
    }
}
