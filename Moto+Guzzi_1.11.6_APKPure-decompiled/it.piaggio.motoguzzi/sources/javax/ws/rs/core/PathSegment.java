package javax.ws.rs.core;

/* JADX INFO: loaded from: classes5.dex */
public interface PathSegment {
    MultivaluedMap<String, String> getMatrixParameters();

    String getPath();
}
