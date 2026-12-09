package org.apache.olingo.odata2.api.ep.callback;

import org.apache.olingo.odata2.api.ODataCallback;

/* JADX INFO: loaded from: classes5.dex */
public interface TombstoneCallback extends ODataCallback {
    public static final String CALLBACK_KEY_TOMBSTONE = "~tombstoneCallback";
    public static final String NAMESPACE_TOMBSTONE = "http://purl.org/atompub/tombstones/1.0";
    public static final String PREFIX_TOMBSTONE = "at";

    @Deprecated
    public static final String REL_DELTA = "delta";

    TombstoneCallbackResult getTombstoneCallbackResult();
}
