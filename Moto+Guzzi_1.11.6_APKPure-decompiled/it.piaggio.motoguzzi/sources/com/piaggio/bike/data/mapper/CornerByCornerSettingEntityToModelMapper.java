package com.piaggio.bike.data.mapper;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.core.extension.Mapper;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.CornerByCornerSettingPoint;
import com.piaggio.bike.database.entities.CornerByCornerSettingEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCornerSettingMapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/mapper/CornerByCornerSettingEntityToModelMapper;", "Lcom/piaggio/bike/core/extension/Mapper;", "Lcom/piaggio/bike/database/entities/CornerByCornerSettingEntity;", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "<init>", "()V", "map", "input", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CornerByCornerSettingEntityToModelMapper implements Mapper<CornerByCornerSettingEntity, CornerByCornerSetting> {
    @Override // com.piaggio.bike.core.extension.Mapper
    public CornerByCornerSetting map(CornerByCornerSettingEntity input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String id = input.getId();
        String circuitId = input.getCircuitId();
        String createdBy = input.getCreatedBy();
        String name = input.getName();
        String vehicleVin = input.getVehicleVin();
        Object objFromJson = new Gson().fromJson(input.getSettings(), new TypeToken<List<? extends CornerByCornerSettingPoint>>() { // from class: com.piaggio.bike.data.mapper.CornerByCornerSettingEntityToModelMapper$map$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return new CornerByCornerSetting(id, circuitId, createdBy, name, vehicleVin, (List) objFromJson, input.getVehicleModel(), input.getVersion(), input.getCreatedAt(), input.getModifiedAt(), false, 1024, null);
    }
}
