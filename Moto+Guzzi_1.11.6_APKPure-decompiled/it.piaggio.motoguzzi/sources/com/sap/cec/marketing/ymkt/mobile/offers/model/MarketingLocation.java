package com.sap.cec.marketing.ymkt.mobile.offers.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: loaded from: classes4.dex */
public class MarketingLocation {
    private String City;
    private String CompanyName;
    private String CountryDescription;
    private String Key;
    private String MarketingAreaDescription;
    private String Name;
    private String PostalCode;
    private String RegionDescription;
    private String TypeDescription;
    private String ValidFromDate;
    private String ValidToDate;
    private LocationMetadata __metadata;

    public LocationMetadata get__metadata() {
        return this.__metadata;
    }

    public void set__metadata(LocationMetadata locationMetadata) {
        this.__metadata = locationMetadata;
    }

    @JsonProperty(XmlMetadataConstants.EDM_ENTITY_TYPE_KEY)
    public String getKey() {
        return this.Key;
    }

    public void setKey(String str) {
        this.Key = str;
    }

    @JsonProperty(XmlMetadataConstants.EDM_NAME)
    public String getName() {
        return this.Name;
    }

    public void setName(String str) {
        this.Name = str;
    }

    @JsonProperty("TypeDescription")
    public String getTypeDescription() {
        return this.TypeDescription;
    }

    public void setTypeDescription(String str) {
        this.TypeDescription = str;
    }

    @JsonProperty("MarketingAreaDescription")
    public String getMarketingAreaDescription() {
        return this.MarketingAreaDescription;
    }

    public void setMarketingAreaDescription(String str) {
        this.MarketingAreaDescription = str;
    }

    @JsonProperty("RegionDescription")
    public String getRegionDescription() {
        return this.RegionDescription;
    }

    public void setRegionDescription(String str) {
        this.RegionDescription = str;
    }

    @JsonProperty("CountryDescription")
    public String getCountryDescription() {
        return this.CountryDescription;
    }

    public void setCountryDescription(String str) {
        this.CountryDescription = str;
    }

    @JsonProperty("City")
    public String getCity() {
        return this.City;
    }

    public void setCity(String str) {
        this.City = str;
    }

    @JsonProperty(Constants.postalCode)
    public String getPostalCode() {
        return this.PostalCode;
    }

    public void setPostalCode(String str) {
        this.PostalCode = str;
    }

    @JsonProperty("CompanyName")
    public String getCompanyName() {
        return this.CompanyName;
    }

    public void setCompanyName(String str) {
        this.CompanyName = str;
    }

    @JsonProperty("ValidFromDate")
    public String getValidFromDate() {
        return this.ValidFromDate;
    }

    public void setValidFromDate(String str) {
        this.ValidFromDate = str;
    }

    @JsonProperty("ValidToDate")
    public String getValidToDate() {
        return this.ValidToDate;
    }

    public void setValidToDate(String str) {
        this.ValidToDate = str;
    }

    public String toString() {
        return getKey() + BatchLineReader.DOUBLE_DASH + get__metadata() + BatchLineReader.DOUBLE_DASH + getCity() + BatchLineReader.DOUBLE_DASH + getCompanyName() + BatchLineReader.DOUBLE_DASH + getCountryDescription() + BatchLineReader.DOUBLE_DASH + getPostalCode();
    }
}
