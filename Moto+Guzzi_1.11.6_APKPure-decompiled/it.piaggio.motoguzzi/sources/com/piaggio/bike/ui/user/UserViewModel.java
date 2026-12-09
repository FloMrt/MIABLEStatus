package com.piaggio.bike.ui.user;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.piaggio.bike.data.Result;
import com.piaggio.bike.data.remote.entity.response.DeleteAccountResponse;
import com.piaggio.bike.data.repository.UserRepository;
import com.yalantis.ucrop.UCrop;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: UserViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/user/UserViewModel;", "Landroidx/lifecycle/ViewModel;", "userRepository", "Lcom/piaggio/bike/data/repository/UserRepository;", "<init>", "(Lcom/piaggio/bike/data/repository/UserRepository;)V", "_deleteAccountResult", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/user/DeleteAccountResult;", "deleteAccountResult", "Lkotlinx/coroutines/flow/SharedFlow;", "getDeleteAccountResult", "()Lkotlinx/coroutines/flow/SharedFlow;", "deleteUser", "", "brand", "", "email", "user_id", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserViewModel extends ViewModel {
    private final MutableSharedFlow<DeleteAccountResult> _deleteAccountResult;
    private final SharedFlow<DeleteAccountResult> deleteAccountResult;
    private final UserRepository userRepository;

    @Inject
    public UserViewModel(UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.userRepository = userRepository;
        MutableSharedFlow<DeleteAccountResult> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._deleteAccountResult = mutableSharedFlowMutableSharedFlow$default;
        this.deleteAccountResult = mutableSharedFlowMutableSharedFlow$default;
    }

    public final SharedFlow<DeleteAccountResult> getDeleteAccountResult() {
        return this.deleteAccountResult;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.user.UserViewModel$deleteUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.user.UserViewModel$deleteUser$1", f = "UserViewModel.kt", i = {2, 3, 4, 5, 6}, l = {22, 23, 25, 34, 42, 52, 61, UCrop.REQUEST_CROP}, m = "invokeSuspend", n = {"result", "result", "result", "result", "result"}, nl = {23, 24, 33, 40, 50, 61, UCrop.REQUEST_CROP, 70}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $email;
        final /* synthetic */ String $user_id;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$brand = str;
            this.$email = str2;
            this.$user_id = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserViewModel.this.new AnonymousClass1(this.$brand, this.$email, this.$user_id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0062 A[PHI: r9
          0x0062: PHI (r9v7 java.lang.Object) = (r9v6 java.lang.Object), (r9v0 java.lang.Object) binds: [B:14:0x005e, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:18:0x0068  */
        /* JADX WARN: Code duplicated, block: B:21:0x0099  */
        /* JADX WARN: Code duplicated, block: B:23:0x009d  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d3 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:34:0x00fa A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:37:0x0105  */
        /* JADX WARN: Code duplicated, block: B:42:0x012d  */
        /* JADX WARN: Code duplicated, block: B:45:0x0151  */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x016e, code lost:
        
            if (r8.this$0._deleteAccountResult.emit(new com.piaggio.bike.ui.user.DeleteAccountResult(r2, r3, r4, 6, null), r8) == r0) goto L47;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Result result;
            boolean z;
            boolean z2;
            DeleteAccountView deleteAccountView;
            String str;
            int code;
            int code2;
            boolean z3;
            DeleteAccountView deleteAccountView2;
            String str2;
            boolean z4;
            String str3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    boolean z5 = true;
                    DeleteAccountView deleteAccountView3 = null;
                    String str4 = null;
                    this.label = 1;
                    if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z5, deleteAccountView3, str4, 6, null), this) != coroutine_suspended) {
                        this.label = 2;
                        obj = UserViewModel.this.userRepository.deleteAccountRepo(this.$brand, this.$email, this.$user_id, this);
                        if (obj != coroutine_suspended) {
                            result = (Result) obj;
                            if (result instanceof Result.Success) {
                                z4 = false;
                                str3 = null;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                this.label = 3;
                                if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z4, new DeleteAccountView((DeleteAccountResponse) ((Result.Success) result).getData()), str3, 5, null), this) != coroutine_suspended) {
                                    boolean z6 = false;
                                    DeleteAccountView deleteAccountView4 = null;
                                    String str5 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            } else if (result instanceof Result.NetworkError) {
                                z3 = false;
                                deleteAccountView2 = null;
                                str2 = "Network Error";
                                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                this.label = 4;
                                if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z3, deleteAccountView2, str2, 3, null), this) != coroutine_suspended) {
                                    boolean z7 = false;
                                    DeleteAccountView deleteAccountView5 = null;
                                    String str6 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            } else {
                                z = result instanceof Result.GenericError;
                                if (z) {
                                    code2 = ((Result.GenericError) result).getCode();
                                    if (400 > code2 && code2 < 500) {
                                        boolean z8 = false;
                                        DeleteAccountView deleteAccountView6 = null;
                                        String str7 = "Client Error";
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                        this.label = 5;
                                        if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z8, deleteAccountView6, str7, 3, null), this) != coroutine_suspended) {
                                            boolean z9 = false;
                                            DeleteAccountView deleteAccountView7 = null;
                                            String str8 = null;
                                            this.L$0 = null;
                                            this.label = 8;
                                        }
                                    } else {
                                        boolean z10 = false;
                                        DeleteAccountView deleteAccountView8 = null;
                                        String str9 = null;
                                        this.L$0 = null;
                                        this.label = 8;
                                    }
                                } else if (z) {
                                    code = ((Result.GenericError) result).getCode();
                                    if (500 > code && code < 600) {
                                        boolean z11 = false;
                                        DeleteAccountView deleteAccountView9 = null;
                                        String str10 = "Server Error";
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                        this.label = 6;
                                        if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z11, deleteAccountView9, str10, 3, null), this) != coroutine_suspended) {
                                            boolean z12 = false;
                                            DeleteAccountView deleteAccountView10 = null;
                                            String str11 = null;
                                            this.L$0 = null;
                                            this.label = 8;
                                        }
                                    } else {
                                        boolean z13 = false;
                                        DeleteAccountView deleteAccountView11 = null;
                                        String str12 = null;
                                        this.L$0 = null;
                                        this.label = 8;
                                    }
                                } else {
                                    z2 = false;
                                    deleteAccountView = null;
                                    str = "Unknown Error";
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                    this.label = 7;
                                    if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z2, deleteAccountView, str, 3, null), this) != coroutine_suspended) {
                                        boolean z14 = false;
                                        DeleteAccountView deleteAccountView12 = null;
                                        String str13 = null;
                                        this.L$0 = null;
                                        this.label = 8;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    this.label = 2;
                    obj = UserViewModel.this.userRepository.deleteAccountRepo(this.$brand, this.$email, this.$user_id, this);
                    if (obj != coroutine_suspended) {
                        result = (Result) obj;
                        if (result instanceof Result.Success) {
                            z4 = false;
                            str3 = null;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                            this.label = 3;
                            if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z4, new DeleteAccountView((DeleteAccountResponse) ((Result.Success) result).getData()), str3, 5, null), this) != coroutine_suspended) {
                                boolean z15 = false;
                                DeleteAccountView deleteAccountView13 = null;
                                String str14 = null;
                                this.L$0 = null;
                                this.label = 8;
                            }
                        } else if (result instanceof Result.NetworkError) {
                            z3 = false;
                            deleteAccountView2 = null;
                            str2 = "Network Error";
                            this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                            this.label = 4;
                            if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z3, deleteAccountView2, str2, 3, null), this) != coroutine_suspended) {
                                boolean z16 = false;
                                DeleteAccountView deleteAccountView14 = null;
                                String str15 = null;
                                this.L$0 = null;
                                this.label = 8;
                            }
                        } else {
                            z = result instanceof Result.GenericError;
                            if (z) {
                                code2 = ((Result.GenericError) result).getCode();
                                if (400 > code2) {
                                    boolean z17 = false;
                                    DeleteAccountView deleteAccountView15 = null;
                                    String str16 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                } else {
                                    boolean z18 = false;
                                    DeleteAccountView deleteAccountView16 = null;
                                    String str17 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            } else if (z) {
                                code = ((Result.GenericError) result).getCode();
                                if (500 > code) {
                                    boolean z19 = false;
                                    DeleteAccountView deleteAccountView17 = null;
                                    String str18 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                } else {
                                    boolean z110 = false;
                                    DeleteAccountView deleteAccountView18 = null;
                                    String str19 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            } else {
                                z2 = false;
                                deleteAccountView = null;
                                str = "Unknown Error";
                                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                this.label = 7;
                                if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z2, deleteAccountView, str, 3, null), this) != coroutine_suspended) {
                                    boolean z111 = false;
                                    DeleteAccountView deleteAccountView19 = null;
                                    String str110 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                    if (result instanceof Result.Success) {
                        z4 = false;
                        str3 = null;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                        this.label = 3;
                        if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z4, new DeleteAccountView((DeleteAccountResponse) ((Result.Success) result).getData()), str3, 5, null), this) != coroutine_suspended) {
                            boolean z112 = false;
                            DeleteAccountView deleteAccountView110 = null;
                            String str111 = null;
                            this.L$0 = null;
                            this.label = 8;
                        }
                        break;
                    } else {
                        if (result instanceof Result.NetworkError) {
                            z3 = false;
                            deleteAccountView2 = null;
                            str2 = "Network Error";
                            this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                            this.label = 4;
                            if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z3, deleteAccountView2, str2, 3, null), this) != coroutine_suspended) {
                                boolean z113 = false;
                                DeleteAccountView deleteAccountView111 = null;
                                String str112 = null;
                                this.L$0 = null;
                                this.label = 8;
                            }
                        } else {
                            z = result instanceof Result.GenericError;
                            if (z) {
                                code2 = ((Result.GenericError) result).getCode();
                                if (400 > code2) {
                                    boolean z114 = false;
                                    DeleteAccountView deleteAccountView112 = null;
                                    String str113 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                } else {
                                    boolean z115 = false;
                                    DeleteAccountView deleteAccountView113 = null;
                                    String str114 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            } else if (z) {
                                code = ((Result.GenericError) result).getCode();
                                if (500 > code) {
                                    boolean z116 = false;
                                    DeleteAccountView deleteAccountView114 = null;
                                    String str115 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                } else {
                                    boolean z117 = false;
                                    DeleteAccountView deleteAccountView115 = null;
                                    String str116 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            } else {
                                z2 = false;
                                deleteAccountView = null;
                                str = "Unknown Error";
                                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                this.label = 7;
                                if (UserViewModel.this._deleteAccountResult.emit(new DeleteAccountResult(z2, deleteAccountView, str, 3, null), this) != coroutine_suspended) {
                                    boolean z118 = false;
                                    DeleteAccountView deleteAccountView116 = null;
                                    String str117 = null;
                                    this.L$0 = null;
                                    this.label = 8;
                                }
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    boolean z119 = false;
                    DeleteAccountView deleteAccountView117 = null;
                    String str118 = null;
                    this.L$0 = null;
                    this.label = 8;
                    break;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void deleteUser(String brand, String email, String user_id) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(user_id, "user_id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(brand, email, user_id, null), 3, null);
    }
}
