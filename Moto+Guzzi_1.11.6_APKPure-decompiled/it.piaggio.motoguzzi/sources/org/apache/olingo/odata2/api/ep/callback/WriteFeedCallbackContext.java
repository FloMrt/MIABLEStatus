package org.apache.olingo.odata2.api.ep.callback;

import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public class WriteFeedCallbackContext extends WriteCallbackContext {
    private URI selfLink;

    public void setSelfLink(URI uri) {
        this.selfLink = uri;
    }

    public URI getSelfLink() {
        return this.selfLink;
    }
}
