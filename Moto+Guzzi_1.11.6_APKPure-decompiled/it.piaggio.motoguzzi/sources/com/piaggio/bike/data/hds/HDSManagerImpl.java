package com.piaggio.bike.data.hds;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.repository.HDSRepository;
import com.piaggio.bike.database.entities.User;
import com.yalantis.ucrop.UCrop;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: HDSManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u000e\u0010\r\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/data/hds/HDSManagerImpl;", "Lcom/piaggio/bike/data/hds/HDSManager;", "hdsRepository", "Lcom/piaggio/bike/data/repository/HDSRepository;", "brand", "", "<init>", "(Lcom/piaggio/bike/data/repository/HDSRepository;Ljava/lang/String;)V", "createContact", "Lkotlinx/coroutines/flow/Flow;", "", "createAppInstalledInteraction", "createNotificationViewedInteraction", "deviceToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestDeviceToken", "orNullIfBlank", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HDSManagerImpl implements HDSManager {
    private static final String COMMUNICATION_MEDIUM = "MOBILE_APP";
    private static final String DEVICE_TYPE = "Android";
    private final String brand;
    private final HDSRepository hdsRepository;

    /* JADX INFO: renamed from: com.piaggio.bike.data.hds.HDSManagerImpl$deviceToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HDSManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.hds.HDSManagerImpl", f = "HDSManager.kt", i = {}, l = {117}, m = "deviceToken", n = {}, nl = {118}, s = {}, v = 2)
    static final class C04001 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04001(Continuation<? super C04001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HDSManagerImpl.this.deviceToken(this);
        }
    }

    @Inject
    public HDSManagerImpl(HDSRepository hdsRepository, @Brand String brand) {
        Intrinsics.checkNotNullParameter(hdsRepository, "hdsRepository");
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.hdsRepository = hdsRepository;
        this.brand = brand;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.hds.HDSManagerImpl$createContact$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HDSManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.hds.HDSManagerImpl$createContact$1", f = "HDSManager.kt", i = {0, 1, 1, 1}, l = {27, 64}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "deviceToken", "contact"}, nl = {29, 70}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 2)
    static final class C03981 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.piaggio.bike.data.hds.HDSManagerImpl$createContact$1$WhenMappings */
        /* JADX INFO: compiled from: HDSManager.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DataManager.AppStatus.values().length];
                try {
                    iArr[DataManager.AppStatus.GUEST.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C03981(Continuation<? super C03981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03981 c03981 = HDSManagerImpl.this.new C03981(continuation);
            c03981.L$0 = obj;
            return c03981;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((C03981) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0174, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, kotlinx.coroutines.flow.FlowKt.transformLatest(r3, new com.piaggio.bike.data.hds.HDSManagerImpl$createContact$1$invokeSuspend$$inlined$flatMapLatest$1(null, r19.this$0)), r19) == r2) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objDeviceToken;
            Flow<Boolean> flowCreateContact;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                objDeviceToken = HDSManagerImpl.this.deviceToken(this);
                if (objDeviceToken != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objDeviceToken = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str = (String) objDeviceToken;
            if (WhenMappings.$EnumSwitchMapping$0[DataManager.INSTANCE.getAppStatus().ordinal()] == 1) {
                Timber.INSTANCE.d("API40 create empty contact: firebaseToken " + str, new Object[0]);
                flowCreateContact = HDSRepository.createContact$default(HDSManagerImpl.this.hdsRepository, str, BuildConfig.HANA_ONDEMAND_APP_TOKEN, System.currentTimeMillis(), null, null, null, null, null, null, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
            } else {
                User currentUser = DataManager.INSTANCE.getCurrentUser();
                if (currentUser == null) {
                    Timber.INSTANCE.e("API40 create contact with personal data failed: Current user is null", new Object[0]);
                    flowCreateContact = FlowKt.flowOf(Boxing.boxBoolean(false));
                } else {
                    Timber.INSTANCE.d("API40 create contact with personal data: " + currentUser.getName() + " - " + currentUser.getLastName() + " - " + currentUser.getEmail() + " - " + currentUser.getPhoneNumber() + " - " + currentUser.getCountryCode(), new Object[0]);
                    HDSRepository hDSRepository = HDSManagerImpl.this.hdsRepository;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String language = DataManager.INSTANCE.getCurrentLocale().getLanguage();
                    Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String upperCase = language.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    flowCreateContact = hDSRepository.createContact(str, BuildConfig.HANA_ONDEMAND_APP_TOKEN, jCurrentTimeMillis, upperCase, HDSManagerImpl.this.orNullIfBlank(currentUser.getName()), HDSManagerImpl.this.orNullIfBlank(currentUser.getCountryCode()), HDSManagerImpl.this.orNullIfBlank(currentUser.getLastName()), HDSManagerImpl.this.orNullIfBlank(currentUser.getEmail()), HDSManagerImpl.this.orNullIfBlank(currentUser.getPhoneNumber()));
                }
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.L$2 = SpillingKt.nullOutSpilledVariable(flowCreateContact);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.hds.HDSManager
    public Flow<Boolean> createContact() {
        return FlowKt.flow(new C03981(null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.hds.HDSManagerImpl$createAppInstalledInteraction$1, reason: invalid class name */
    /* JADX INFO: compiled from: HDSManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.hds.HDSManagerImpl$createAppInstalledInteraction$1", f = "HDSManager.kt", i = {0, 1}, l = {80, 73}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, nl = {81, 85}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HDSManagerImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x00bf, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r14, r5.createAppInstalledInteraction(r6, r7, r8, r9, r11, "MOB_APP_INSTALLED", r13), r19) == r2) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objDeviceToken;
            FlowCollector flowCollector;
            HDSRepository hDSRepository;
            String str;
            String str2;
            long j;
            String str3;
            FlowCollector flowCollector2 = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HDSRepository hDSRepository2 = HDSManagerImpl.this.hdsRepository;
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                this.L$1 = flowCollector2;
                this.L$2 = hDSRepository2;
                this.L$3 = "MOBILE_APP";
                this.L$4 = HDSManagerImpl.DEVICE_TYPE;
                this.L$5 = BuildConfig.HANA_ONDEMAND_APP_TOKEN;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                objDeviceToken = HDSManagerImpl.this.deviceToken(this);
                if (objDeviceToken != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    hDSRepository = hDSRepository2;
                    str = BuildConfig.HANA_ONDEMAND_APP_TOKEN;
                    str2 = "MOBILE_APP";
                    j = jCurrentTimeMillis;
                    str3 = HDSManagerImpl.DEVICE_TYPE;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                long j2 = this.J$0;
                String str4 = (String) this.L$5;
                str3 = (String) this.L$4;
                String str5 = (String) this.L$3;
                HDSRepository hDSRepository3 = (HDSRepository) this.L$2;
                FlowCollector flowCollector3 = (FlowCollector) this.L$1;
                ResultKt.throwOnFailure(obj);
                flowCollector = flowCollector3;
                objDeviceToken = obj;
                str = str4;
                str2 = str5;
                hDSRepository = hDSRepository3;
                j = j2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str6 = (String) objDeviceToken;
            String str7 = HDSManagerImpl.this.brand;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = str7.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.hds.HDSManager
    public Flow<Boolean> createAppInstalledInteraction() {
        return FlowKt.flow(new AnonymousClass1(null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.hds.HDSManagerImpl$createNotificationViewedInteraction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HDSManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.hds.HDSManagerImpl$createNotificationViewedInteraction$1", f = "HDSManager.kt", i = {0, 1}, l = {95, 88}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, nl = {UCrop.RESULT_ERROR, 100}, s = {"L$0", "L$0"}, v = 2)
    static final class C03991 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        C03991(Continuation<? super C03991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03991 c03991 = HDSManagerImpl.this.new C03991(continuation);
            c03991.L$0 = obj;
            return c03991;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((C03991) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x00bf, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r14, r5.createNotificationViewedInteraction(r6, r7, r8, r9, r11, "MOB_APP_NOTIF_VIEWED", r13), r19) == r2) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objDeviceToken;
            FlowCollector flowCollector;
            HDSRepository hDSRepository;
            String str;
            String str2;
            long j;
            String str3;
            FlowCollector flowCollector2 = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HDSRepository hDSRepository2 = HDSManagerImpl.this.hdsRepository;
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                this.L$1 = flowCollector2;
                this.L$2 = hDSRepository2;
                this.L$3 = "MOBILE_APP";
                this.L$4 = HDSManagerImpl.DEVICE_TYPE;
                this.L$5 = BuildConfig.HANA_ONDEMAND_APP_TOKEN;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                objDeviceToken = HDSManagerImpl.this.deviceToken(this);
                if (objDeviceToken != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    hDSRepository = hDSRepository2;
                    str = BuildConfig.HANA_ONDEMAND_APP_TOKEN;
                    str2 = "MOBILE_APP";
                    j = jCurrentTimeMillis;
                    str3 = HDSManagerImpl.DEVICE_TYPE;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                long j2 = this.J$0;
                String str4 = (String) this.L$5;
                str3 = (String) this.L$4;
                String str5 = (String) this.L$3;
                HDSRepository hDSRepository3 = (HDSRepository) this.L$2;
                FlowCollector flowCollector3 = (FlowCollector) this.L$1;
                ResultKt.throwOnFailure(obj);
                flowCollector = flowCollector3;
                objDeviceToken = obj;
                str = str4;
                str2 = str5;
                hDSRepository = hDSRepository3;
                j = j2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str6 = (String) objDeviceToken;
            String str7 = HDSManagerImpl.this.brand;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = str7.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.hds.HDSManager
    public Flow<Boolean> createNotificationViewedInteraction() {
        return FlowKt.flow(new C03991(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deviceToken(Continuation<? super String> continuation) {
        C04001 c04001;
        if (continuation instanceof C04001) {
            c04001 = (C04001) continuation;
            if ((c04001.label & Integer.MIN_VALUE) != 0) {
                c04001.label -= Integer.MIN_VALUE;
            } else {
                c04001 = new C04001(continuation);
            }
        } else {
            c04001 = new C04001(continuation);
        }
        Object objRequestDeviceToken = c04001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04001.label;
        String str = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objRequestDeviceToken);
            String firebaseDeviceToken = PersistentPreferences.INSTANCE.getFirebaseDeviceToken();
            if (firebaseDeviceToken != null) {
                if (StringsKt.isBlank(firebaseDeviceToken)) {
                    firebaseDeviceToken = null;
                }
                if (firebaseDeviceToken != null) {
                    return firebaseDeviceToken;
                }
            }
            Timber.INSTANCE.d("API40 no device token cached, requesting a new one", new Object[0]);
            c04001.label = 1;
            objRequestDeviceToken = requestDeviceToken(c04001);
            if (objRequestDeviceToken == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequestDeviceToken);
        }
        String str2 = (String) objRequestDeviceToken;
        if (str2 != null) {
            PersistentPreferences.INSTANCE.setFirebaseDeviceToken(str2);
            str = str2;
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String orNullIfBlank(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object requestDeviceToken(Continuation<? super String> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.data.hds.HDSManagerImpl$requestDeviceToken$2$1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task<String> task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (task.isSuccessful()) {
                    CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(task.getResult()));
                } else {
                    Timber.INSTANCE.e(task.getException(), "API40 device token request failed", new Object[0]);
                    CancellableContinuation<String> cancellableContinuation2 = cancellableContinuationImpl2;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m1373constructorimpl(null));
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
