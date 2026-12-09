package javax.ws.rs.core;

import java.io.IOException;
import java.io.OutputStream;
import javax.ws.rs.WebApplicationException;

/* JADX INFO: loaded from: classes5.dex */
public interface StreamingOutput {
    void write(OutputStream outputStream) throws WebApplicationException, IOException;
}
