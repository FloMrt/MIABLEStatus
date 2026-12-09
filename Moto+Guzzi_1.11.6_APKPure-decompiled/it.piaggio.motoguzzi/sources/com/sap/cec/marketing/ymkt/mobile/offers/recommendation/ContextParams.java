package com.sap.cec.marketing.ymkt.mobile.offers.recommendation;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: loaded from: classes4.dex */
public class ContextParams {
    private int ContextId;
    private String Name;
    private String Value;

    public ContextParams() {
    }

    public ContextParams(int i, String str, String str2) {
        this.ContextId = i;
        this.Name = str;
        this.Value = str2;
    }

    @JsonProperty("ContextId")
    public int getContextId() {
        return this.ContextId;
    }

    public void setContextId(int i) {
        this.ContextId = i;
    }

    @JsonProperty(XmlMetadataConstants.EDM_NAME)
    public String getName() {
        return this.Name;
    }

    public void setName(String str) {
        this.Name = str;
    }

    @JsonProperty("Value")
    public String getValue() {
        return this.Value;
    }

    public void setValue(String str) {
        this.Value = str;
    }
}
