package org.apache.olingo.odata2.core.batch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchRequestPart;
import org.apache.olingo.odata2.api.processor.ODataRequest;

/* JADX INFO: loaded from: classes5.dex */
public class BatchRequestPartImpl implements BatchRequestPart {
    private boolean isChangeSet;
    private List<ODataRequest> requests;

    public BatchRequestPartImpl() {
        this.requests = new ArrayList();
    }

    public BatchRequestPartImpl(boolean z, List<ODataRequest> list) {
        new ArrayList();
        this.isChangeSet = z;
        this.requests = list;
    }

    @Override // org.apache.olingo.odata2.api.batch.BatchRequestPart
    public boolean isChangeSet() {
        return this.isChangeSet;
    }

    public void setChangeSet(boolean z) {
        this.isChangeSet = z;
    }

    @Override // org.apache.olingo.odata2.api.batch.BatchRequestPart
    public List<ODataRequest> getRequests() {
        return Collections.unmodifiableList(this.requests);
    }

    public void setRequests(List<ODataRequest> list) {
        this.requests = list;
    }
}
