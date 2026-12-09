package org.apache.olingo.odata2.api.ep.callback;

import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;

/* JADX INFO: loaded from: classes5.dex */
public class ReadEntryResult extends ReadResult {
    private final ODataEntry entry;
    private final String parentEntryId;

    @Override // org.apache.olingo.odata2.api.ep.callback.ReadResult
    public boolean isFeed() {
        return false;
    }

    public ReadEntryResult(EntityProviderReadProperties entityProviderReadProperties, EdmNavigationProperty edmNavigationProperty, ODataEntry oDataEntry, String str) {
        super(entityProviderReadProperties, edmNavigationProperty);
        this.entry = oDataEntry;
        this.parentEntryId = str;
    }

    @Override // org.apache.olingo.odata2.api.ep.callback.ReadResult
    public ODataEntry getResult() {
        return this.entry;
    }

    @Override // org.apache.olingo.odata2.api.ep.callback.ReadResult
    public String toString() {
        return super.toString() + "\n\t" + this.entry.toString();
    }

    public String getParentEntryId() {
        return this.parentEntryId;
    }
}
