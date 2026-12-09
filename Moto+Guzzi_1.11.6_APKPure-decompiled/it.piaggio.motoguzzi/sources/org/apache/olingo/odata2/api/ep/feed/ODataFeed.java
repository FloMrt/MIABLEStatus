package org.apache.olingo.odata2.api.ep.feed;

import java.util.List;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;

/* JADX INFO: loaded from: classes5.dex */
public interface ODataFeed {
    List<ODataEntry> getEntries();

    FeedMetadata getFeedMetadata();
}
