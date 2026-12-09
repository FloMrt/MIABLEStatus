package com.piaggio.bike.ui.navigator.settings;

import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: NavigatorSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class NavigatorSettingsActivity$NavigatorSettingFragment$bindState$2 extends AdaptedFunctionReference implements Function2<NavigatorLicense, Continuation<? super Unit>, Object>, SuspendFunction {
    NavigatorSettingsActivity$NavigatorSettingFragment$bindState$2(Object obj) {
        super(2, obj, NavigatorSettingsActivity.NavigatorSettingFragment.class, "showNavigatorLicenseInfo", "showNavigatorLicenseInfo(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
        return NavigatorSettingsActivity.NavigatorSettingFragment.bindState$showNavigatorLicenseInfo((NavigatorSettingsActivity.NavigatorSettingFragment) this.receiver, navigatorLicense, continuation);
    }
}
