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
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.IUserBackendService;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.backend.PropertiesDeltasObject;
import com.onesignal.user.internal.backend.PropertiesObject;
import com.onesignal.user.internal.backend.PurchaseObject;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.identity.IdentityModelStore;
import com.onesignal.user.internal.operations.DeleteTagOperation;
import com.onesignal.user.internal.operations.PurchaseInfo;
import com.onesignal.user.internal.operations.SetPropertyOperation;
import com.onesignal.user.internal.operations.SetTagOperation;
import com.onesignal.user.internal.operations.TrackPurchaseOperation;
import com.onesignal.user.internal.operations.TrackSessionEndOperation;
import com.onesignal.user.internal.operations.TrackSessionStartOperation;
import com.onesignal.user.internal.properties.PropertiesModelStore;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/UpdateUserOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_userBackend", "Lcom/onesignal/user/internal/backend/IUserBackendService;", "_identityModelStore", "Lcom/onesignal/user/internal/identity/IdentityModelStore;", "_propertiesModelStore", "Lcom/onesignal/user/internal/properties/PropertiesModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "(Lcom/onesignal/user/internal/backend/IUserBackendService;Lcom/onesignal/user/internal/identity/IdentityModelStore;Lcom/onesignal/user/internal/properties/PropertiesModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "execute", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "ops", "Lcom/onesignal/core/internal/operations/Operation;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UpdateUserOperationExecutor implements IOperationExecutor {
    public static final String DELETE_TAG = "delete-tag";
    public static final String SET_PROPERTY = "set-property";
    public static final String SET_TAG = "set-tag";
    public static final String TRACK_PURCHASE = "track-purchase";
    public static final String TRACK_SESSION_END = "track-session-end";
    public static final String TRACK_SESSION_START = "track-session-start";
    private final IRebuildUserService _buildUserService;
    private final IdentityModelStore _identityModelStore;
    private final PropertiesModelStore _propertiesModelStore;
    private final IUserBackendService _userBackend;

    /* JADX INFO: compiled from: UpdateUserOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 2;
            iArr[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.UpdateUserOperationExecutor$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateUserOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.UpdateUserOperationExecutor", f = "UpdateUserOperationExecutor.kt", i = {0, 0, 0, 0}, l = {122}, m = "execute", n = {"this", "ops", "appId", "onesignalId"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateUserOperationExecutor.this.execute(null, this);
        }
    }

    public UpdateUserOperationExecutor(IUserBackendService _userBackend, IdentityModelStore _identityModelStore, PropertiesModelStore _propertiesModelStore, IRebuildUserService _buildUserService) {
        Intrinsics.checkNotNullParameter(_userBackend, "_userBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        this._userBackend = _userBackend;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._buildUserService = _buildUserService;
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public List<String> getOperations() {
        return CollectionsKt.listOf((Object[]) new String[]{SET_TAG, DELETE_TAG, SET_PROPERTY, TRACK_SESSION_START, TRACK_SESSION_END, TRACK_PURCHASE});
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:112:0x030a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0315  */
    /* JADX WARN: Code duplicated, block: B:115:0x0322  */
    /* JADX WARN: Code duplicated, block: B:128:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x02ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x024d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0249 A[Catch: BackendException -> 0x02c8, TryCatch #1 {BackendException -> 0x02c8, blocks: (B:79:0x0237, B:81:0x0249, B:82:0x024d, B:84:0x0253, B:86:0x025d, B:87:0x0283, B:89:0x0287, B:90:0x02a7, B:92:0x02ab), top: B:121:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0253 A[Catch: BackendException -> 0x02c8, TryCatch #1 {BackendException -> 0x02c8, blocks: (B:79:0x0237, B:81:0x0249, B:82:0x024d, B:84:0x0253, B:86:0x025d, B:87:0x0283, B:89:0x0287, B:90:0x02a7, B:92:0x02ab), top: B:121:0x0237 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public Object execute(List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        String onesignalId;
        String str;
        String str2;
        int iIntValue;
        long sessionTime;
        BigDecimal amountSpent;
        ArrayList arrayList;
        int i;
        List<Operation> rebuildOperationsIfCurrentUser;
        UpdateUserOperationExecutor updateUserOperationExecutor = this;
        List<? extends Operation> list2 = list;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = updateUserOperationExecutor.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = updateUserOperationExecutor.new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                String str3 = (String) anonymousClass2.L$3;
                str2 = (String) anonymousClass2.L$2;
                list2 = (List) anonymousClass2.L$1;
                UpdateUserOperationExecutor updateUserOperationExecutor2 = (UpdateUserOperationExecutor) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    onesignalId = str3;
                    updateUserOperationExecutor = updateUserOperationExecutor2;
                    try {
                        if (Intrinsics.areEqual(updateUserOperationExecutor._identityModelStore.getModel().getOnesignalId(), onesignalId)) {
                            for (Operation operation : list2) {
                                if (operation instanceof SetTagOperation) {
                                    Model.setStringProperty$default(updateUserOperationExecutor._propertiesModelStore.getModel().getTags(), ((SetTagOperation) operation).getKey(), ((SetTagOperation) operation).getValue(), ModelChangeTags.HYDRATE, false, 8, null);
                                } else if (operation instanceof DeleteTagOperation) {
                                    Model.setOptStringProperty$default(updateUserOperationExecutor._propertiesModelStore.getModel().getTags(), ((DeleteTagOperation) operation).getKey(), null, ModelChangeTags.HYDRATE, false, 8, null);
                                } else if (operation instanceof SetPropertyOperation) {
                                    Model.setOptAnyProperty$default(updateUserOperationExecutor._propertiesModelStore.getModel(), ((SetPropertyOperation) operation).getProperty(), ((SetPropertyOperation) operation).getValue(), ModelChangeTags.HYDRATE, false, 8, null);
                                }
                            }
                        }
                        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
                    } catch (BackendException e) {
                        e = e;
                        i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                        if (i == 1) {
                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                        }
                        if (i == 2) {
                            return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                        }
                        if (i == 3) {
                            rebuildOperationsIfCurrentUser = updateUserOperationExecutor._buildUserService.getRebuildOperationsIfCurrentUser(str2, onesignalId);
                            if (rebuildOperationsIfCurrentUser == null) {
                                return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                            }
                            return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, 2, null);
                        }
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                    }
                } catch (BackendException e2) {
                    e = e2;
                    onesignalId = str3;
                    updateUserOperationExecutor = updateUserOperationExecutor2;
                    i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                    if (i == 1) {
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                    }
                    if (i == 2) {
                        return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                    }
                    if (i == 3) {
                        rebuildOperationsIfCurrentUser = updateUserOperationExecutor._buildUserService.getRebuildOperationsIfCurrentUser(str2, onesignalId);
                        if (rebuildOperationsIfCurrentUser == null) {
                            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                        }
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, 2, null);
                    }
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Logging.log(LogLevel.DEBUG, "UpdateUserOperationExecutor(operation: " + list2 + ')');
        String appId = null;
        PropertiesObject propertiesObject = new PropertiesObject(null, null, null, null, null, null, 63, null);
        PropertiesDeltasObject propertiesDeltasObject = new PropertiesDeltasObject(null, null, null, null, 15, null);
        onesignalId = null;
        PropertiesDeltasObject propertiesDeltasObject2 = propertiesDeltasObject;
        boolean z = 0;
        PropertiesObject propertiesObjectCreatePropertiesFromOperation = propertiesObject;
        for (Operation operation2 : list2) {
            if (operation2 instanceof SetTagOperation) {
                if (appId == null) {
                    SetTagOperation setTagOperation = (SetTagOperation) operation2;
                    String appId2 = setTagOperation.getAppId();
                    onesignalId = setTagOperation.getOnesignalId();
                    appId = appId2;
                }
                propertiesObjectCreatePropertiesFromOperation = PropertyOperationHelper.INSTANCE.createPropertiesFromOperation((SetTagOperation) operation2, propertiesObjectCreatePropertiesFromOperation);
            } else if (operation2 instanceof DeleteTagOperation) {
                if (appId == null) {
                    DeleteTagOperation deleteTagOperation = (DeleteTagOperation) operation2;
                    String appId3 = deleteTagOperation.getAppId();
                    onesignalId = deleteTagOperation.getOnesignalId();
                    appId = appId3;
                }
                propertiesObjectCreatePropertiesFromOperation = PropertyOperationHelper.INSTANCE.createPropertiesFromOperation((DeleteTagOperation) operation2, propertiesObjectCreatePropertiesFromOperation);
            } else if (operation2 instanceof SetPropertyOperation) {
                if (appId == null) {
                    SetPropertyOperation setPropertyOperation = (SetPropertyOperation) operation2;
                    String appId4 = setPropertyOperation.getAppId();
                    onesignalId = setPropertyOperation.getOnesignalId();
                    appId = appId4;
                }
                propertiesObjectCreatePropertiesFromOperation = PropertyOperationHelper.INSTANCE.createPropertiesFromOperation((SetPropertyOperation) operation2, propertiesObjectCreatePropertiesFromOperation);
            } else if (operation2 instanceof TrackSessionStartOperation) {
                if (appId == null) {
                    TrackSessionStartOperation trackSessionStartOperation = (TrackSessionStartOperation) operation2;
                    appId = trackSessionStartOperation.getAppId();
                    onesignalId = trackSessionStartOperation.getOnesignalId();
                }
                if (propertiesDeltasObject2.getSessionCount() != null) {
                    Integer sessionCount = propertiesDeltasObject2.getSessionCount();
                    Intrinsics.checkNotNull(sessionCount);
                    iIntValue = sessionCount.intValue() + i3;
                } else {
                    iIntValue = i3;
                }
                propertiesDeltasObject2 = new PropertiesDeltasObject(propertiesDeltasObject2.getSessionTime(), Boxing.boxInt(iIntValue), propertiesDeltasObject2.getAmountSpent(), propertiesDeltasObject2.getPurchases());
                z = i3;
            } else if (operation2 instanceof TrackSessionEndOperation) {
                if (appId == null) {
                    TrackSessionEndOperation trackSessionEndOperation = (TrackSessionEndOperation) operation2;
                    String appId5 = trackSessionEndOperation.getAppId();
                    onesignalId = trackSessionEndOperation.getOnesignalId();
                    appId = appId5;
                }
                if (propertiesDeltasObject2.getSessionTime() != null) {
                    Long sessionTime2 = propertiesDeltasObject2.getSessionTime();
                    Intrinsics.checkNotNull(sessionTime2);
                    sessionTime = sessionTime2.longValue() + ((TrackSessionEndOperation) operation2).getSessionTime();
                } else {
                    sessionTime = ((TrackSessionEndOperation) operation2).getSessionTime();
                }
                propertiesDeltasObject2 = new PropertiesDeltasObject(Boxing.boxLong(sessionTime), propertiesDeltasObject2.getSessionCount(), propertiesDeltasObject2.getAmountSpent(), propertiesDeltasObject2.getPurchases());
            } else if (operation2 instanceof TrackPurchaseOperation) {
                if (appId == null) {
                    TrackPurchaseOperation trackPurchaseOperation = (TrackPurchaseOperation) operation2;
                    String appId6 = trackPurchaseOperation.getAppId();
                    onesignalId = trackPurchaseOperation.getOnesignalId();
                    appId = appId6;
                }
                if (propertiesDeltasObject2.getAmountSpent() != null) {
                    BigDecimal amountSpent2 = propertiesDeltasObject2.getAmountSpent();
                    Intrinsics.checkNotNull(amountSpent2);
                    amountSpent = amountSpent2.add(((TrackPurchaseOperation) operation2).getAmountSpent());
                    Intrinsics.checkNotNullExpressionValue(amountSpent, "this.add(other)");
                } else {
                    amountSpent = ((TrackPurchaseOperation) operation2).getAmountSpent();
                }
                if (propertiesDeltasObject2.getPurchases() != null) {
                    List<PurchaseObject> purchases = propertiesDeltasObject2.getPurchases();
                    Intrinsics.checkNotNull(purchases);
                    arrayList = CollectionsKt.toMutableList((Collection) purchases);
                } else {
                    arrayList = new ArrayList();
                }
                for (PurchaseInfo purchaseInfo : ((TrackPurchaseOperation) operation2).getPurchases()) {
                    arrayList.add(new PurchaseObject(purchaseInfo.getSku(), purchaseInfo.getIso(), purchaseInfo.getAmount()));
                    appId = appId;
                }
                propertiesDeltasObject2 = new PropertiesDeltasObject(propertiesDeltasObject2.getSessionTime(), propertiesDeltasObject2.getSessionCount(), amountSpent, arrayList);
                appId = appId;
                i3 = 1;
            }
        }
        if (appId != null && onesignalId != null) {
            try {
                IUserBackendService iUserBackendService = updateUserOperationExecutor._userBackend;
                anonymousClass2.L$0 = updateUserOperationExecutor;
                anonymousClass2.L$1 = list2;
                anonymousClass2.L$2 = appId;
                anonymousClass2.L$3 = onesignalId;
                anonymousClass2.label = 1;
                str = appId;
                try {
                    if (iUserBackendService.updateUser(str, IdentityConstants.ONESIGNAL_ID, onesignalId, propertiesObjectCreatePropertiesFromOperation, z, propertiesDeltasObject2, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    if (Intrinsics.areEqual(updateUserOperationExecutor._identityModelStore.getModel().getOnesignalId(), onesignalId)) {
                        while (r0.hasNext()) {
                            if (operation instanceof SetTagOperation) {
                                Model.setStringProperty$default(updateUserOperationExecutor._propertiesModelStore.getModel().getTags(), ((SetTagOperation) operation).getKey(), ((SetTagOperation) operation).getValue(), ModelChangeTags.HYDRATE, false, 8, null);
                            } else if (operation instanceof DeleteTagOperation) {
                                Model.setOptStringProperty$default(updateUserOperationExecutor._propertiesModelStore.getModel().getTags(), ((DeleteTagOperation) operation).getKey(), null, ModelChangeTags.HYDRATE, false, 8, null);
                            } else if (operation instanceof SetPropertyOperation) {
                                Model.setOptAnyProperty$default(updateUserOperationExecutor._propertiesModelStore.getModel(), ((SetPropertyOperation) operation).getProperty(), ((SetPropertyOperation) operation).getValue(), ModelChangeTags.HYDRATE, false, 8, null);
                            }
                        }
                    }
                } catch (BackendException e3) {
                    e = e3;
                    str2 = str;
                    i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                    if (i == 1) {
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                    }
                    if (i == 2) {
                        return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                    }
                    if (i == 3) {
                        rebuildOperationsIfCurrentUser = updateUserOperationExecutor._buildUserService.getRebuildOperationsIfCurrentUser(str2, onesignalId);
                        if (rebuildOperationsIfCurrentUser == null) {
                            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                        }
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, 2, null);
                    }
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
            } catch (BackendException e4) {
                e = e4;
                str = appId;
            }
        }
        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
    }
}
