package org.apache.olingo.odata2.api.uri;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface PathSegment {
    Map<String, List<String>> getMatrixParameters();

    String getPath();
}
