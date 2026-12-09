package org.apache.olingo.odata2.core.rest;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.PathSegment;
import javax.ws.rs.core.Request;
import javax.ws.rs.core.UriInfo;
import org.apache.olingo.odata2.api.ODataServiceFactory;

/* JADX INFO: loaded from: classes5.dex */
public class SubLocatorParameter {
    private HttpHeaders httpHeaders;
    private List<PathSegment> pathSegments;
    private int pathSplit;
    private Request request;
    private ODataServiceFactory serviceFactory;
    private HttpServletRequest servletRequest;
    private UriInfo uriInfo;

    public ODataServiceFactory getServiceFactory() {
        return this.serviceFactory;
    }

    public void setServiceFactory(ODataServiceFactory oDataServiceFactory) {
        this.serviceFactory = oDataServiceFactory;
    }

    public List<PathSegment> getPathSegments() {
        return this.pathSegments;
    }

    public void setPathSegments(List<PathSegment> list) {
        this.pathSegments = list;
    }

    public HttpHeaders getHttpHeaders() {
        return this.httpHeaders;
    }

    public void setHttpHeaders(HttpHeaders httpHeaders) {
        this.httpHeaders = httpHeaders;
    }

    public UriInfo getUriInfo() {
        return this.uriInfo;
    }

    public void setUriInfo(UriInfo uriInfo) {
        this.uriInfo = uriInfo;
    }

    public Request getRequest() {
        return this.request;
    }

    public void setRequest(Request request) {
        this.request = request;
    }

    public int getPathSplit() {
        return this.pathSplit;
    }

    public void setPathSplit(int i) {
        this.pathSplit = i;
    }

    public void setServletRequest(HttpServletRequest httpServletRequest) {
        this.servletRequest = httpServletRequest;
    }

    public HttpServletRequest getServletRequest() {
        return this.servletRequest;
    }
}
