package com.onesignal.user.internal.operations.impl.executors;

import com.onesignal.common.NetworkUtils;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.common.modeling.Model;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.IIdentityBackendService;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.identity.IdentityModelStore;
import com.onesignal.user.internal.operations.DeleteAliasOperation;
import com.onesignal.user.internal.operations.SetAliasOperation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityOperationExecutor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/IdentityOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_identityBackend", "Lcom/onesignal/user/internal/backend/IIdentityBackendService;", "_identityModelStore", "Lcom/onesignal/user/internal/identity/IdentityModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "(Lcom/onesignal/user/internal/backend/IIdentityBackendService;Lcom/onesignal/user/internal/identity/IdentityModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "execute", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "Lcom/onesignal/core/internal/operations/Operation;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IdentityOperationExecutor implements IOperationExecutor {
    public static final String DELETE_ALIAS = "delete-alias";
    public static final String SET_ALIAS = "set-alias";
    private final IRebuildUserService _buildUserService;
    private final IIdentityBackendService _identityBackend;
    private final IdentityModelStore _identityModelStore;

    /* JADX INFO: compiled from: IdentityOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            iArr[NetworkUtils.ResponseStatusType.INVALID.ordinal()] = 2;
            iArr[NetworkUtils.ResponseStatusType.CONFLICT.ordinal()] = 3;
            iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 4;
            iArr[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.IdentityOperationExecutor$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: IdentityOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.IdentityOperationExecutor", f = "IdentityOperationExecutor.kt", i = {0, 0, 1, 1}, l = {36, 71}, m = "execute", n = {"this", "lastOperation", "this", "lastOperation"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOperationExecutor.this.execute(null, this);
        }
    }

    public IdentityOperationExecutor(IIdentityBackendService _identityBackend, IdentityModelStore _identityModelStore, IRebuildUserService _buildUserService) {
        Intrinsics.checkNotNullParameter(_identityBackend, "_identityBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        this._identityBackend = _identityBackend;
        this._identityModelStore = _identityModelStore;
        this._buildUserService = _buildUserService;
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public List<String> getOperations() {
        return CollectionsKt.listOf((Object[]) new String[]{SET_ALIAS, DELETE_ALIAS});
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d5 A[Catch: BackendException -> 0x00f4, TRY_LEAVE, TryCatch #2 {BackendException -> 0x00f4, blocks: (B:29:0x00bc, B:31:0x00d5, B:26:0x0086), top: B:90:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x0124  */
    /* JADX WARN: Code duplicated, block: B:45:0x0130  */
    /* JADX WARN: Code duplicated, block: B:47:0x013b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0141  */
    /* JADX WARN: Code duplicated, block: B:50:0x014d  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0167  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x0200  */
    /* JADX WARN: Code duplicated, block: B:75:0x020c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0217  */
    /* JADX WARN: Code duplicated, block: B:79:0x021d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:80:0x0229  */
    /* JADX WARN: Code duplicated, block: B:81:0x0236  */
    /* JADX WARN: Code duplicated, block: B:82:0x0243  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x019b, code lost:
    
        if (r1.deleteAlias(r2, com.onesignal.user.internal.backend.IdentityConstants.ONESIGNAL_ID, r4, r5, r6) == r0) goto L58;
     */
    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        Operation operation;
        BackendException backendException;
        int i;
        List<Operation> rebuildOperationsIfCurrentUser;
        BackendException backendException2;
        int i2;
        List<Operation> rebuildOperationsIfCurrentUser2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Logging.debug$default("IdentityOperationExecutor(operations: " + list + ')', null, 2, null);
            operation = (Operation) CollectionsKt.last((List) list);
            if (operation instanceof SetAliasOperation) {
                try {
                    IIdentityBackendService iIdentityBackendService = this._identityBackend;
                    String appId = ((SetAliasOperation) operation).getAppId();
                    String onesignalId = ((SetAliasOperation) operation).getOnesignalId();
                    Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to(((SetAliasOperation) operation).getLabel(), ((SetAliasOperation) operation).getValue()));
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = operation;
                    anonymousClass2.label = 1;
                    if (iIdentityBackendService.setAlias(appId, IdentityConstants.ONESIGNAL_ID, onesignalId, mapMapOf, anonymousClass2) == coroutine_suspended) {
                    }
                    if (Intrinsics.areEqual(this._identityModelStore.getModel().getOnesignalId(), ((SetAliasOperation) operation).getOnesignalId())) {
                        Model.setStringProperty$default(this._identityModelStore.getModel(), ((SetAliasOperation) operation).getLabel(), ((SetAliasOperation) operation).getValue(), ModelChangeTags.HYDRATE, false, 8, null);
                    }
                } catch (BackendException e) {
                    backendException = e;
                    i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(backendException.getStatusCode()).ordinal()];
                    if (i != 1) {
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                    }
                    if (i != 2) {
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                    }
                    if (i != 3) {
                        return new ExecutionResponse(ExecutionResult.FAIL_CONFLICT, null, null, 6, null);
                    }
                    if (i != 4) {
                        return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                    }
                    if (i == 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SetAliasOperation setAliasOperation = (SetAliasOperation) operation;
                    rebuildOperationsIfCurrentUser = this._buildUserService.getRebuildOperationsIfCurrentUser(setAliasOperation.getAppId(), setAliasOperation.getOnesignalId());
                    if (rebuildOperationsIfCurrentUser == null) {
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                    }
                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, 2, null);
                }
            } else if (operation instanceof DeleteAliasOperation) {
                try {
                    IIdentityBackendService iIdentityBackendService2 = this._identityBackend;
                    String appId2 = ((DeleteAliasOperation) operation).getAppId();
                    String onesignalId2 = ((DeleteAliasOperation) operation).getOnesignalId();
                    String label = ((DeleteAliasOperation) operation).getLabel();
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = operation;
                    anonymousClass2.label = 2;
                } catch (BackendException e2) {
                    backendException2 = e2;
                    i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(backendException2.getStatusCode()).ordinal()];
                    if (i2 != 1) {
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                    }
                    if (i2 != 2) {
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                    }
                    if (i2 != 3) {
                        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
                    }
                    if (i2 != 4) {
                        return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                    }
                    if (i2 == 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DeleteAliasOperation deleteAliasOperation = (DeleteAliasOperation) operation;
                    rebuildOperationsIfCurrentUser2 = this._buildUserService.getRebuildOperationsIfCurrentUser(deleteAliasOperation.getAppId(), deleteAliasOperation.getOnesignalId());
                    if (rebuildOperationsIfCurrentUser2 == null) {
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                    }
                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser2, 2, null);
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            Operation operation2 = (Operation) anonymousClass2.L$1;
            IdentityOperationExecutor identityOperationExecutor = (IdentityOperationExecutor) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                operation = operation2;
                this = identityOperationExecutor;
                if (Intrinsics.areEqual(this._identityModelStore.getModel().getOnesignalId(), ((SetAliasOperation) operation).getOnesignalId())) {
                    Model.setStringProperty$default(this._identityModelStore.getModel(), ((SetAliasOperation) operation).getLabel(), ((SetAliasOperation) operation).getValue(), ModelChangeTags.HYDRATE, false, 8, null);
                }
            } catch (BackendException e3) {
                backendException = e3;
                operation = operation2;
                this = identityOperationExecutor;
                i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(backendException.getStatusCode()).ordinal()];
                if (i != 1) {
                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                }
                if (i != 2) {
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
                if (i != 3) {
                    return new ExecutionResponse(ExecutionResult.FAIL_CONFLICT, null, null, 6, null);
                }
                if (i != 4) {
                    return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                }
                if (i == 5) {
                    throw new NoWhenBranchMatchedException();
                }
                SetAliasOperation setAliasOperation2 = (SetAliasOperation) operation;
                rebuildOperationsIfCurrentUser = this._buildUserService.getRebuildOperationsIfCurrentUser(setAliasOperation2.getAppId(), setAliasOperation2.getOnesignalId());
                if (rebuildOperationsIfCurrentUser == null) {
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, 2, null);
            }
        } else if (i3 == 2) {
            Operation operation3 = (Operation) anonymousClass2.L$1;
            IdentityOperationExecutor identityOperationExecutor2 = (IdentityOperationExecutor) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                operation = operation3;
                this = identityOperationExecutor2;
                if (Intrinsics.areEqual(this._identityModelStore.getModel().getOnesignalId(), ((DeleteAliasOperation) operation).getOnesignalId())) {
                    Model.setOptStringProperty$default(this._identityModelStore.getModel(), ((DeleteAliasOperation) operation).getLabel(), null, ModelChangeTags.HYDRATE, false, 8, null);
                }
            } catch (BackendException e4) {
                backendException2 = e4;
                operation = operation3;
                this = identityOperationExecutor2;
                i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(backendException2.getStatusCode()).ordinal()];
                if (i2 != 1) {
                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                }
                if (i2 != 2) {
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
                if (i2 != 3) {
                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
                }
                if (i2 != 4) {
                    return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                }
                if (i2 == 5) {
                    throw new NoWhenBranchMatchedException();
                }
                DeleteAliasOperation deleteAliasOperation2 = (DeleteAliasOperation) operation;
                rebuildOperationsIfCurrentUser2 = this._buildUserService.getRebuildOperationsIfCurrentUser(deleteAliasOperation2.getAppId(), deleteAliasOperation2.getOnesignalId());
                if (rebuildOperationsIfCurrentUser2 == null) {
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser2, 2, null);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
    }
}
