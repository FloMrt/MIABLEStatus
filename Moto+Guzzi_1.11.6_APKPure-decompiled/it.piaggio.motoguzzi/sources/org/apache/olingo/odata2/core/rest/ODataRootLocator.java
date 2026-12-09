package org.apache.olingo.odata2.core.rest;

import java.util.List;
import javax.servlet.ServletConfig;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Encoded;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.PathSegment;
import javax.ws.rs.core.Request;
import javax.ws.rs.core.UriInfo;
import org.apache.olingo.odata2.api.ODataServiceFactory;
import org.apache.olingo.odata2.api.exception.ODataBadRequestException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;
import org.apache.olingo.odata2.core.rest.app.AbstractODataApplication;

/* JADX INFO: loaded from: classes5.dex */
@Path("/")
public class ODataRootLocator {

    @Context
    private Application app;

    @Context
    private HttpHeaders httpHeaders;

    @Context
    private Request request;

    @Context
    private ServletConfig servletConfig;

    @Context
    private HttpServletRequest servletRequest;

    @Context
    private UriInfo uriInfo;

    @Path("/{pathSegments: .*}")
    public Object handleRequest(@PathParam("pathSegments") @Encoded List<PathSegment> list, @HeaderParam("X-HTTP-Method") String str, @HeaderParam("X-HTTP-Method-Override") String str2) throws IllegalAccessException, ODataException, InstantiationException, ClassNotFoundException {
        if (str != null && str2 != null && !str.equalsIgnoreCase(str2)) {
            throw new ODataBadRequestException(ODataBadRequestException.AMBIGUOUS_XMETHOD);
        }
        if (this.servletRequest.getPathInfo() == null) {
            return handleRedirect();
        }
        ODataServiceFactory serviceFactory = getServiceFactory();
        int pathSplit = getPathSplit();
        SubLocatorParameter subLocatorParameter = new SubLocatorParameter();
        subLocatorParameter.setServiceFactory(serviceFactory);
        subLocatorParameter.setPathSegments(list);
        subLocatorParameter.setHttpHeaders(this.httpHeaders);
        subLocatorParameter.setUriInfo(this.uriInfo);
        subLocatorParameter.setRequest(this.request);
        subLocatorParameter.setServletRequest(this.servletRequest);
        subLocatorParameter.setPathSplit(pathSplit);
        return ODataSubLocator.create(subLocatorParameter);
    }

    public ODataServiceFactory getServiceFactory() {
        return createServiceFactoryFromContext(this.app, this.servletRequest, this.servletConfig);
    }

    public int getPathSplit() {
        String initParameter = this.servletConfig.getInitParameter(ODataServiceFactory.PATH_SPLIT_LABEL);
        if (initParameter != null) {
            return Integer.parseInt(initParameter);
        }
        return 0;
    }

    public static ODataServiceFactory createServiceFactoryFromContext(Application application, HttpServletRequest httpServletRequest, ServletConfig servletConfig) {
        Class cls;
        try {
            if (application instanceof AbstractODataApplication) {
                cls = ((AbstractODataApplication) application).getServiceFactoryClass();
            } else {
                String initParameter = servletConfig.getInitParameter(ODataServiceFactory.FACTORY_LABEL);
                if (initParameter == null) {
                    throw new ODataRuntimeException("Servlet config missing: org.apache.olingo.odata2.service.factory");
                }
                ClassLoader classLoader = (ClassLoader) httpServletRequest.getAttribute(ODataServiceFactory.FACTORY_CLASSLOADER_LABEL);
                if (classLoader == null) {
                    cls = Class.forName(initParameter);
                } else {
                    cls = Class.forName(initParameter, true, classLoader);
                }
            }
            return (ODataServiceFactory) cls.newInstance();
        } catch (Exception e) {
            throw new ODataRuntimeException("Exception during ODataServiceFactory creation occured.", e);
        }
    }

    private Object handleRedirect() {
        return new ODataRedirectLocator();
    }
}
