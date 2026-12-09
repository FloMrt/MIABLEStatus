package com.sap.cec.marketing.ymkt.mobile.offers.recommendation;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class OfferRecommendation {
    private String RecommendationScenarioId;
    private String UserId;
    private String UserOriginId;
    private List<BasketObjects> basketObjectsList;
    private List<ContextParams> contextParamsList;
    private List<LeadingObjects> leadingObjectsList;
    private List<Results> resultList;

    @JsonProperty("ContextParams")
    public List<ContextParams> getContextParamsList() {
        return this.contextParamsList;
    }

    public void setContextParamsList(List<ContextParams> list) {
        this.contextParamsList = list;
    }

    @JsonProperty("UserOriginId")
    public String getUserOriginId() {
        return this.UserOriginId;
    }

    public void setUserOriginId(String str) {
        this.UserOriginId = str;
    }

    @JsonProperty("UserId")
    public String getUserId() {
        return this.UserId;
    }

    public void setUserId(String str) {
        this.UserId = str;
    }

    @JsonProperty("RecommendationScenarioId")
    public String getRecommendationScenarioId() {
        return this.RecommendationScenarioId;
    }

    public void setRecommendationScenarioId(String str) {
        this.RecommendationScenarioId = str;
    }

    @JsonProperty("BasketObjects")
    public List<BasketObjects> getBasketObjectsList() {
        return this.basketObjectsList;
    }

    public void setBasketObjectsList(List<BasketObjects> list) {
        this.basketObjectsList = list;
    }

    @JsonProperty("LeadingObjects")
    public List<LeadingObjects> getLeadingObjectsList() {
        return this.leadingObjectsList;
    }

    public void setLeadingObjectsList(List<LeadingObjects> list) {
        this.leadingObjectsList = list;
    }

    @JsonProperty("Results")
    public List<Results> getResultList() {
        return this.resultList;
    }

    public void setResultList(List<Results> list) {
        this.resultList = list;
    }
}
