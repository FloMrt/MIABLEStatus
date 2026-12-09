package com.onesignal.user.internal.operations.impl.executors;

import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.DeviceUtils;
import com.onesignal.common.NetworkUtils;
import com.onesignal.common.OneSignalUtils;
import com.onesignal.common.RootToolsInternalMethods;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.common.modeling.Model;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.ISubscriptionBackendService;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.backend.SubscriptionObject;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.operations.CreateSubscriptionOperation;
import com.onesignal.user.internal.operations.DeleteSubscriptionOperation;
import com.onesignal.user.internal.operations.TransferSubscriptionOperation;
import com.onesignal.user.internal.operations.UpdateSubscriptionOperation;
import com.onesignal.user.internal.subscriptions.SubscriptionModel;
import com.onesignal.user.internal.subscriptions.SubscriptionModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import com.yalantis.ucrop.UCrop;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J'\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u00020\u00192\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010#J\u0019\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010'J'\u0010(\u001a\u00020\u00192\u0006\u0010%\u001a\u00020)2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010*R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/SubscriptionOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_subscriptionBackend", "Lcom/onesignal/user/internal/backend/ISubscriptionBackendService;", "_deviceService", "Lcom/onesignal/core/internal/device/IDeviceService;", "_applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "_subscriptionModelStore", "Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "(Lcom/onesignal/user/internal/backend/ISubscriptionBackendService;Lcom/onesignal/core/internal/device/IDeviceService;Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "convert", "Lcom/onesignal/user/internal/backend/SubscriptionObjectType;", "subscriptionType", "Lcom/onesignal/user/internal/subscriptions/SubscriptionType;", "createSubscription", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "createOperation", "Lcom/onesignal/user/internal/operations/CreateSubscriptionOperation;", "Lcom/onesignal/core/internal/operations/Operation;", "(Lcom/onesignal/user/internal/operations/CreateSubscriptionOperation;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSubscription", "op", "Lcom/onesignal/user/internal/operations/DeleteSubscriptionOperation;", "(Lcom/onesignal/user/internal/operations/DeleteSubscriptionOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transferSubscription", "startingOperation", "Lcom/onesignal/user/internal/operations/TransferSubscriptionOperation;", "(Lcom/onesignal/user/internal/operations/TransferSubscriptionOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSubscription", "Lcom/onesignal/user/internal/operations/UpdateSubscriptionOperation;", "(Lcom/onesignal/user/internal/operations/UpdateSubscriptionOperation;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SubscriptionOperationExecutor implements IOperationExecutor {
    public static final String CREATE_SUBSCRIPTION = "create-subscription";
    public static final String DELETE_SUBSCRIPTION = "delete-subscription";
    public static final String TRANSFER_SUBSCRIPTION = "transfer-subscription";
    public static final String UPDATE_SUBSCRIPTION = "update-subscription";
    private final IApplicationService _applicationService;
    private final IRebuildUserService _buildUserService;
    private final ConfigModelStore _configModelStore;
    private final IDeviceService _deviceService;
    private final ISubscriptionBackendService _subscriptionBackend;
    private final SubscriptionModelStore _subscriptionModelStore;

    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[NetworkUtils.ResponseStatusType.values().length];
            iArr[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            iArr[NetworkUtils.ResponseStatusType.CONFLICT.ordinal()] = 2;
            iArr[NetworkUtils.ResponseStatusType.INVALID.ordinal()] = 3;
            iArr[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 4;
            iArr[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SubscriptionType.values().length];
            iArr2[SubscriptionType.SMS.ordinal()] = 1;
            iArr2[SubscriptionType.EMAIL.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor$createSubscription$1, reason: invalid class name */
    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", i = {0, 0}, l = {UCrop.RESULT_ERROR}, m = "createSubscription", n = {"this", "createOperation"}, s = {"L$0", "L$1"})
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
            return SubscriptionOperationExecutor.this.createSubscription(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor$deleteSubscription$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", i = {0, 0}, l = {236}, m = "deleteSubscription", n = {"this", "op"}, s = {"L$0", "L$1"})
    static final class C03481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03481(Continuation<? super C03481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionOperationExecutor.this.deleteSubscription(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor$transferSubscription$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", i = {}, l = {200}, m = "transferSubscription", n = {}, s = {})
    static final class C03491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03491(Continuation<? super C03491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionOperationExecutor.this.transferSubscription(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor$updateSubscription$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", i = {0}, l = {166}, m = "updateSubscription", n = {"lastOperation"}, s = {"L$0"})
    static final class C03501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03501(Continuation<? super C03501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubscriptionOperationExecutor.this.updateSubscription(null, null, this);
        }
    }

    public SubscriptionOperationExecutor(ISubscriptionBackendService _subscriptionBackend, IDeviceService _deviceService, IApplicationService _applicationService, SubscriptionModelStore _subscriptionModelStore, ConfigModelStore _configModelStore, IRebuildUserService _buildUserService) {
        Intrinsics.checkNotNullParameter(_subscriptionBackend, "_subscriptionBackend");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_subscriptionModelStore, "_subscriptionModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        this._subscriptionBackend = _subscriptionBackend;
        this._deviceService = _deviceService;
        this._applicationService = _applicationService;
        this._subscriptionModelStore = _subscriptionModelStore;
        this._configModelStore = _configModelStore;
        this._buildUserService = _buildUserService;
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public List<String> getOperations() {
        return CollectionsKt.listOf((Object[]) new String[]{CREATE_SUBSCRIPTION, UPDATE_SUBSCRIPTION, DELETE_SUBSCRIPTION, TRANSFER_SUBSCRIPTION});
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public Object execute(List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) throws Exception {
        Logging.log(LogLevel.DEBUG, "SubscriptionOperationExecutor(operations: " + list + ')');
        Operation operation = (Operation) CollectionsKt.first((List) list);
        if (operation instanceof CreateSubscriptionOperation) {
            return createSubscription((CreateSubscriptionOperation) operation, list, continuation);
        }
        List<? extends Operation> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((Operation) it2.next()) instanceof DeleteSubscriptionOperation) {
                    for (Object obj : list2) {
                        if (((Operation) obj) instanceof DeleteSubscriptionOperation) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.onesignal.user.internal.operations.DeleteSubscriptionOperation");
                            return deleteSubscription((DeleteSubscriptionOperation) obj, continuation);
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
        }
        if (operation instanceof UpdateSubscriptionOperation) {
            return updateSubscription((UpdateSubscriptionOperation) operation, list, continuation);
        }
        if (operation instanceof TransferSubscriptionOperation) {
            return transferSubscription((TransferSubscriptionOperation) operation, continuation);
        }
        throw new Exception("Unrecognized operation: " + operation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:57:0x0131 A[Catch: BackendException -> 0x0192, TryCatch #1 {BackendException -> 0x0192, blocks: (B:55:0x012c, B:57:0x0131, B:59:0x013e, B:61:0x014c, B:62:0x015a, B:64:0x0170, B:65:0x017b, B:52:0x0121), top: B:95:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x013e A[Catch: BackendException -> 0x0192, TryCatch #1 {BackendException -> 0x0192, blocks: (B:55:0x012c, B:57:0x0131, B:59:0x013e, B:61:0x014c, B:62:0x015a, B:64:0x0170, B:65:0x017b, B:52:0x0121), top: B:95:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c A[Catch: BackendException -> 0x0192, TryCatch #1 {BackendException -> 0x0192, blocks: (B:55:0x012c, B:57:0x0131, B:59:0x013e, B:61:0x014c, B:62:0x015a, B:64:0x0170, B:65:0x017b, B:52:0x0121), top: B:95:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0170 A[Catch: BackendException -> 0x0192, TryCatch #1 {BackendException -> 0x0192, blocks: (B:55:0x012c, B:57:0x0131, B:59:0x013e, B:61:0x014c, B:62:0x015a, B:64:0x0170, B:65:0x017b, B:52:0x0121), top: B:95:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fd  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object createSubscription(CreateSubscriptionOperation createSubscriptionOperation, List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        Operation operationPrevious;
        String address;
        SubscriptionStatus status;
        CreateSubscriptionOperation createSubscriptionOperation2;
        Object objCreateSubscription;
        int i;
        String str;
        SubscriptionModel subscriptionModel;
        SubscriptionOperationExecutor subscriptionOperationExecutor = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = subscriptionOperationExecutor.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = subscriptionOperationExecutor.new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                CreateSubscriptionOperation createSubscriptionOperation3 = (CreateSubscriptionOperation) anonymousClass2.L$1;
                SubscriptionOperationExecutor subscriptionOperationExecutor2 = (SubscriptionOperationExecutor) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objCreateSubscription = obj;
                    createSubscriptionOperation2 = createSubscriptionOperation3;
                    subscriptionOperationExecutor = subscriptionOperationExecutor2;
                    str = (String) objCreateSubscription;
                    if (str == null) {
                        return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
                    }
                    subscriptionModel = (SubscriptionModel) subscriptionOperationExecutor._subscriptionModelStore.get(createSubscriptionOperation2.getSubscriptionId());
                    if (subscriptionModel != null) {
                        Model.setStringProperty$default(subscriptionModel, "id", str, ModelChangeTags.HYDRATE, false, 8, null);
                    }
                    if (Intrinsics.areEqual(subscriptionOperationExecutor._configModelStore.getModel().getPushSubscriptionId(), createSubscriptionOperation2.getSubscriptionId())) {
                        subscriptionOperationExecutor._configModelStore.getModel().setPushSubscriptionId(str);
                    }
                    return new ExecutionResponse(ExecutionResult.SUCCESS, MapsKt.mapOf(TuplesKt.to(createSubscriptionOperation2.getSubscriptionId(), str)), null, 4, null);
                } catch (BackendException e) {
                    e = e;
                    createSubscriptionOperation2 = createSubscriptionOperation3;
                    subscriptionOperationExecutor = subscriptionOperationExecutor2;
                    i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                    if (i != 1) {
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                    }
                    if (i != 2 || i == 3) {
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                    }
                    if (i == 4) {
                        return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
                    }
                    if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List<Operation> rebuildOperationsIfCurrentUser = subscriptionOperationExecutor._buildUserService.getRebuildOperationsIfCurrentUser(createSubscriptionOperation2.getAppId(), createSubscriptionOperation2.getOnesignalId());
                    if (rebuildOperationsIfCurrentUser == null) {
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                    }
                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, 2, null);
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<? extends Operation> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((Operation) it2.next()) instanceof DeleteSubscriptionOperation) {
                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
                }
            }
        }
        ListIterator<? extends Operation> listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                operationPrevious = null;
                break;
            }
            operationPrevious = listIterator.previous();
        } while (!(operationPrevious instanceof UpdateSubscriptionOperation));
        UpdateSubscriptionOperation updateSubscriptionOperation = (UpdateSubscriptionOperation) operationPrevious;
        boolean enabled = updateSubscriptionOperation != null ? updateSubscriptionOperation.getEnabled() : createSubscriptionOperation.getEnabled();
        if (updateSubscriptionOperation == null || (address = updateSubscriptionOperation.getAddress()) == null) {
            address = createSubscriptionOperation.getAddress();
        }
        String str2 = address;
        if (updateSubscriptionOperation == null || (status = updateSubscriptionOperation.getStatus()) == null) {
            status = createSubscriptionOperation.getStatus();
        }
        try {
            SubscriptionObject subscriptionObject = new SubscriptionObject(null, subscriptionOperationExecutor.convert(createSubscriptionOperation.getType()), str2, Boxing.boxBoolean(enabled), Boxing.boxInt(status.getValue()), OneSignalUtils.SDK_VERSION, Build.MODEL, Build.VERSION.RELEASE, Boxing.boxBoolean(RootToolsInternalMethods.INSTANCE.isRooted()), DeviceUtils.INSTANCE.getNetType(subscriptionOperationExecutor._applicationService.getAppContext()), DeviceUtils.INSTANCE.getCarrierName(subscriptionOperationExecutor._applicationService.getAppContext()), AndroidUtils.INSTANCE.getAppVersion(subscriptionOperationExecutor._applicationService.getAppContext()));
            ISubscriptionBackendService iSubscriptionBackendService = subscriptionOperationExecutor._subscriptionBackend;
            String appId = createSubscriptionOperation.getAppId();
            String onesignalId = createSubscriptionOperation.getOnesignalId();
            anonymousClass2.L$0 = subscriptionOperationExecutor;
            createSubscriptionOperation2 = createSubscriptionOperation;
            try {
                anonymousClass2.L$1 = createSubscriptionOperation2;
                anonymousClass2.label = 1;
                objCreateSubscription = iSubscriptionBackendService.createSubscription(appId, IdentityConstants.ONESIGNAL_ID, onesignalId, subscriptionObject, anonymousClass2);
                if (objCreateSubscription == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) objCreateSubscription;
                if (str == null) {
                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
                }
                subscriptionModel = (SubscriptionModel) subscriptionOperationExecutor._subscriptionModelStore.get(createSubscriptionOperation2.getSubscriptionId());
                if (subscriptionModel != null) {
                    Model.setStringProperty$default(subscriptionModel, "id", str, ModelChangeTags.HYDRATE, false, 8, null);
                }
                if (Intrinsics.areEqual(subscriptionOperationExecutor._configModelStore.getModel().getPushSubscriptionId(), createSubscriptionOperation2.getSubscriptionId())) {
                    subscriptionOperationExecutor._configModelStore.getModel().setPushSubscriptionId(str);
                }
                return new ExecutionResponse(ExecutionResult.SUCCESS, MapsKt.mapOf(TuplesKt.to(createSubscriptionOperation2.getSubscriptionId(), str)), null, 4, null);
            } catch (BackendException e2) {
                e = e2;
                i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                if (i != 1) {
                    return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                }
                if (i != 2) {
                }
                return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
            }
        } catch (BackendException e3) {
            e = e3;
            createSubscriptionOperation2 = createSubscriptionOperation;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00de  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:32:0x011e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object updateSubscription(UpdateSubscriptionOperation updateSubscriptionOperation, List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) {
        C03501 c03501;
        UpdateSubscriptionOperation updateSubscriptionOperation2;
        int i;
        if (continuation instanceof C03501) {
            c03501 = (C03501) continuation;
            if ((c03501.label & Integer.MIN_VALUE) != 0) {
                c03501.label -= Integer.MIN_VALUE;
            } else {
                c03501 = new C03501(continuation);
            }
        } else {
            c03501 = new C03501(continuation);
        }
        Object obj = c03501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03501.label;
        if (i2 != 0) {
            if (i2 == 1) {
                updateSubscriptionOperation2 = (UpdateSubscriptionOperation) c03501.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
                } catch (BackendException e) {
                    e = e;
                    i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
                    if (i != 1) {
                        return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
                    }
                    if (i != 5) {
                        return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, CollectionsKt.listOf(new CreateSubscriptionOperation(updateSubscriptionOperation2.getAppId(), updateSubscriptionOperation2.getOnesignalId(), updateSubscriptionOperation2.getSubscriptionId(), updateSubscriptionOperation2.getType(), updateSubscriptionOperation2.getEnabled(), updateSubscriptionOperation2.getAddress(), updateSubscriptionOperation2.getStatus())), 2, null);
                    }
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Object objLast = CollectionsKt.last((List<? extends Object>) list);
        Intrinsics.checkNotNull(objLast, "null cannot be cast to non-null type com.onesignal.user.internal.operations.UpdateSubscriptionOperation");
        UpdateSubscriptionOperation updateSubscriptionOperation3 = (UpdateSubscriptionOperation) objLast;
        try {
            SubscriptionObject subscriptionObject = new SubscriptionObject(null, convert(updateSubscriptionOperation3.getType()), updateSubscriptionOperation3.getAddress(), Boxing.boxBoolean(updateSubscriptionOperation3.getEnabled()), Boxing.boxInt(updateSubscriptionOperation3.getStatus().getValue()), OneSignalUtils.SDK_VERSION, Build.MODEL, Build.VERSION.RELEASE, Boxing.boxBoolean(RootToolsInternalMethods.INSTANCE.isRooted()), DeviceUtils.INSTANCE.getNetType(this._applicationService.getAppContext()), DeviceUtils.INSTANCE.getCarrierName(this._applicationService.getAppContext()), AndroidUtils.INSTANCE.getAppVersion(this._applicationService.getAppContext()));
            ISubscriptionBackendService iSubscriptionBackendService = this._subscriptionBackend;
            String appId = updateSubscriptionOperation3.getAppId();
            String subscriptionId = updateSubscriptionOperation3.getSubscriptionId();
            c03501.L$0 = updateSubscriptionOperation3;
            c03501.label = 1;
            if (iSubscriptionBackendService.updateSubscription(appId, subscriptionId, subscriptionObject, c03501) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
        } catch (BackendException e2) {
            e = e2;
            updateSubscriptionOperation2 = updateSubscriptionOperation3;
            i = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
            if (i != 1) {
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
            }
            if (i != 5) {
                return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, CollectionsKt.listOf(new CreateSubscriptionOperation(updateSubscriptionOperation2.getAppId(), updateSubscriptionOperation2.getOnesignalId(), updateSubscriptionOperation2.getSubscriptionId(), updateSubscriptionOperation2.getType(), updateSubscriptionOperation2.getEnabled(), updateSubscriptionOperation2.getAddress(), updateSubscriptionOperation2.getStatus())), 2, null);
            }
            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object transferSubscription(TransferSubscriptionOperation transferSubscriptionOperation, Continuation<? super ExecutionResponse> continuation) {
        C03491 c03491;
        if (continuation instanceof C03491) {
            c03491 = (C03491) continuation;
            if ((c03491.label & Integer.MIN_VALUE) != 0) {
                c03491.label -= Integer.MIN_VALUE;
            } else {
                c03491 = new C03491(continuation);
            }
        } else {
            c03491 = new C03491(continuation);
        }
        C03491 c03492 = c03491;
        Object obj = c03492.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03492.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ISubscriptionBackendService iSubscriptionBackendService = this._subscriptionBackend;
                String appId = transferSubscriptionOperation.getAppId();
                String subscriptionId = transferSubscriptionOperation.getSubscriptionId();
                String onesignalId = transferSubscriptionOperation.getOnesignalId();
                c03492.label = 1;
                if (iSubscriptionBackendService.transferSubscription(appId, subscriptionId, IdentityConstants.ONESIGNAL_ID, onesignalId, c03492) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
        } catch (BackendException e) {
            if (WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()] == 1) {
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
            }
            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
        }
    }

    private final SubscriptionObjectType convert(SubscriptionType subscriptionType) {
        int i = WhenMappings.$EnumSwitchMapping$1[subscriptionType.ordinal()];
        if (i == 1) {
            return SubscriptionObjectType.SMS;
        }
        if (i == 2) {
            return SubscriptionObjectType.EMAIL;
        }
        return SubscriptionObjectType.INSTANCE.fromDeviceType(this._deviceService.getDeviceType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deleteSubscription(DeleteSubscriptionOperation deleteSubscriptionOperation, Continuation<? super ExecutionResponse> continuation) {
        C03481 c03481;
        if (continuation instanceof C03481) {
            c03481 = (C03481) continuation;
            if ((c03481.label & Integer.MIN_VALUE) != 0) {
                c03481.label -= Integer.MIN_VALUE;
            } else {
                c03481 = new C03481(continuation);
            }
        } else {
            c03481 = new C03481(continuation);
        }
        Object obj = c03481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03481.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ISubscriptionBackendService iSubscriptionBackendService = this._subscriptionBackend;
                String appId = deleteSubscriptionOperation.getAppId();
                String subscriptionId = deleteSubscriptionOperation.getSubscriptionId();
                c03481.L$0 = this;
                c03481.L$1 = deleteSubscriptionOperation;
                c03481.label = 1;
                if (iSubscriptionBackendService.deleteSubscription(appId, subscriptionId, c03481) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deleteSubscriptionOperation = (DeleteSubscriptionOperation) c03481.L$1;
                this = (SubscriptionOperationExecutor) c03481.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this._subscriptionModelStore.remove(deleteSubscriptionOperation.getSubscriptionId(), ModelChangeTags.HYDRATE);
            return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
        } catch (BackendException e) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
            if (i2 == 1) {
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
            }
            if (i2 == 5) {
                return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
            }
            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
        }
    }
}
