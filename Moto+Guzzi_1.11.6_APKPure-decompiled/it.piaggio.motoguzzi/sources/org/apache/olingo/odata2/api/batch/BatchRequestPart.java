package org.apache.olingo.odata2.api.batch;

import java.util.List;
import org.apache.olingo.odata2.api.processor.ODataRequest;

/* JADX INFO: loaded from: classes5.dex */
public interface BatchRequestPart extends BatchParserResult {
    List<ODataRequest> getRequests();

    boolean isChangeSet();
}
