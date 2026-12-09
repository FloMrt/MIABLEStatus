package com.piaggio.bike.data.remote.entity.response;

import com.piaggio.bike.ui.sos.model.SosConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosConnectionEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDomain", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "Lcom/piaggio/bike/data/remote/entity/response/SosConnectionEntity;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SosConnectionEntityKt {
    public static final SosConnection toDomain(SosConnectionEntity sosConnectionEntity) {
        Intrinsics.checkNotNullParameter(sosConnectionEntity, "<this>");
        return new SosConnection(sosConnectionEntity.getId(), sosConnectionEntity.getSenderFirstName() + " " + sosConnectionEntity.getSenderLastName(), sosConnectionEntity.getSenderEmailAddress(), sosConnectionEntity.getRecipientFirstName() + " " + sosConnectionEntity.getRecipientLastName(), sosConnectionEntity.getRecipientEmailAddress(), sosConnectionEntity.getRecipientPhone(), sosConnectionEntity.getRecipientRelationship(), SosConnection.Status.INSTANCE.convertFromValue(sosConnectionEntity.getStatus()), sosConnectionEntity.getPrimaryContact());
    }
}
