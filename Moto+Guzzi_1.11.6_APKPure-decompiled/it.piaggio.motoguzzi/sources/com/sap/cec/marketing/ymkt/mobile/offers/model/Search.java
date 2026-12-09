package com.sap.cec.marketing.ymkt.mobile.offers.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class Search {
    private String CommunicationMediumId;
    private String ContentMediumTypeId;
    private String CustomerId;
    private String CustomerOriginId;
    private String LanguageId;
    private String MarketingLocationKey;
    private String Position;
    private String RecommendationScenarioId;
    private Metadata __metadata;
    private String type;

    public Metadata get__metadata() {
        return this.__metadata;
    }

    public void set__metadata(Metadata metadata) {
        this.__metadata = metadata;
    }

    @JsonProperty("type")
    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    @JsonProperty("CustomerId")
    public String getCustomerId() {
        return this.CustomerId;
    }

    public void setCustomerId(String str) {
        this.CustomerId = str;
    }

    @JsonProperty("CustomerOriginId")
    public String getCustomerOriginId() {
        return this.CustomerOriginId;
    }

    public void setCustomerOriginId(String str) {
        this.CustomerOriginId = str;
    }

    @JsonProperty(Constants.COMM_MEDIUM_ID)
    public String getCommunicationMediumId() {
        return this.CommunicationMediumId;
    }

    public void setCommunicationMediumId(String str) {
        this.CommunicationMediumId = str;
    }

    @JsonProperty("ContentMediumTypeId")
    public String getContentMediumTypeId() {
        return this.ContentMediumTypeId;
    }

    public void setContentMediumTypeId(String str) {
        this.ContentMediumTypeId = str;
    }

    @JsonProperty("LanguageId")
    public String getLanguageId() {
        return this.LanguageId;
    }

    public void setLanguageId(String str) {
        this.LanguageId = str;
    }

    @JsonProperty("RecommendationScenarioId")
    public String getRecommendationScenarioId() {
        return this.RecommendationScenarioId;
    }

    public void setRecommendationScenarioId(String str) {
        this.RecommendationScenarioId = str;
    }

    @JsonProperty("Position")
    public String getPosition() {
        return this.Position;
    }

    public void setPosition(String str) {
        this.Position = str;
    }

    @JsonProperty("MarketingLocationKey")
    public String getMarketingLocationKey() {
        return this.MarketingLocationKey;
    }

    public void setMarketingLocationKey(String str) {
        this.MarketingLocationKey = str;
    }
}
