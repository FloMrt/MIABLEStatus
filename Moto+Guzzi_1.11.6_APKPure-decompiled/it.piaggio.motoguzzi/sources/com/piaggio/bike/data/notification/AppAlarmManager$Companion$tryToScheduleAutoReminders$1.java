package com.piaggio.bike.data.notification;

import android.content.Context;
import com.piaggio.bike.data.entities.AutoReminder;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppAlarmManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.notification.AppAlarmManager$Companion$tryToScheduleAutoReminders$1", f = "AppAlarmManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AppAlarmManager$Companion$tryToScheduleAutoReminders$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Vehicle $associatedVehicle;
    final /* synthetic */ Context $context;
    final /* synthetic */ Country $userCountryCode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppAlarmManager$Companion$tryToScheduleAutoReminders$1(Context context, Vehicle vehicle, Country country, Continuation<? super AppAlarmManager$Companion$tryToScheduleAutoReminders$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$associatedVehicle = vehicle;
        this.$userCountryCode = country;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppAlarmManager$Companion$tryToScheduleAutoReminders$1(this.$context, this.$associatedVehicle, this.$userCountryCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppAlarmManager$Companion$tryToScheduleAutoReminders$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Iterator<AutoReminder> it2 = AppAlarmManager.INSTANCE.getAutoReminderList(this.$context).iterator();
        while (it2.hasNext()) {
            AppAlarmManager.INSTANCE.tryToScheduleReminder(this.$context, it2.next(), this.$associatedVehicle, this.$userCountryCode);
        }
        return Unit.INSTANCE;
    }
}
