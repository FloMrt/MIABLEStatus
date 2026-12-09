package org.apache.olingo.odata2.api.edm;

import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmFunctionImport extends EdmMappable, EdmNamed, EdmAnnotatable {
    EdmEntityContainer getEntityContainer() throws EdmException;

    EdmEntitySet getEntitySet() throws EdmException;

    String getHttpMethod() throws EdmException;

    EdmParameter getParameter(String str) throws EdmException;

    Collection<String> getParameterNames() throws EdmException;

    EdmTyped getReturnType() throws EdmException;
}
