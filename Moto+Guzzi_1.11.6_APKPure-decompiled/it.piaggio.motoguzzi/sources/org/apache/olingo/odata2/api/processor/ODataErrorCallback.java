package org.apache.olingo.odata2.api.processor;

import org.apache.olingo.odata2.api.ODataCallback;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;

/* JADX INFO: loaded from: classes5.dex */
public interface ODataErrorCallback extends ODataCallback {
    ODataResponse handleError(ODataErrorContext oDataErrorContext) throws ODataApplicationException;
}
