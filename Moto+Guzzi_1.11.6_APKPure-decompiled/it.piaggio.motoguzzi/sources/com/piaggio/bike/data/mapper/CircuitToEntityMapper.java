package com.piaggio.bike.data.mapper;

import com.google.gson.Gson;
import com.piaggio.bike.core.extension.Mapper;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.database.entities.CircuitEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitMapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/data/mapper/CircuitToEntityMapper;", "Lcom/piaggio/bike/core/extension/Mapper;", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "Lcom/piaggio/bike/database/entities/CircuitEntity;", "<init>", "()V", "map", "input", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitToEntityMapper implements Mapper<Pair<? extends Circuit, ? extends CircuitDetail>, CircuitEntity> {
    @Override // com.piaggio.bike.core.extension.Mapper
    public /* bridge */ /* synthetic */ CircuitEntity map(Pair<? extends Circuit, ? extends CircuitDetail> pair) {
        return map2((Pair<Circuit, CircuitDetail>) pair);
    }

    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public CircuitEntity map2(Pair<Circuit, CircuitDetail> input) {
        String json;
        Intrinsics.checkNotNullParameter(input, "input");
        String id = input.getFirst().getId();
        String name = input.getFirst().getName();
        String thumbnail = input.getFirst().getThumbnail();
        String country = input.getFirst().getCountry();
        double latitude = input.getFirst().getLatitude();
        double longitude = input.getFirst().getLongitude();
        String flag = input.getFirst().getFlag();
        long lastUpdated = input.getFirst().getLastUpdated();
        String version = input.getFirst().getVersion();
        if (input.getSecond() == null || (json = new Gson().toJson(input.getSecond())) == null) {
            json = "";
        }
        return new CircuitEntity(id, name, thumbnail, country, latitude, longitude, flag, lastUpdated, version, json);
    }
}
