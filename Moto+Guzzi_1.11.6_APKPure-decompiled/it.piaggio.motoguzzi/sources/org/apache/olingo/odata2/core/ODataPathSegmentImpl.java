package org.apache.olingo.odata2.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.uri.PathSegment;

/* JADX INFO: loaded from: classes5.dex */
public class ODataPathSegmentImpl implements PathSegment {
    private Map<String, List<String>> matrixParameter;
    private String path;

    public ODataPathSegmentImpl(String str, Map<String, List<String>> map) {
        this.path = str;
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                List<String> value = entry.getValue();
                map2.put(entry.getKey(), value == null ? null : Collections.unmodifiableList(new ArrayList(value)));
            }
        }
        this.matrixParameter = Collections.unmodifiableMap(map2);
    }

    @Override // org.apache.olingo.odata2.api.uri.PathSegment
    public String getPath() {
        return this.path;
    }

    @Override // org.apache.olingo.odata2.api.uri.PathSegment
    public Map<String, List<String>> getMatrixParameters() {
        return this.matrixParameter;
    }
}
