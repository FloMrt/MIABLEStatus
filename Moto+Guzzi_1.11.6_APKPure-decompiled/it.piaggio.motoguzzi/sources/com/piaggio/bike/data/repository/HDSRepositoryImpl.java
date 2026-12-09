package com.piaggio.bike.data.repository;

import android.content.Context;
import com.appdoit.utils.UtilsKt;
import com.facebook.appevents.UserDataStore;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.remote.api.HDSApi;
import com.piaggio.bike.data.remote.entity.request.CreateContactRequest;
import com.piaggio.bike.data.remote.entity.request.CreateInteractionRequest;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: HDSRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007Jb\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0016JH\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0016JH\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0016J\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 *\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/piaggio/bike/data/repository/HDSRepositoryImpl;", "Lcom/piaggio/bike/data/repository/HDSRepository;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "hdsApi", "Lcom/piaggio/bike/data/remote/api/HDSApi;", "<init>", "(Landroid/content/Context;Lcom/piaggio/bike/data/remote/api/HDSApi;)V", "createContact", "Lkotlinx/coroutines/flow/Flow;", "", "contactID", "", "contactOrigin", "originDataLastChgUTCDateTime", "", "language", "firstName", UserDataStore.COUNTRY, "lastName", "emailAddress", "mobileNumber", "createAppInstalledInteraction", "communicationMedium", "deviceType", "interactionContactOrigin", "interactionTimeStampUTC", "interactionContactId", "interactionType", "itemOfInterest", "createNotificationViewedInteraction", "toInteractionInterests", "", "Lcom/piaggio/bike/data/remote/entity/request/CreateInteractionRequest$InteractionInterest;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HDSRepositoryImpl implements HDSRepository {
    private final Context context;
    private final HDSApi hdsApi;

    @Inject
    public HDSRepositoryImpl(@ApplicationContext Context context, HDSApi hdsApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hdsApi, "hdsApi");
        this.context = context;
        this.hdsApi = hdsApi;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.HDSRepositoryImpl$createContact$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HDSRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.HDSRepositoryImpl$createContact$1", f = "HDSRepository.kt", i = {0, 0, 1, 1}, l = {48, 52}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow", "request"}, nl = {49, 53}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C04211 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $contactID;
        final /* synthetic */ String $contactOrigin;
        final /* synthetic */ String $country;
        final /* synthetic */ String $emailAddress;
        final /* synthetic */ String $firstName;
        final /* synthetic */ String $language;
        final /* synthetic */ String $lastName;
        final /* synthetic */ String $mobileNumber;
        final /* synthetic */ long $originDataLastChgUTCDateTime;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ HDSRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04211(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, HDSRepositoryImpl hDSRepositoryImpl, Continuation<? super C04211> continuation) {
            super(2, continuation);
            this.$contactID = str;
            this.$contactOrigin = str2;
            this.$originDataLastChgUTCDateTime = j;
            this.$language = str3;
            this.$firstName = str4;
            this.$lastName = str5;
            this.$country = str6;
            this.$emailAddress = str7;
            this.$mobileNumber = str8;
            this.this$0 = hDSRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04211 c04211 = new C04211(this.$contactID, this.$contactOrigin, this.$originDataLastChgUTCDateTime, this.$language, this.$firstName, this.$lastName, this.$country, this.$emailAddress, this.$mobileNumber, this.this$0, continuation);
            c04211.L$0 = obj;
            return c04211;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04211) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0092, code lost:
        
            if (r1.emit(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true), r20) == r2) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            CreateContactRequest createContactRequest;
            Object objCreateContact;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$contactID.length() == 0) {
                    Timber.INSTANCE.e("API40 create contact failed: Empty token", new Object[0]);
                    throw new Exception("Empty token");
                }
                createContactRequest = new CreateContactRequest(this.$contactID, this.$contactOrigin, this.$originDataLastChgUTCDateTime, false, this.$language, this.$firstName, this.$lastName, this.$country, this.$emailAddress, this.$mobileNumber, 8, null);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(createContactRequest);
                this.label = 1;
                objCreateContact = this.this$0.hdsApi.createContact(createContactRequest, this);
                if (objCreateContact != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                CreateContactRequest createContactRequest2 = (CreateContactRequest) this.L$1;
                ResultKt.throwOnFailure(obj);
                createContactRequest = createContactRequest2;
                objCreateContact = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(createContactRequest);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.HDSRepository
    public Flow<Boolean> createContact(String contactID, String contactOrigin, long originDataLastChgUTCDateTime, String language, String firstName, String country, String lastName, String emailAddress, String mobileNumber) {
        Intrinsics.checkNotNullParameter(contactID, "contactID");
        Intrinsics.checkNotNullParameter(contactOrigin, "contactOrigin");
        return FlowKt.flow(new C04211(contactID, contactOrigin, originDataLastChgUTCDateTime, language, firstName, lastName, country, emailAddress, mobileNumber, this, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.HDSRepositoryImpl$createAppInstalledInteraction$1, reason: invalid class name */
    /* JADX INFO: compiled from: HDSRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.HDSRepositoryImpl$createAppInstalledInteraction$1", f = "HDSRepository.kt", i = {0, 0, 1}, l = {81, 86}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow"}, nl = {82, 87}, s = {"L$0", "L$1", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $communicationMedium;
        final /* synthetic */ String $deviceType;
        final /* synthetic */ String $interactionContactId;
        final /* synthetic */ String $interactionContactOrigin;
        final /* synthetic */ long $interactionTimeStampUTC;
        final /* synthetic */ String $interactionType;
        final /* synthetic */ String $itemOfInterest;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, String str3, String str4, long j, String str5, String str6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$interactionContactId = str;
            this.$itemOfInterest = str2;
            this.$interactionContactOrigin = str3;
            this.$interactionType = str4;
            this.$interactionTimeStampUTC = j;
            this.$communicationMedium = str5;
            this.$deviceType = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HDSRepositoryImpl.this.new AnonymousClass1(this.$interactionContactId, this.$itemOfInterest, this.$interactionContactOrigin, this.$interactionType, this.$interactionTimeStampUTC, this.$communicationMedium, this.$deviceType, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0095, code lost:
        
            if (r3 == r2) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x00b0, code lost:
        
            if (r1.emit(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true), r19) == r2) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objCreateInteraction;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (UtilsKt.isFreshInstall(HDSRepositoryImpl.this.context) && PersistentPreferences.INSTANCE.isHanaOnDemandFirstInstallation()) {
                    Timber.INSTANCE.d("API40 create AppInstalledInteraction with token: " + this.$interactionContactId, new Object[0]);
                    PersistentPreferences.INSTANCE.setHanaOnDemandFirstInstallation(false);
                    CreateInteractionRequest createInteractionRequest = new CreateInteractionRequest(this.$interactionContactId, this.$interactionContactOrigin, this.$interactionType, this.$interactionTimeStampUTC, this.$communicationMedium, this.$deviceType, HDSRepositoryImpl.this.toInteractionInterests(this.$itemOfInterest), null, 128, null);
                    this.L$0 = flowCollector;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(createInteractionRequest);
                    this.label = 1;
                    objCreateInteraction = HDSRepositoryImpl.this.hdsApi.createInteraction(createInteractionRequest, this);
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = null;
                    this.label = 2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objCreateInteraction = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = null;
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.HDSRepository
    public Flow<Boolean> createAppInstalledInteraction(String communicationMedium, String deviceType, String interactionContactOrigin, long interactionTimeStampUTC, String interactionContactId, String interactionType, String itemOfInterest) {
        Intrinsics.checkNotNullParameter(communicationMedium, "communicationMedium");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(interactionContactOrigin, "interactionContactOrigin");
        Intrinsics.checkNotNullParameter(interactionContactId, "interactionContactId");
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        return FlowKt.flow(new AnonymousClass1(interactionContactId, itemOfInterest, interactionContactOrigin, interactionType, interactionTimeStampUTC, communicationMedium, deviceType, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.HDSRepositoryImpl$createNotificationViewedInteraction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HDSRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.HDSRepositoryImpl$createNotificationViewedInteraction$1", f = "HDSRepository.kt", i = {0, 0, 1, 1}, l = {118, 122}, m = "invokeSuspend", n = {"$this$flow", "request", "$this$flow", "request"}, nl = {119, 123}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C04221 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $communicationMedium;
        final /* synthetic */ String $deviceType;
        final /* synthetic */ String $interactionContactId;
        final /* synthetic */ String $interactionContactOrigin;
        final /* synthetic */ long $interactionTimeStampUTC;
        final /* synthetic */ String $interactionType;
        final /* synthetic */ String $itemOfInterest;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ HDSRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04221(String str, HDSRepositoryImpl hDSRepositoryImpl, String str2, String str3, String str4, long j, String str5, String str6, Continuation<? super C04221> continuation) {
            super(2, continuation);
            this.$interactionContactId = str;
            this.this$0 = hDSRepositoryImpl;
            this.$itemOfInterest = str2;
            this.$interactionContactOrigin = str3;
            this.$interactionType = str4;
            this.$interactionTimeStampUTC = j;
            this.$communicationMedium = str5;
            this.$deviceType = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04221 c04221 = new C04221(this.$interactionContactId, this.this$0, this.$itemOfInterest, this.$interactionContactOrigin, this.$interactionType, this.$interactionTimeStampUTC, this.$communicationMedium, this.$deviceType, continuation);
            c04221.L$0 = obj;
            return c04221;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04221) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00a9, code lost:
        
            if (r1.emit(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true), r19) == r2) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            CreateInteractionRequest createInteractionRequest;
            Object objCreateInteraction;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$interactionContactId.length() == 0) {
                    Timber.INSTANCE.e("API40 create NotificationViewedInteraction failed: Empty token", new Object[0]);
                    throw new Exception("Empty token");
                }
                Timber.INSTANCE.d("API40 create NotificationViewedInteraction with token: " + this.$interactionContactId, new Object[0]);
                createInteractionRequest = new CreateInteractionRequest(this.$interactionContactId, this.$interactionContactOrigin, this.$interactionType, this.$interactionTimeStampUTC, this.$communicationMedium, this.$deviceType, this.this$0.toInteractionInterests(this.$itemOfInterest), null, 128, null);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(createInteractionRequest);
                this.label = 1;
                objCreateInteraction = this.this$0.hdsApi.createInteraction(createInteractionRequest, this);
                if (objCreateInteraction != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                CreateInteractionRequest createInteractionRequest2 = (CreateInteractionRequest) this.L$1;
                ResultKt.throwOnFailure(obj);
                createInteractionRequest = createInteractionRequest2;
                objCreateInteraction = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(createInteractionRequest);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.repository.HDSRepository
    public Flow<Boolean> createNotificationViewedInteraction(String communicationMedium, String deviceType, String interactionContactOrigin, long interactionTimeStampUTC, String interactionContactId, String interactionType, String itemOfInterest) {
        Intrinsics.checkNotNullParameter(communicationMedium, "communicationMedium");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(interactionContactOrigin, "interactionContactOrigin");
        Intrinsics.checkNotNullParameter(interactionContactId, "interactionContactId");
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        return FlowKt.flow(new C04221(interactionContactId, this, itemOfInterest, interactionContactOrigin, interactionType, interactionTimeStampUTC, communicationMedium, deviceType, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CreateInteractionRequest.InteractionInterest> toInteractionInterests(String str) {
        if (str == null) {
            return null;
        }
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return CollectionsKt.listOf(new CreateInteractionRequest.InteractionInterest(str));
        }
        return null;
    }
}
