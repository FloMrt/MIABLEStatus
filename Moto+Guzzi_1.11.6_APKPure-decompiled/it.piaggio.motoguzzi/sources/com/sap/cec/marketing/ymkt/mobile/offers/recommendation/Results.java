package com.sap.cec.marketing.ymkt.mobile.offers.recommendation;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sap.cec.marketing.ymkt.mobile.offers.model.LocationMetadata;
import com.sap.cec.marketing.ymkt.mobile.offers.model.Search;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import org.apache.olingo.odata2.core.ep.util.FormatJson;

/* JADX INFO: loaded from: classes4.dex */
public class Results {
    private String CommunicationMedium;
    private String CommunicationMediumId;
    private String ContentDescription;
    private String ContentId;
    private String ContentMediumType;
    private String ContentMediumTypeId;
    private String ContentSource;
    private String FC_ContentDescription;
    private String FC_ContentMediumTypeId;
    private String FC_ContentPosition;
    private String FC_ContentSource;
    private String FC_TargetDescription;
    private String FC_TargetLink;
    private String InboundOriginId;
    private String InboundOriginIdExt;
    private String Language;
    private String LanguageId;
    private String Offer;
    private String OfferId;
    private String Position;
    private String Score;
    private Search Search;
    private String TargetDescription;
    private String TargetLink;
    private LocationMetadata __metadata;

    @JsonProperty(FormatJson.METADATA)
    public LocationMetadata get__metadata() {
        return this.__metadata;
    }

    public void set__metadata(LocationMetadata locationMetadata) {
        this.__metadata = locationMetadata;
    }

    @JsonProperty("OfferId")
    public String getOfferId() {
        return this.OfferId;
    }

    public void setOfferId(String str) {
        this.OfferId = str;
    }

    @JsonProperty("Offer")
    public String getOffer() {
        return this.Offer;
    }

    public void setOffer(String str) {
        this.Offer = str;
    }

    @JsonProperty("ContentId")
    public String getContentId() {
        return this.ContentId;
    }

    public void setContentId(String str) {
        this.ContentId = str;
    }

    @JsonProperty(Constants.COMM_MEDIUM_ID)
    public String getCommunicationMediumId() {
        return this.CommunicationMediumId;
    }

    public void setCommunicationMediumId(String str) {
        this.CommunicationMediumId = str;
    }

    @JsonProperty("CommunicationMedium")
    public String getCommunicationMedium() {
        return this.CommunicationMedium;
    }

    public void setCommunicationMedium(String str) {
        this.CommunicationMedium = str;
    }

    @JsonProperty("LanguageId")
    public String getLanguageId() {
        return this.LanguageId;
    }

    public void setLanguageId(String str) {
        this.LanguageId = str;
    }

    @JsonProperty("Language")
    public String getLanguage() {
        return this.Language;
    }

    public void setLanguage(String str) {
        this.Language = str;
    }

    @JsonProperty("Position")
    public String getPosition() {
        return this.Position;
    }

    public void setPosition(String str) {
        this.Position = str;
    }

    @JsonProperty("ContentMediumTypeId")
    public String getContentMediumTypeId() {
        return this.ContentMediumTypeId;
    }

    public void setContentMediumTypeId(String str) {
        this.ContentMediumTypeId = str;
    }

    @JsonProperty("ContentMediumType")
    public String getContentMediumType() {
        return this.ContentMediumType;
    }

    public void setContentMediumType(String str) {
        this.ContentMediumType = str;
    }

    @JsonProperty("ContentDescription")
    public String getContentDescription() {
        return this.ContentDescription;
    }

    public void setContentDescription(String str) {
        this.ContentDescription = str;
    }

    @JsonProperty("ContentSource")
    public String getContentSource() {
        return this.ContentSource;
    }

    public void setContentSource(String str) {
        this.ContentSource = str;
    }

    @JsonProperty("TargetDescription")
    public String getTargetDescription() {
        return this.TargetDescription;
    }

    public void setTargetDescription(String str) {
        this.TargetDescription = str;
    }

    @JsonProperty("TargetLink")
    public String getTargetLink() {
        return this.TargetLink;
    }

    public void setTargetLink(String str) {
        this.TargetLink = str;
    }

    @JsonProperty("FC_ContentPosition")
    public String getFC_ContentPosition() {
        return this.FC_ContentPosition;
    }

    public void setFC_ContentPosition(String str) {
        this.FC_ContentPosition = str;
    }

    @JsonProperty("FC_ContentMediumTypeId")
    public String getFC_ContentMediumTypeId() {
        return this.FC_ContentMediumTypeId;
    }

    public void setFC_ContentMediumTypeId(String str) {
        this.FC_ContentMediumTypeId = str;
    }

    @JsonProperty("FC_ContentDescription")
    public String getFC_ContentDescription() {
        return this.FC_ContentDescription;
    }

    public void setFC_ContentDescription(String str) {
        this.FC_ContentDescription = str;
    }

    @JsonProperty("FC_ContentSource")
    public String getFC_ContentSource() {
        return this.FC_ContentSource;
    }

    public void setFC_ContentSource(String str) {
        this.FC_ContentSource = str;
    }

    @JsonProperty("FC_TargetDescription")
    public String getFC_TargetDescription() {
        return this.FC_TargetDescription;
    }

    public void setFC_TargetDescription(String str) {
        this.FC_TargetDescription = str;
    }

    @JsonProperty("FC_TargetLink")
    public String getFC_TargetLink() {
        return this.FC_TargetLink;
    }

    public void setFC_TargetLink(String str) {
        this.FC_TargetLink = str;
    }

    @JsonProperty("InboundOriginIdExt")
    public String getInboundOriginIdExt() {
        return this.InboundOriginIdExt;
    }

    public void setInboundOriginIdExt(String str) {
        this.InboundOriginIdExt = str;
    }

    @JsonProperty("InboundOriginId")
    public String getInboundOriginId() {
        return this.InboundOriginId;
    }

    public void setInboundOriginId(String str) {
        this.InboundOriginId = str;
    }

    @JsonProperty("Score")
    public String getScore() {
        return this.Score;
    }

    public void setScore(String str) {
        this.Score = str;
    }

    public String toString() {
        return "OfferId:" + getOfferId() + "\nOfferName:" + getOffer() + "\nCommMedium:" + getCommunicationMedium() + "\nCommMediumId:" + getCommunicationMediumId() + "\nContentDesc:" + getContentDescription() + "\nContentId:" + getContentId() + "\nContentMediumType:" + getContentMediumType() + "\nCotentMediumTypeId:" + getContentMediumTypeId() + "\nContentSource:" + getContentSource() + "\nFCContentDescription:" + getFC_ContentDescription() + "\nFCContentMediumID:" + getFC_ContentMediumTypeId() + "\nFCContentPosition:" + getFC_ContentPosition() + "\nFCConnSource:" + getFC_ContentSource() + "\nFCTragetDesc:" + getFC_TargetDescription() + "\nFCTragetLink:" + getFC_TargetLink();
    }
}
