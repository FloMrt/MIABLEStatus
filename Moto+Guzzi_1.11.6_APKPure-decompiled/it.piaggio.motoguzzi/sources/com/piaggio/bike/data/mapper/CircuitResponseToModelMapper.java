package com.piaggio.bike.data.mapper;

import com.piaggio.bike.core.extension.Mapper;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.response.CircuitItemResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitMapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/mapper/CircuitResponseToModelMapper;", "Lcom/piaggio/bike/core/extension/Mapper;", "Lcom/piaggio/bike/data/model/response/CircuitItemResponse;", "Lcom/piaggio/bike/data/model/Circuit;", "<init>", "()V", "map", "input", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitResponseToModelMapper implements Mapper<CircuitItemResponse, Circuit> {
    @Override // com.piaggio.bike.core.extension.Mapper
    public Circuit map(CircuitItemResponse input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new Circuit(input.getCircuitId(), input.getName(), input.getThumbnailUrl(), input.getCountryCode(), input.getLatitude(), input.getLongitude(), input.getFlagUrl(), System.currentTimeMillis(), input.getVersion(), true);
    }
}
