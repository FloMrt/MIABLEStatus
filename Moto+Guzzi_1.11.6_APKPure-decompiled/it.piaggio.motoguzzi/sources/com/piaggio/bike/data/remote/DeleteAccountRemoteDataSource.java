package com.piaggio.bike.data.remote;

import com.piaggio.bike.data.Result;
import com.piaggio.bike.data.remote.api.UserApi;
import com.piaggio.bike.data.remote.entity.response.DeleteAccountResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeleteAccountRemoteDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/data/remote/DeleteAccountRemoteDataSource;", "Lcom/piaggio/bike/data/remote/BaseRemoteDataSource;", "userApi", "Lcom/piaggio/bike/data/remote/api/UserApi;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/piaggio/bike/data/remote/api/UserApi;Lkotlinx/coroutines/CoroutineDispatcher;)V", "deleteUserAccount", "Lcom/piaggio/bike/data/Result;", "Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;", "brand", "", "email", "user_id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteAccountRemoteDataSource extends BaseRemoteDataSource {
    private final CoroutineDispatcher ioDispatcher;
    private final UserApi userApi;

    @Inject
    public DeleteAccountRemoteDataSource(UserApi userApi, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(userApi, "userApi");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.userApi = userApi;
        this.ioDispatcher = ioDispatcher;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource$deleteUserAccount$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeleteAccountRemoteDataSource.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/piaggio/bike/data/Result;", "Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource$deleteUserAccount$2", f = "DeleteAccountRemoteDataSource.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, nl = {20}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends DeleteAccountResponse>>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $email;
        final /* synthetic */ String $user_id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$brand = str;
            this.$email = str2;
            this.$user_id = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeleteAccountRemoteDataSource.this.new AnonymousClass2(this.$brand, this.$email, this.$user_id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends DeleteAccountResponse>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<DeleteAccountResponse>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<DeleteAccountResponse>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource$deleteUserAccount$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DeleteAccountRemoteDataSource.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource$deleteUserAccount$2$1", f = "DeleteAccountRemoteDataSource.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super DeleteAccountResponse>, Object> {
            final /* synthetic */ String $brand;
            final /* synthetic */ String $email;
            final /* synthetic */ String $user_id;
            int label;
            final /* synthetic */ DeleteAccountRemoteDataSource this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DeleteAccountRemoteDataSource deleteAccountRemoteDataSource, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = deleteAccountRemoteDataSource;
                this.$brand = str;
                this.$email = str2;
                this.$user_id = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$brand, this.$email, this.$user_id, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super DeleteAccountResponse> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                Object objCallDeleteUser = this.this$0.userApi.callDeleteUser(this.$brand, this.$email, this.$user_id, this);
                return objCallDeleteUser == coroutine_suspended ? coroutine_suspended : objCallDeleteUser;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object result = DeleteAccountRemoteDataSource.this.getResult(new AnonymousClass1(DeleteAccountRemoteDataSource.this, this.$brand, this.$email, this.$user_id, null), this);
            return result == coroutine_suspended ? coroutine_suspended : result;
        }
    }

    public final Object deleteUserAccount(String str, String str2, String str3, Continuation<? super Result<DeleteAccountResponse>> continuation) {
        return BuildersKt.withContext(this.ioDispatcher, new AnonymousClass2(str, str2, str3, null), continuation);
    }
}
