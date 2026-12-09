package com.piaggio.bike.data.remote.entity.response;

import com.piaggio.bike.data.model.Dealer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetDealerResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006¨\u0006\u0007"}, d2 = {"toDomain", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/data/model/Dealer;", "Lkotlin/collections/ArrayList;", "Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse;", "Lcom/piaggio/bike/data/model/Dealer$Properties;", "Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse$Feature$Properties;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GetDealerResponseKt {
    public static final ArrayList<Dealer> toDomain(GetDealerResponse getDealerResponse) {
        Intrinsics.checkNotNullParameter(getDealerResponse, "<this>");
        ArrayList<Dealer> arrayList = new ArrayList<>();
        Iterator<T> it2 = getDealerResponse.getFeatures().iterator();
        while (it2.hasNext()) {
            arrayList.add(new Dealer(toDomain(((GetDealerResponse.Feature) it2.next()).getProperties())));
        }
        return arrayList;
    }

    public static final Dealer.Properties toDomain(GetDealerResponse.Feature.Properties properties) {
        Intrinsics.checkNotNullParameter(properties, "<this>");
        return new Dealer.Properties(properties.getCompanyName(), properties.getAddress(), properties.getCap(), properties.getCity(), properties.getProvince(), properties.getEmail(), properties.getIdoneitaTecnica(), properties.getLatitude(), properties.getLongitude(), properties.getPhone1(), properties.getPhone2(), properties.getWebsite(), properties.getType());
    }
}
