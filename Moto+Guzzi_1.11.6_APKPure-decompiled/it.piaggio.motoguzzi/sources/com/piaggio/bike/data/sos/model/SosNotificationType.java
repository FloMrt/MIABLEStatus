package com.piaggio.bike.data.sos.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: SosNotificationType.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotificationType;", "", "<init>", "()V", SosNotificationType.SOS_CREATE_CONNECTION, "", SosNotificationType.SOS_ACCEPT_CONNECTION, SosNotificationType.SOS_REFUSE_CONNECTION, SosNotificationType.SOS_USER_DELETE_CONNECTION, SosNotificationType.SOS_EC_DELETE_CONNECTION, SosNotificationType.SOS_REPORT_FALL, SosNotificationType.SOS_REPORT_SAFE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosNotificationType {
    public static final SosNotificationType INSTANCE = new SosNotificationType();
    public static final String SOS_ACCEPT_CONNECTION = "SOS_ACCEPT_CONNECTION";
    public static final String SOS_CREATE_CONNECTION = "SOS_CREATE_CONNECTION";
    public static final String SOS_EC_DELETE_CONNECTION = "SOS_EC_DELETE_CONNECTION";
    public static final String SOS_REFUSE_CONNECTION = "SOS_REFUSE_CONNECTION";
    public static final String SOS_REPORT_FALL = "SOS_REPORT_FALL";
    public static final String SOS_REPORT_SAFE = "SOS_REPORT_SAFE";
    public static final String SOS_USER_DELETE_CONNECTION = "SOS_USER_DELETE_CONNECTION";

    private SosNotificationType() {
    }
}
