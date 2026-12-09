package com.piaggio.bike.ui.vehicle.configuration;

import android.graphics.Bitmap;
import android.net.Uri;
import com.piaggio.bike.base.BaseFragment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VehicleDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment$PickerListener$onImagePicked$1", f = "VehicleDetailFragment.kt", i = {}, l = {410}, m = "invokeSuspend", n = {}, nl = {411}, s = {}, v = 2)
final class VehicleDetailFragment$PickerListener$onImagePicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $imageUri;
    int label;
    final /* synthetic */ VehicleDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VehicleDetailFragment$PickerListener$onImagePicked$1(VehicleDetailFragment vehicleDetailFragment, Uri uri, Continuation<? super VehicleDetailFragment$PickerListener$onImagePicked$1> continuation) {
        super(2, continuation);
        this.this$0 = vehicleDetailFragment;
        this.$imageUri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VehicleDetailFragment$PickerListener$onImagePicked$1(this.this$0, this.$imageUri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VehicleDetailFragment$PickerListener$onImagePicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.showWaitDialog();
            this.label = 1;
            obj = this.this$0.onPhotoPicked(this.$imageUri, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        VehicleDetailFragment.access$getViewBinding(this.this$0).vehicleDetailPhoto.setAlpha(1.0f);
        VehicleDetailFragment.access$getViewBinding(this.this$0).vehicleDetailPhoto.setImageBitmap((Bitmap) obj);
        VehicleDetailFragment.access$getViewBinding(this.this$0).vehicleDetailPhotoPlaceholder.setVisibility(8);
        BaseFragment.dismissWaitDialog$default(this.this$0, 0L, 1, null);
        return Unit.INSTANCE;
    }
}
