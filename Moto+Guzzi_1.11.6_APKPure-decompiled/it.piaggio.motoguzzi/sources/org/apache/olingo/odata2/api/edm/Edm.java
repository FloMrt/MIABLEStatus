package org.apache.olingo.odata2.api.edm;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface Edm {
    public static final String DELIMITER = ".";
    public static final String LINK_REL_EDIT = "edit";
    public static final String LINK_REL_EDIT_MEDIA = "edit-media";
    public static final String LINK_REL_NEXT = "next";
    public static final String LINK_REL_SELF = "self";
    public static final String NAMESPACE_APP_2007 = "http://www.w3.org/2007/app";
    public static final String NAMESPACE_ATOM_2005 = "http://www.w3.org/2005/Atom";
    public static final String NAMESPACE_D_2007_08 = "http://schemas.microsoft.com/ado/2007/08/dataservices";
    public static final String NAMESPACE_EDMX_2007_06 = "http://schemas.microsoft.com/ado/2007/06/edmx";
    public static final String NAMESPACE_EDM_2006_04 = "http://schemas.microsoft.com/ado/2006/04/edm";
    public static final String NAMESPACE_EDM_2007_05 = "http://schemas.microsoft.com/ado/2007/05/edm";
    public static final String NAMESPACE_EDM_2008_01 = "http://schemas.microsoft.com/ado/2008/01/edm";
    public static final String NAMESPACE_EDM_2008_09 = "http://schemas.microsoft.com/ado/2008/09/edm";
    public static final String NAMESPACE_M_2007_08 = "http://schemas.microsoft.com/ado/2007/08/dataservices/metadata";
    public static final String NAMESPACE_REL_2007_08 = "http://schemas.microsoft.com/ado/2007/08/dataservices/related/";
    public static final String NAMESPACE_REL_ASSOC_2007_08 = "http://schemas.microsoft.com/ado/2007/08/dataservices/relatedlinks/";
    public static final String NAMESPACE_SCHEME_2007_08 = "http://schemas.microsoft.com/ado/2007/08/dataservices/scheme";
    public static final String NAMESPACE_XML_1998 = "http://www.w3.org/XML/1998/namespace";
    public static final String PREFIX_APP = "app";
    public static final String PREFIX_ATOM = "atom";
    public static final String PREFIX_D = "d";
    public static final String PREFIX_EDM = "edm";
    public static final String PREFIX_EDMX = "edmx";
    public static final String PREFIX_M = "m";
    public static final String PREFIX_XML = "xml";

    EdmAssociation getAssociation(String str, String str2) throws EdmException;

    EdmComplexType getComplexType(String str, String str2) throws EdmException;

    EdmEntityContainer getDefaultEntityContainer() throws EdmException;

    EdmEntityContainer getEntityContainer(String str) throws EdmException;

    List<EdmEntitySet> getEntitySets() throws EdmException;

    EdmEntityType getEntityType(String str, String str2) throws EdmException;

    List<EdmFunctionImport> getFunctionImports() throws EdmException;

    EdmServiceMetadata getServiceMetadata();
}
