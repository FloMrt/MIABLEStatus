package com.piaggio.bike.ui.user;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.appdoit.utils.image.XRImageUtils;
import com.piaggio.bike.databinding.FragmentUserProfileBinding;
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

/* JADX INFO: compiled from: UserProfileFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.user.UserProfileFragment$PickerListener$onImagePicked$1", f = "UserProfileFragment.kt", i = {}, l = {515}, m = "invokeSuspend", n = {}, nl = {517}, s = {}, v = 2)
final class UserProfileFragment$PickerListener$onImagePicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $imageUri;
    int label;
    final /* synthetic */ UserProfileFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserProfileFragment$PickerListener$onImagePicked$1(UserProfileFragment userProfileFragment, Uri uri, Continuation<? super UserProfileFragment$PickerListener$onImagePicked$1> continuation) {
        super(2, continuation);
        this.this$0 = userProfileFragment;
        this.$imageUri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserProfileFragment$PickerListener$onImagePicked$1(this.this$0, this.$imageUri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserProfileFragment$PickerListener$onImagePicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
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
        Bitmap bitmap = (Bitmap) obj;
        XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
        Context contextRequireContext = this.this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Drawable drawableCreateRoundedDrawable = xRImageUtils.createRoundedDrawable(contextRequireContext, bitmap);
        FragmentUserProfileBinding fragmentUserProfileBinding = this.this$0.binding;
        if (fragmentUserProfileBinding != null) {
            UserProfileFragment userProfileFragment = this.this$0;
            fragmentUserProfileBinding.userProfilePhoto.setImageDrawable(drawableCreateRoundedDrawable);
            ImageView imageView = fragmentUserProfileBinding.userProfilePhotoBackground;
            XRImageUtils xRImageUtils2 = XRImageUtils.INSTANCE;
            Context contextRequireContext2 = userProfileFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            imageView.setImageBitmap(xRImageUtils2.blur(contextRequireContext2, bitmap, 0.25f, 25.0f));
            fragmentUserProfileBinding.userProfileAddPhotoLabel.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
