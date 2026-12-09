package com.piaggio.bike.ui.vehicle.configuration;

import com.piaggio.bike.database.entities.Vehicle;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VehicleListFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$setupLayout$3$1$1", f = "VehicleListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class VehicleListFragment$setupLayout$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Vehicle> $vehicleList;
    int label;
    final /* synthetic */ VehicleListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VehicleListFragment$setupLayout$3$1$1(VehicleListFragment vehicleListFragment, List<Vehicle> list, Continuation<? super VehicleListFragment$setupLayout$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = vehicleListFragment;
        this.$vehicleList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VehicleListFragment$setupLayout$3$1$1(this.this$0, this.$vehicleList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VehicleListFragment$setupLayout$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VehicleListFragment vehicleListFragment = this.this$0;
        List<Vehicle> list = this.$vehicleList;
        Intrinsics.checkNotNull(list);
        vehicleListFragment.updateVehicleList(list);
        return Unit.INSTANCE;
    }
}
