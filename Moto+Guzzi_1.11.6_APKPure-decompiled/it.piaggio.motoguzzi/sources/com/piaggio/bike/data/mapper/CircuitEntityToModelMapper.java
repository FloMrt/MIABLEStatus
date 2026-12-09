package com.piaggio.bike.data.mapper;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.core.extension.Mapper;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.database.entities.CircuitEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitMapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/data/mapper/CircuitEntityToModelMapper;", "Lcom/piaggio/bike/core/extension/Mapper;", "Lcom/piaggio/bike/database/entities/CircuitEntity;", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "<init>", "()V", "map", "input", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitEntityToModelMapper implements Mapper<CircuitEntity, Pair<? extends Circuit, ? extends CircuitDetail>> {
    @Override // com.piaggio.bike.core.extension.Mapper
    public Pair<Circuit, CircuitDetail> map(CircuitEntity input) {
        Intrinsics.checkNotNullParameter(input, "input");
        CircuitDetail circuitDetail = input.getDetailData().length() == 0 ? null : (CircuitDetail) new Gson().fromJson(input.getDetailData(), new TypeToken<CircuitDetail>() { // from class: com.piaggio.bike.data.mapper.CircuitEntityToModelMapper$map$$inlined$fromJson$1
        }.getType());
        return new Pair<>(new Circuit(input.getId(), input.getName(), input.getThumbnail(), input.getCountry(), input.getLatitude(), input.getLongitude(), input.getFlag(), input.getLastUpdated(), input.getVersion(), circuitDetail == null), circuitDetail);
    }
}
