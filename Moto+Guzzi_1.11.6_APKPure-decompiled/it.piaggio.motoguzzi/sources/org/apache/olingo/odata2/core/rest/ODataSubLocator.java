package org.apache.olingo.odata2.core.rest;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.HEAD;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.OPTIONS;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.core.Response;
import org.apache.olingo.odata2.api.ODataService;
import org.apache.olingo.odata2.api.ODataServiceFactory;
import org.apache.olingo.odata2.api.commons.ODataHttpMethod;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataInternalServerErrorException;
import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.exception.ODataNotImplementedException;
import org.apache.olingo.odata2.api.processor.ODataContext;
import org.apache.olingo.odata2.api.processor.ODataRequest;
import org.apache.olingo.odata2.core.ODataContextImpl;
import org.apache.olingo.odata2.core.ODataRequestHandler;

/* JADX INFO: loaded from: classes5.dex */
public final class ODataSubLocator {
    private HttpServletRequest httpRequest;
    private ODataRequest request;
    private ODataServiceFactory serviceFactory;

    @GET
    public Response handleGet() throws ODataException {
        return handle(ODataHttpMethod.GET);
    }

    @PUT
    public Response handlePut() throws ODataException {
        return handle(ODataHttpMethod.PUT);
    }

    @PATCH
    public Response handlePatch() throws ODataException {
        return handle(ODataHttpMethod.PATCH);
    }

    @MERGE
    public Response handleMerge() throws ODataException {
        return handle(ODataHttpMethod.MERGE);
    }

    @DELETE
    public Response handleDelete() throws ODataException {
        return handle(ODataHttpMethod.DELETE);
    }

    @POST
    public Response handlePost(@HeaderParam("X-HTTP-Method") String str) throws ODataException {
        if (str == null) {
            return handle(ODataHttpMethod.POST);
        }
        if ("MERGE".equals(str)) {
            return handle(ODataHttpMethod.MERGE);
        }
        if ("PATCH".equals(str)) {
            return handle(ODataHttpMethod.PATCH);
        }
        if (HttpMethod.DELETE.equals(str)) {
            return handle(ODataHttpMethod.DELETE);
        }
        if (HttpMethod.PUT.equals(str)) {
            return handle(ODataHttpMethod.PUT);
        }
        if (HttpMethod.GET.equals(str)) {
            return handle(ODataHttpMethod.GET);
        }
        if (HttpMethod.POST.equals(str)) {
            return handle(ODataHttpMethod.POST);
        }
        if (HttpMethod.HEAD.equals(str)) {
            return handleHead();
        }
        if (HttpMethod.OPTIONS.equals(str)) {
            return handleOptions();
        }
        return returnNotImplementedResponse(ODataNotImplementedException.TUNNELING);
    }

    private Response returnNotImplementedResponse(MessageReference messageReference) {
        return returnException(new ODataNotImplementedException(messageReference));
    }

    private Response returnException(ODataMessageException oDataMessageException) {
        ODataContextImpl oDataContextImpl = new ODataContextImpl(this.request, this.serviceFactory);
        oDataContextImpl.setRequest(this.request);
        oDataContextImpl.setAcceptableLanguages(this.request.getAcceptableLanguages());
        oDataContextImpl.setPathInfo(this.request.getPathInfo());
        oDataContextImpl.setServiceFactory(this.serviceFactory);
        oDataContextImpl.setParameter(ODataContext.HTTP_SERVLET_REQUEST_OBJECT, this.httpRequest);
        return RestUtil.convertResponse(new ODataExceptionWrapper(oDataContextImpl, this.request.getQueryParameters(), this.request.getAcceptHeaders()).wrapInExceptionResponse(oDataMessageException));
    }

    private Response returnNoServiceResponse(MessageReference messageReference) {
        return returnException(new ODataInternalServerErrorException(messageReference));
    }

    @OPTIONS
    public Response handleOptions() throws ODataException {
        return returnNotImplementedResponse(ODataNotImplementedException.COMMON);
    }

    @HEAD
    public Response handleHead() throws ODataException {
        return handleGet();
    }

    private Response handle(ODataHttpMethod oDataHttpMethod) throws ODataException {
        this.request = ODataRequest.fromRequest(this.request).method(oDataHttpMethod).build();
        ODataContextImpl oDataContextImpl = new ODataContextImpl(this.request, this.serviceFactory);
        oDataContextImpl.setParameter(ODataContext.HTTP_SERVLET_REQUEST_OBJECT, this.httpRequest);
        ODataService oDataServiceCreateService = this.serviceFactory.createService(oDataContextImpl);
        if (oDataServiceCreateService == null) {
            return returnNoServiceResponse(ODataInternalServerErrorException.NOSERVICE);
        }
        oDataServiceCreateService.getProcessor().setContext(oDataContextImpl);
        oDataContextImpl.setService(oDataServiceCreateService);
        return RestUtil.convertResponse(new ODataRequestHandler(this.serviceFactory, oDataServiceCreateService, oDataContextImpl).handle(this.request));
    }

    public static ODataSubLocator create(SubLocatorParameter subLocatorParameter) throws ODataException {
        ODataSubLocator oDataSubLocator = new ODataSubLocator();
        oDataSubLocator.serviceFactory = subLocatorParameter.getServiceFactory();
        oDataSubLocator.request = ODataRequest.acceptableLanguages(subLocatorParameter.getHttpHeaders().getAcceptableLanguages()).httpMethod(subLocatorParameter.getServletRequest().getMethod()).acceptHeaders(RestUtil.extractAcceptHeaders(subLocatorParameter)).body(RestUtil.contentAsStream(RestUtil.extractRequestContent(subLocatorParameter))).pathInfo(RestUtil.buildODataPathInfo(subLocatorParameter)).allQueryParameters(subLocatorParameter.getUriInfo().getQueryParameters()).requestHeaders(subLocatorParameter.getHttpHeaders().getRequestHeaders()).contentType(RestUtil.extractRequestContentType(subLocatorParameter).toContentTypeString()).build();
        oDataSubLocator.httpRequest = subLocatorParameter.getServletRequest();
        return oDataSubLocator;
    }

    private ODataSubLocator() {
    }
}
