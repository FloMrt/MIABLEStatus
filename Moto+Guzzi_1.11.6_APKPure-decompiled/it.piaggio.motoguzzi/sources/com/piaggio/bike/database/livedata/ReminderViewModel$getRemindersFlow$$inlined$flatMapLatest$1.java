package com.piaggio.bike.database.livedata;

import androidx.exifinterface.media.ExifInterface;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.database.dao.ReminderWithVehicleDao;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.ReminderWithVehicle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.database.livedata.ReminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1", f = "ReminderViewModel.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
public final class ReminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super List<ReminderWithVehicle>>, List<? extends ReminderWithVehicle>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReminderWithVehicleDao $dao$inlined;
    final /* synthetic */ String $userId$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1(Continuation continuation, ReminderWithVehicleDao reminderWithVehicleDao, String str) {
        super(3, continuation);
        this.$dao$inlined = reminderWithVehicleDao;
        this.$userId$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super List<ReminderWithVehicle>> flowCollector, List<? extends ReminderWithVehicle> list, Continuation<? super Unit> continuation) {
        ReminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1 reminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1 = new ReminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1(continuation, this.$dao$inlined, this.$userId$inlined);
        reminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1.L$0 = flowCollector;
        reminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1.L$1 = list;
        return reminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            ReminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1 reminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1 = this;
            List mutableList = CollectionsKt.toMutableList((Collection) this.$dao$inlined.getAllWithVehicle(this.$userId$inlined));
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : mutableList) {
                if (((ReminderWithVehicle) obj3).getReminder().getType() == Reminder.Type.NAVIGATOR_LICENSE) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() <= 1) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                int i2 = 0;
                for (Object obj4 : arrayList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ReminderWithVehicle reminderWithVehicle = (ReminderWithVehicle) obj4;
                    if (i2 > 0) {
                        mutableList.remove(reminderWithVehicle);
                    }
                    i2 = i3;
                }
            }
            Flow flowFlowOf = FlowKt.flowOf(mutableList);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, reminderViewModel$getRemindersFlow$$inlined$flatMapLatest$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
