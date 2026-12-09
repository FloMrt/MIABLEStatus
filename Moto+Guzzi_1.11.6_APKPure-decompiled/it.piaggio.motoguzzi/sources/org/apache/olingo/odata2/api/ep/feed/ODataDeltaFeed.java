package org.apache.olingo.odata2.api.ep.feed;

import java.util.List;
import org.apache.olingo.odata2.api.ep.entry.DeletedEntryMetadata;

/* JADX INFO: loaded from: classes5.dex */
public interface ODataDeltaFeed extends ODataFeed {
    List<DeletedEntryMetadata> getDeletedEntries();
}
