package com.onesignal.user.internal.operations.impl.executors;

import com.onesignal.common.NetworkUtils;
import com.onesignal.common.exceptions.BackendException;
import com.onesignal.common.modeling.MapModel;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.backend.CreateUserResponse;
import com.onesignal.user.internal.backend.IUserBackendService;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.backend.SubscriptionObject;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import com.onesignal.user.internal.builduser.IRebuildUserService;
import com.onesignal.user.internal.identity.IdentityModel;
import com.onesignal.user.internal.identity.IdentityModelStore;
import com.onesignal.user.internal.operations.RefreshUserOperation;
import com.onesignal.user.internal.properties.PropertiesModel;
import com.onesignal.user.internal.properties.PropertiesModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionModel;
import com.onesignal.user.internal.subscriptions.SubscriptionModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RefreshUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/onesignal/user/internal/operations/impl/executors/RefreshUserOperationExecutor;", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_userBackend", "Lcom/onesignal/user/internal/backend/IUserBackendService;", "_identityModelStore", "Lcom/onesignal/user/internal/identity/IdentityModelStore;", "_propertiesModelStore", "Lcom/onesignal/user/internal/properties/PropertiesModelStore;", "_subscriptionsModelStore", "Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_buildUserService", "Lcom/onesignal/user/internal/builduser/IRebuildUserService;", "(Lcom/onesignal/user/internal/backend/IUserBackendService;Lcom/onesignal/user/internal/identity/IdentityModelStore;Lcom/onesignal/user/internal/properties/PropertiesModelStore;Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/user/internal/builduser/IRebuildUserService;)V", "operations", "", "", "getOperations", "()Ljava/util/List;", "execute", "Lcom/onesignal/core/internal/operations/ExecutionResponse;", "Lcom/onesignal/core/internal/operations/Operation;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "op", "Lcom/onesignal/user/internal/operations/RefreshUserOperation;", "(Lcom/onesignal/user/internal/operations/RefreshUserOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RefreshUserOperationExecutor implements IOperationExecutor {
    public static final String REFRESH_USER = "refresh-user";
    private final IRebuildUserService _buildUserService;
    private final ConfigModelStore _configModelStore;
    private final IdentityModelStore _identityModelStore;
    private final PropertiesModelStore _propertiesModelStore;
    private final SubscriptionModelStore _subscriptionsModelStore;
    private final IUserBackendService _userBackend;

    /* JADX INFO: compiled from: RefreshUserOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SubscriptionObjectType.values().length];
            iArr[SubscriptionObjectType.EMAIL.ordinal()] = 1;
            iArr[SubscriptionObjectType.SMS.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NetworkUtils.ResponseStatusType.values().length];
            iArr2[NetworkUtils.ResponseStatusType.RETRYABLE.ordinal()] = 1;
            iArr2[NetworkUtils.ResponseStatusType.UNAUTHORIZED.ordinal()] = 2;
            iArr2[NetworkUtils.ResponseStatusType.MISSING.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.RefreshUserOperationExecutor$getUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: RefreshUserOperationExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.user.internal.operations.impl.executors.RefreshUserOperationExecutor", f = "RefreshUserOperationExecutor.kt", i = {0, 0}, l = {52}, m = "getUser", n = {"this", "op"}, s = {"L$0", "L$1"})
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
            return RefreshUserOperationExecutor.this.getUser(null, this);
        }
    }

    public RefreshUserOperationExecutor(IUserBackendService _userBackend, IdentityModelStore _identityModelStore, PropertiesModelStore _propertiesModelStore, SubscriptionModelStore _subscriptionsModelStore, ConfigModelStore _configModelStore, IRebuildUserService _buildUserService) {
        Intrinsics.checkNotNullParameter(_userBackend, "_userBackend");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionsModelStore, "_subscriptionsModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_buildUserService, "_buildUserService");
        this._userBackend = _userBackend;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._subscriptionsModelStore = _subscriptionsModelStore;
        this._configModelStore = _configModelStore;
        this._buildUserService = _buildUserService;
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public List<String> getOperations() {
        return CollectionsKt.listOf(REFRESH_USER);
    }

    @Override // com.onesignal.core.internal.operations.IOperationExecutor
    public Object execute(List<? extends Operation> list, Continuation<? super ExecutionResponse> continuation) throws Exception {
        Logging.log(LogLevel.DEBUG, "RefreshUserOperationExecutor(operation: " + list + ')');
        Operation operation = (Operation) CollectionsKt.first((List) list);
        if (operation instanceof RefreshUserOperation) {
            return getUser((RefreshUserOperation) operation, continuation);
        }
        throw new Exception("Unrecognized operation: " + operation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object getUser(RefreshUserOperation refreshUserOperation, Continuation<? super ExecutionResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        SubscriptionType subscriptionType;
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
        Object user = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(user);
                IUserBackendService iUserBackendService = this._userBackend;
                String appId = refreshUserOperation.getAppId();
                String onesignalId = refreshUserOperation.getOnesignalId();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = refreshUserOperation;
                anonymousClass1.label = 1;
                user = iUserBackendService.getUser(appId, IdentityConstants.ONESIGNAL_ID, onesignalId, anonymousClass1);
                if (user == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                refreshUserOperation = (RefreshUserOperation) anonymousClass1.L$1;
                this = (RefreshUserOperationExecutor) anonymousClass1.L$0;
                ResultKt.throwOnFailure(user);
            }
            CreateUserResponse createUserResponse = (CreateUserResponse) user;
            if (!Intrinsics.areEqual(refreshUserOperation.getOnesignalId(), this._identityModelStore.getModel().getOnesignalId())) {
                return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
            }
            IdentityModel identityModel = new IdentityModel();
            for (Map.Entry<String, String> entry : createUserResponse.getIdentities().entrySet()) {
                identityModel.put(entry.getKey(), entry.getValue());
            }
            PropertiesModel propertiesModel = new PropertiesModel();
            propertiesModel.setOnesignalId(refreshUserOperation.getOnesignalId());
            if (createUserResponse.getProperties().getCountry() != null) {
                propertiesModel.setCountry(createUserResponse.getProperties().getCountry());
            }
            if (createUserResponse.getProperties().getLanguage() != null) {
                propertiesModel.setLanguage(createUserResponse.getProperties().getLanguage());
            }
            if (createUserResponse.getProperties().getTags() != null) {
                for (Map.Entry<String, String> entry2 : createUserResponse.getProperties().getTags().entrySet()) {
                    if (entry2.getValue() != null) {
                        MapModel<String> tags = propertiesModel.getTags();
                        String key = entry2.getKey();
                        String value = entry2.getValue();
                        Intrinsics.checkNotNull(value);
                        tags.put(key, value);
                    }
                }
            }
            if (createUserResponse.getProperties().getTimezoneId() != null) {
                propertiesModel.setTimezone(createUserResponse.getProperties().getTimezoneId());
            }
            ArrayList arrayList = new ArrayList();
            for (SubscriptionObject subscriptionObject : createUserResponse.getSubscriptions()) {
                SubscriptionModel subscriptionModel = new SubscriptionModel();
                String id = subscriptionObject.getId();
                Intrinsics.checkNotNull(id);
                subscriptionModel.setId(id);
                String token = subscriptionObject.getToken();
                String str = "";
                if (token == null) {
                    token = "";
                }
                subscriptionModel.setAddress(token);
                SubscriptionStatus.Companion companion = SubscriptionStatus.INSTANCE;
                Integer notificationTypes = subscriptionObject.getNotificationTypes();
                SubscriptionStatus subscriptionStatusFromInt = companion.fromInt(notificationTypes != null ? notificationTypes.intValue() : SubscriptionStatus.SUBSCRIBED.getValue());
                if (subscriptionStatusFromInt == null) {
                    subscriptionStatusFromInt = SubscriptionStatus.SUBSCRIBED;
                }
                subscriptionModel.setStatus(subscriptionStatusFromInt);
                SubscriptionObjectType type = subscriptionObject.getType();
                Intrinsics.checkNotNull(type);
                int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i2 == 1) {
                    subscriptionType = SubscriptionType.EMAIL;
                } else if (i2 == 2) {
                    subscriptionType = SubscriptionType.SMS;
                } else {
                    subscriptionType = SubscriptionType.PUSH;
                }
                subscriptionModel.setType(subscriptionType);
                subscriptionModel.setOptedIn((subscriptionModel.getStatus() == SubscriptionStatus.UNSUBSCRIBE || subscriptionModel.getStatus() == SubscriptionStatus.DISABLED_FROM_REST_API_DEFAULT_REASON) ? false : true);
                String sdk = subscriptionObject.getSdk();
                if (sdk == null) {
                    sdk = "";
                }
                subscriptionModel.setSdk(sdk);
                String deviceOS = subscriptionObject.getDeviceOS();
                if (deviceOS == null) {
                    deviceOS = "";
                }
                subscriptionModel.setDeviceOS(deviceOS);
                String carrier = subscriptionObject.getCarrier();
                if (carrier == null) {
                    carrier = "";
                }
                subscriptionModel.setCarrier(carrier);
                String appVersion = subscriptionObject.getAppVersion();
                if (appVersion != null) {
                    str = appVersion;
                }
                subscriptionModel.setAppVersion(str);
                if (subscriptionModel.getType() != SubscriptionType.PUSH || Intrinsics.areEqual(subscriptionModel.getId(), this._configModelStore.getModel().getPushSubscriptionId())) {
                    arrayList.add(subscriptionModel);
                }
            }
            this._identityModelStore.replace(identityModel, ModelChangeTags.HYDRATE);
            this._propertiesModelStore.replace(propertiesModel, ModelChangeTags.HYDRATE);
            this._subscriptionsModelStore.replaceAll(arrayList, ModelChangeTags.HYDRATE);
            return new ExecutionResponse(ExecutionResult.SUCCESS, null, null, 6, null);
        } catch (BackendException e) {
            int i3 = WhenMappings.$EnumSwitchMapping$1[NetworkUtils.INSTANCE.getResponseStatusType(e.getStatusCode()).ordinal()];
            if (i3 == 1) {
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, null, 6, null);
            }
            if (i3 == 2) {
                return new ExecutionResponse(ExecutionResult.FAIL_UNAUTHORIZED, null, null, 6, null);
            }
            if (i3 == 3) {
                List<Operation> rebuildOperationsIfCurrentUser = this._buildUserService.getRebuildOperationsIfCurrentUser(refreshUserOperation.getAppId(), refreshUserOperation.getOnesignalId());
                if (rebuildOperationsIfCurrentUser == null) {
                    return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
                }
                return new ExecutionResponse(ExecutionResult.FAIL_RETRY, null, rebuildOperationsIfCurrentUser, 2, null);
            }
            return new ExecutionResponse(ExecutionResult.FAIL_NORETRY, null, null, 6, null);
        }
    }
}
