package org.apache.olingo.odata2.core.ep.entry;

import java.util.Map;
import org.apache.olingo.odata2.api.ep.entry.EntryMetadata;
import org.apache.olingo.odata2.api.ep.entry.MediaMetadata;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;
import org.apache.olingo.odata2.api.uri.ExpandSelectTreeNode;
import org.apache.olingo.odata2.core.uri.ExpandSelectTreeNodeImpl;

/* JADX INFO: loaded from: classes5.dex */
public class ODataEntryImpl implements ODataEntry {
    private boolean containsInlineEntry;
    private final Map<String, Object> data;
    private final EntryMetadata entryMetadata;
    private final ExpandSelectTreeNode expandSelectTree;
    private final MediaMetadata mediaMetadata;

    public ODataEntryImpl(Map<String, Object> map, MediaMetadata mediaMetadata, EntryMetadata entryMetadata, ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl) {
        this(map, mediaMetadata, entryMetadata, expandSelectTreeNodeImpl, false);
    }

    public ODataEntryImpl(Map<String, Object> map, MediaMetadata mediaMetadata, EntryMetadata entryMetadata, ExpandSelectTreeNode expandSelectTreeNode, boolean z) {
        this.data = map;
        this.entryMetadata = entryMetadata;
        this.mediaMetadata = mediaMetadata;
        this.expandSelectTree = expandSelectTreeNode;
        this.containsInlineEntry = z;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.ODataEntry
    public Map<String, Object> getProperties() {
        return this.data;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.ODataEntry
    public MediaMetadata getMediaMetadata() {
        return this.mediaMetadata;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.ODataEntry
    public EntryMetadata getMetadata() {
        return this.entryMetadata;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.ODataEntry
    public boolean containsInlineEntry() {
        return this.containsInlineEntry;
    }

    @Override // org.apache.olingo.odata2.api.ep.entry.ODataEntry
    public ExpandSelectTreeNode getExpandSelectTree() {
        return this.expandSelectTree;
    }

    public void setContainsInlineEntry(boolean z) {
        this.containsInlineEntry = z;
    }

    public String toString() {
        return "ODataEntryImpl [data=" + this.data + ", entryMetadata=" + this.entryMetadata + ", mediaMetadata=" + this.mediaMetadata + ", expandSelectTree=" + this.expandSelectTree + ", containsInlineEntry=" + this.containsInlineEntry + "]";
    }
}
