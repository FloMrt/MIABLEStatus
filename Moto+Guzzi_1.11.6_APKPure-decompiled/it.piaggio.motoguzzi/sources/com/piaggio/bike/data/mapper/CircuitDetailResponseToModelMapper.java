package com.piaggio.bike.data.mapper;

import com.piaggio.bike.core.extension.Mapper;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CircuitWaypoint;
import com.piaggio.bike.data.model.response.CircuitDetailResponse;
import com.piaggio.bike.data.model.response.CircuitDetailWaypointResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitMapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/mapper/CircuitDetailResponseToModelMapper;", "Lcom/piaggio/bike/core/extension/Mapper;", "Lcom/piaggio/bike/data/model/response/CircuitDetailResponse;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "<init>", "()V", "map", "input", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitDetailResponseToModelMapper implements Mapper<CircuitDetailResponse, CircuitDetail> {
    @Override // com.piaggio.bike.core.extension.Mapper
    public CircuitDetail map(CircuitDetailResponse input) {
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList arrayList = new ArrayList();
        List<CircuitDetailWaypointResponse> settingPoints = input.getSettingPoints();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(settingPoints, 10));
        for (CircuitDetailWaypointResponse circuitDetailWaypointResponse : settingPoints) {
            arrayList2.add(new CircuitWaypoint(circuitDetailWaypointResponse.getType(), circuitDetailWaypointResponse.getName(), circuitDetailWaypointResponse.getHeading(), circuitDetailWaypointResponse.getLatitude(), circuitDetailWaypointResponse.getLongitude()));
        }
        arrayList.addAll(arrayList2);
        return new CircuitDetail(input.getCircuitId(), input.getName(), input.getType(), arrayList, input.getHeading(), input.getVersion());
    }
}
