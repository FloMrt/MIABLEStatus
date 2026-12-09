package com.piaggio.bike.data.remote.entity.response;

import com.piaggio.bike.ui.sos.model.SosEvent;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosEventEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDomain", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "Lcom/piaggio/bike/data/remote/entity/response/SosEventEntity;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SosEventEntityKt {
    public static final SosEvent toDomain(SosEventEntity sosEventEntity) {
        Intrinsics.checkNotNullParameter(sosEventEntity, "<this>");
        return new SosEvent(sosEventEntity.getId(), sosEventEntity.getSenderFirstName() + " " + sosEventEntity.getSenderLastName(), sosEventEntity.getSenderEmailAddress(), sosEventEntity.getSenderPhone(), sosEventEntity.getLatitude(), sosEventEntity.getLongitude(), new Date());
    }
}
