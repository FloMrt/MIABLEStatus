package com.here.sdk.traffic;

import com.here.sdk.core.LocalizedText;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public interface TrafficIncidentBase {
    LocalizedText getDescription();

    Date getEndTime();

    TrafficIncidentImpact getImpact();

    Date getStartTime();

    TrafficIncidentType getType();
}
