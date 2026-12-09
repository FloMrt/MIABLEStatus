package org.apache.olingo.odata2.core.rest;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.PathSegment;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;
import javax.ws.rs.core.UriInfo;
import org.apache.olingo.odata2.api.exception.ODataBadRequestException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataNotFoundException;
import org.apache.olingo.odata2.api.exception.ODataUnsupportedMediaTypeException;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.ODataPathSegmentImpl;
import org.apache.olingo.odata2.core.PathInfoImpl;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.commons.Decoder;

/* JADX INFO: loaded from: classes5.dex */
public class RestUtil {
    public static Response convertResponse(ODataResponse oDataResponse) {
        return convertResponse(oDataResponse, false);
    }

    public static Response convertResponse(ODataResponse oDataResponse, boolean z) {
        try {
            Response.ResponseBuilder responseBuilderStatus = Response.noContent().status(oDataResponse.getStatus().getStatusCode());
            if (!z) {
                responseBuilderStatus.entity(oDataResponse.getEntity());
            }
            for (String str : oDataResponse.getHeaderNames()) {
                responseBuilderStatus = responseBuilderStatus.header(str, oDataResponse.getHeader(str));
            }
            return responseBuilderStatus.build();
        } catch (RuntimeException e) {
            if (oDataResponse != null) {
                try {
                    oDataResponse.close();
                } catch (IOException unused) {
                    throw e;
                }
            }
            throw e;
        }
    }

    private static String getSafeHeader(String str, HttpHeaders httpHeaders) {
        List<String> requestHeader = httpHeaders.getRequestHeader(str);
        if (requestHeader == null || requestHeader.isEmpty()) {
            return null;
        }
        return requestHeader.get(0);
    }

    public static ContentType extractRequestContentType(SubLocatorParameter subLocatorParameter) throws ODataUnsupportedMediaTypeException {
        String safeHeader = getSafeHeader("Content-Type", subLocatorParameter.getHttpHeaders());
        if (safeHeader == null || safeHeader.isEmpty()) {
            return ContentType.APPLICATION_OCTET_STREAM;
        }
        if (ContentType.isParseable(safeHeader)) {
            return ContentType.create(safeHeader);
        }
        throw new ODataUnsupportedMediaTypeException(ODataUnsupportedMediaTypeException.NOT_SUPPORTED_CONTENT_TYPE.addContent(safeHeader));
    }

    public static ServletInputStream extractRequestContent(SubLocatorParameter subLocatorParameter) throws ODataException {
        try {
            return subLocatorParameter.getServletRequest().getInputStream();
        } catch (IOException e) {
            throw new ODataException("Error getting request content as ServletInputStream.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> InputStream contentAsStream(T t) throws ODataException {
        if (t == 0) {
            throw new ODataBadRequestException(ODataBadRequestException.COMMON);
        }
        if (t instanceof InputStream) {
            return (InputStream) t;
        }
        if (t instanceof String) {
            try {
                return new ByteArrayInputStream(((String) t).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                throw new ODataBadRequestException(ODataBadRequestException.COMMON, e);
            }
        }
        throw new ODataBadRequestException(ODataBadRequestException.COMMON);
    }

    public static List<String> extractAcceptHeaders(SubLocatorParameter subLocatorParameter) throws ODataBadRequestException {
        List<String> requestHeader = subLocatorParameter.getHttpHeaders().getRequestHeader("Accept");
        LinkedList linkedList = new LinkedList();
        if (requestHeader != null) {
            Iterator<String> it2 = requestHeader.iterator();
            while (it2.hasNext()) {
                for (String str : it2.next().split(",")) {
                    linkedList.add(str.trim());
                }
            }
        }
        ContentType.sortForQParameter(linkedList);
        return linkedList;
    }

    public static Map<String, String> extractRequestHeaders(HttpHeaders httpHeaders) {
        MultivaluedMap<String, String> requestHeaders = httpHeaders.getRequestHeaders();
        HashMap map = new HashMap();
        for (String str : requestHeaders.keySet()) {
            String safeHeader = getSafeHeader(str, httpHeaders);
            if (safeHeader != null && !"".equals(safeHeader)) {
                map.put(str, safeHeader);
            }
        }
        return map;
    }

    public static PathInfoImpl buildODataPathInfo(SubLocatorParameter subLocatorParameter) throws ODataException {
        PathInfoImpl pathInfoImplSplitPath = splitPath(subLocatorParameter);
        pathInfoImplSplitPath.setServiceRoot(buildBaseUri(subLocatorParameter.getUriInfo(), subLocatorParameter.getServletRequest(), pathInfoImplSplitPath.getPrecedingSegments()));
        pathInfoImplSplitPath.setRequestUri(buildRequestUri(subLocatorParameter.getServletRequest()));
        return pathInfoImplSplitPath;
    }

    private static PathInfoImpl splitPath(SubLocatorParameter subLocatorParameter) throws ODataException {
        List<PathSegment> listSubList;
        List<PathSegment> listSubList2;
        PathInfoImpl pathInfoImpl = new PathInfoImpl();
        if (subLocatorParameter.getPathSplit() == 0) {
            listSubList = Collections.EMPTY_LIST;
            listSubList2 = subLocatorParameter.getPathSegments();
        } else {
            if (subLocatorParameter.getPathSegments().size() < subLocatorParameter.getPathSplit()) {
                throw new ODataBadRequestException(ODataBadRequestException.URLTOOSHORT);
            }
            listSubList = subLocatorParameter.getPathSegments().subList(0, subLocatorParameter.getPathSplit());
            listSubList2 = subLocatorParameter.getPathSegments().subList(subLocatorParameter.getPathSplit(), subLocatorParameter.getPathSegments().size());
        }
        pathInfoImpl.setPrecedingPathSegment(convertPathSegmentList(listSubList));
        ArrayList arrayList = new ArrayList();
        for (PathSegment pathSegment : listSubList2) {
            if (pathSegment.getMatrixParameters() == null || pathSegment.getMatrixParameters().isEmpty()) {
                arrayList.add(new ODataPathSegmentImpl(pathSegment.getPath(), null));
            } else {
                throw new ODataNotFoundException(ODataNotFoundException.MATRIX.addContent(pathSegment.getMatrixParameters().keySet(), pathSegment.getPath()));
            }
        }
        pathInfoImpl.setODataPathSegment(arrayList);
        return pathInfoImpl;
    }

    private static URI buildBaseUri(UriInfo uriInfo, HttpServletRequest httpServletRequest, List<org.apache.olingo.odata2.api.uri.PathSegment> list) throws ODataException {
        try {
            UriBuilder uriBuilderFromUri = UriBuilder.fromUri(uriInfo.getBaseUri().getPath());
            for (org.apache.olingo.odata2.api.uri.PathSegment pathSegment : list) {
                uriBuilderFromUri = uriBuilderFromUri.path(pathSegment.getPath());
                for (String str : pathSegment.getMatrixParameters().keySet()) {
                    uriBuilderFromUri = uriBuilderFromUri.matrixParam(str, pathSegment.getMatrixParameters().get(str).toArray());
                }
            }
            uriBuilderFromUri.host(httpServletRequest.getServerName()).port(httpServletRequest.getServerPort());
            uriBuilderFromUri.scheme(httpServletRequest.getScheme());
            String string = uriBuilderFromUri.build(new Object[0]).toString();
            if (!string.endsWith("/")) {
                string = string + "/";
            }
            return new URI(string);
        } catch (URISyntaxException e) {
            throw new ODataException(e);
        }
    }

    private static URI buildRequestUri(HttpServletRequest httpServletRequest) {
        StringBuffer requestURL = httpServletRequest.getRequestURL();
        String queryString = httpServletRequest.getQueryString();
        if (queryString != null) {
            requestURL.append("?");
            requestURL.append(queryString);
        }
        return URI.create(requestURL.toString());
    }

    private static List<org.apache.olingo.odata2.api.uri.PathSegment> convertPathSegmentList(List<PathSegment> list) {
        ArrayList arrayList = new ArrayList();
        for (PathSegment pathSegment : list) {
            arrayList.add(new ODataPathSegmentImpl(Decoder.decode(pathSegment.getPath()), pathSegment.getMatrixParameters()));
        }
        return arrayList;
    }

    public static Map<String, String> convertToSinglevaluedMap(MultivaluedMap<String, String> multivaluedMap) {
        HashMap map = new HashMap();
        for (String str : multivaluedMap.keySet()) {
            map.put(str, multivaluedMap.getFirst(str));
        }
        return map;
    }
}
