package com.piaggio.bike.core.extension;

import com.piaggio.bike.data.entities.ServiceProgram;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u0002H\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"mapWith", "O", ServiceProgram.Intervention.INSPECTION, "mapper", "Lcom/piaggio/bike/core/extension/Mapper;", "(Ljava/lang/Object;Lcom/piaggio/bike/core/extension/Mapper;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MapperKt {
    public static final <I, O> O mapWith(I i, Mapper<? super I, ? extends O> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper.map(i);
    }
}
