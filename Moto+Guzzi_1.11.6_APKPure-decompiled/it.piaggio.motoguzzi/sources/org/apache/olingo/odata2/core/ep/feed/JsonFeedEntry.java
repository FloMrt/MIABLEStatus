package org.apache.olingo.odata2.core.ep.feed;

import org.apache.olingo.odata2.api.ep.entry.DeletedEntryMetadata;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;

/* JADX INFO: loaded from: classes5.dex */
public class JsonFeedEntry {
    private final DeletedEntryMetadata deletedEntryMetadata;
    private final ODataEntry oDataEntry;

    public JsonFeedEntry(ODataEntry oDataEntry) {
        this.oDataEntry = oDataEntry;
        this.deletedEntryMetadata = null;
    }

    public JsonFeedEntry(DeletedEntryMetadata deletedEntryMetadata) {
        this.deletedEntryMetadata = deletedEntryMetadata;
        this.oDataEntry = null;
    }

    public boolean isODataEntry() {
        return this.oDataEntry != null;
    }

    public ODataEntry getODataEntry() {
        return this.oDataEntry;
    }

    public boolean isDeletedEntry() {
        return this.deletedEntryMetadata != null;
    }

    public DeletedEntryMetadata getDeletedEntryMetadata() {
        return this.deletedEntryMetadata;
    }

    public String toString() {
        return "JsonFeedEntry [oDataEntry=" + this.oDataEntry + ", deletedEntryMetadata=" + this.deletedEntryMetadata + "]";
    }
}
