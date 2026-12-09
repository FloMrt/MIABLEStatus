package com.onesignal.internal;

import android.content.Context;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.hella.pmp3lib.BuildConfig;
import com.onesignal.IOneSignal;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.DeviceUtils;
import com.onesignal.common.IDManager;
import com.onesignal.common.JSONObjectExtensionsKt;
import com.onesignal.common.OneSignalUtils;
import com.onesignal.common.modeling.IModelStore;
import com.onesignal.common.modeling.ISingletonModelStore;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.common.modules.IModule;
import com.onesignal.common.services.IServiceProvider;
import com.onesignal.common.services.ServiceBuilder;
import com.onesignal.common.services.ServiceProvider;
import com.onesignal.common.threading.ThreadUtilsKt;
import com.onesignal.core.CoreModule;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.application.impl.ApplicationService;
import com.onesignal.core.internal.config.ConfigModel;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.operations.IOperationRepo;
import com.onesignal.core.internal.preferences.IPreferencesService;
import com.onesignal.core.internal.preferences.PreferenceOneSignalKeys;
import com.onesignal.core.internal.preferences.PreferenceStoreFix;
import com.onesignal.core.internal.preferences.PreferenceStores;
import com.onesignal.core.internal.startup.StartupService;
import com.onesignal.debug.IDebugManager;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.DebugManager;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.inAppMessages.IInAppMessagesManager;
import com.onesignal.location.ILocationManager;
import com.onesignal.notifications.INotificationsManager;
import com.onesignal.session.ISessionManager;
import com.onesignal.session.SessionModule;
import com.onesignal.session.internal.outcomes.impl.OutcomeEventsTable;
import com.onesignal.session.internal.session.SessionModel;
import com.onesignal.session.internal.session.SessionModelStore;
import com.onesignal.user.IUserManager;
import com.onesignal.user.UserModule;
import com.onesignal.user.internal.backend.IdentityConstants;
import com.onesignal.user.internal.identity.IdentityModel;
import com.onesignal.user.internal.identity.IdentityModelStore;
import com.onesignal.user.internal.operations.LoginUserFromSubscriptionOperation;
import com.onesignal.user.internal.operations.LoginUserOperation;
import com.onesignal.user.internal.operations.TransferSubscriptionOperation;
import com.onesignal.user.internal.properties.PropertiesModel;
import com.onesignal.user.internal.properties.PropertiesModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionModel;
import com.onesignal.user.internal.subscriptions.SubscriptionModelStore;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneSignalImp.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003JN\u0010O\u001a\u00020P2\b\b\u0002\u0010Q\u001a\u00020\u00052:\b\u0002\u0010R\u001a4\u0012\u0013\u0012\u00110T¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(W\u0012\u0013\u0012\u00110X¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(Y\u0012\u0004\u0012\u00020P\u0018\u00010SH\u0002J\"\u0010Z\u001a\b\u0012\u0004\u0012\u0002H[0/\"\u0004\b\u0000\u0010[2\f\u0010\\\u001a\b\u0012\u0004\u0012\u0002H[0]H\u0016J!\u0010^\u001a\u0002H[\"\u0004\b\u0000\u0010[2\f\u0010\\\u001a\b\u0012\u0004\u0012\u0002H[0]H\u0016¢\u0006\u0002\u0010_J#\u0010`\u001a\u0004\u0018\u0001H[\"\u0004\b\u0000\u0010[2\f\u0010\\\u001a\b\u0012\u0004\u0012\u0002H[0]H\u0016¢\u0006\u0002\u0010_J\u001c\u0010a\u001a\u00020\u0005\"\u0004\b\u0000\u0010[2\f\u0010\\\u001a\b\u0012\u0004\u0012\u0002H[0]H\u0016J\u001a\u0010b\u001a\u00020\u00052\u0006\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u000100H\u0016J\u001a\u0010f\u001a\u00020P2\u0006\u0010g\u001a\u0002002\b\u0010h\u001a\u0004\u0018\u000100H\u0016J\b\u0010i\u001a\u00020PH\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u000e\u00104\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\u000200X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010C\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006j"}, d2 = {"Lcom/onesignal/internal/OneSignalImp;", "Lcom/onesignal/IOneSignal;", "Lcom/onesignal/common/services/IServiceProvider;", "()V", "_consentGiven", "", "Ljava/lang/Boolean;", "_consentRequired", "_disableGMSMissingPrompt", "_location", "Lcom/onesignal/location/ILocationManager;", "_notifications", "Lcom/onesignal/notifications/INotificationsManager;", "_session", "Lcom/onesignal/session/ISessionManager;", "_user", "Lcom/onesignal/user/IUserManager;", "configModel", "Lcom/onesignal/core/internal/config/ConfigModel;", "value", "consentGiven", "getConsentGiven", "()Z", "setConsentGiven", "(Z)V", "consentRequired", "getConsentRequired", "setConsentRequired", BuildConfig.BUILD_TYPE, "Lcom/onesignal/debug/IDebugManager;", "getDebug", "()Lcom/onesignal/debug/IDebugManager;", "disableGMSMissingPrompt", "getDisableGMSMissingPrompt", "setDisableGMSMissingPrompt", "iam", "Lcom/onesignal/inAppMessages/IInAppMessagesManager;", "identityModelStore", "Lcom/onesignal/user/internal/identity/IdentityModelStore;", "inAppMessages", "getInAppMessages", "()Lcom/onesignal/inAppMessages/IInAppMessagesManager;", "initLock", "", "isInitialized", "setInitialized", "listOfModules", "", "", "location", "getLocation", "()Lcom/onesignal/location/ILocationManager;", "loginLock", "notifications", "getNotifications", "()Lcom/onesignal/notifications/INotificationsManager;", "operationRepo", "Lcom/onesignal/core/internal/operations/IOperationRepo;", "preferencesService", "Lcom/onesignal/core/internal/preferences/IPreferencesService;", "propertiesModelStore", "Lcom/onesignal/user/internal/properties/PropertiesModelStore;", "sdkVersion", "getSdkVersion", "()Ljava/lang/String;", "services", "Lcom/onesignal/common/services/ServiceProvider;", OutcomeEventsTable.COLUMN_NAME_SESSION, "getSession", "()Lcom/onesignal/session/ISessionManager;", "sessionModel", "Lcom/onesignal/session/internal/session/SessionModel;", "startupService", "Lcom/onesignal/core/internal/startup/StartupService;", "subscriptionModelStore", "Lcom/onesignal/user/internal/subscriptions/SubscriptionModelStore;", "user", "getUser", "()Lcom/onesignal/user/IUserManager;", "createAndSwitchToNewUser", "", "suppressBackendOperation", "modify", "Lkotlin/Function2;", "Lcom/onesignal/user/internal/identity/IdentityModel;", "Lkotlin/ParameterName;", "name", "identityModel", "Lcom/onesignal/user/internal/properties/PropertiesModel;", "propertiesModel", "getAllServices", ExifInterface.GPS_DIRECTION_TRUE, "c", "Ljava/lang/Class;", "getService", "(Ljava/lang/Class;)Ljava/lang/Object;", "getServiceOrNull", "hasService", "initWithContext", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "appId", "login", "externalId", "jwtBearerToken", PluginAuthEventDef.LOGOUT, com.onesignal.core.BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OneSignalImp implements IOneSignal, IServiceProvider {
    private Boolean _consentGiven;
    private Boolean _consentRequired;
    private Boolean _disableGMSMissingPrompt;
    private ILocationManager _location;
    private INotificationsManager _notifications;
    private ISessionManager _session;
    private IUserManager _user;
    private ConfigModel configModel;
    private IInAppMessagesManager iam;
    private IdentityModelStore identityModelStore;
    private boolean isInitialized;
    private final List<String> listOfModules;
    private IOperationRepo operationRepo;
    private IPreferencesService preferencesService;
    private PropertiesModelStore propertiesModelStore;
    private final ServiceProvider services;
    private SessionModel sessionModel;
    private StartupService startupService;
    private SubscriptionModelStore subscriptionModelStore;
    private final String sdkVersion = OneSignalUtils.SDK_VERSION;
    private final IDebugManager debug = new DebugManager();
    private final Object initLock = new Object();
    private final Object loginLock = new Object();

    public OneSignalImp() throws IllegalAccessException, InstantiationException {
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"com.onesignal.notifications.NotificationsModule", "com.onesignal.inAppMessages.InAppMessagesModule", "com.onesignal.location.LocationModule"});
        this.listOfModules = listListOf;
        ServiceBuilder serviceBuilder = new ServiceBuilder();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoreModule());
        arrayList.add(new SessionModule());
        arrayList.add(new UserModule());
        Iterator<String> it2 = listListOf.iterator();
        while (it2.hasNext()) {
            try {
                Object objNewInstance = Class.forName(it2.next()).newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.onesignal.common.modules.IModule");
                arrayList.add((IModule) objNewInstance);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((IModule) it3.next()).register(serviceBuilder);
        }
        this.services = serviceBuilder.build();
    }

    @Override // com.onesignal.IOneSignal
    public void login(String str) {
        IOneSignal.DefaultImpls.login(this, str);
    }

    @Override // com.onesignal.IOneSignal
    public String getSdkVersion() {
        return this.sdkVersion;
    }

    @Override // com.onesignal.IOneSignal
    /* JADX INFO: renamed from: isInitialized, reason: from getter */
    public boolean getIsInitialized() {
        return this.isInitialized;
    }

    public void setInitialized(boolean z) {
        this.isInitialized = z;
    }

    @Override // com.onesignal.IOneSignal
    public boolean getConsentRequired() {
        Boolean consentRequired;
        ConfigModel configModel = this.configModel;
        return (configModel == null || (consentRequired = configModel.getConsentRequired()) == null) ? Intrinsics.areEqual((Object) this._consentRequired, (Object) true) : consentRequired.booleanValue();
    }

    @Override // com.onesignal.IOneSignal
    public void setConsentRequired(boolean z) {
        this._consentRequired = Boolean.valueOf(z);
        ConfigModel configModel = this.configModel;
        if (configModel == null) {
            return;
        }
        configModel.setConsentRequired(Boolean.valueOf(z));
    }

    @Override // com.onesignal.IOneSignal
    public boolean getConsentGiven() {
        Boolean consentGiven;
        ConfigModel configModel = this.configModel;
        return (configModel == null || (consentGiven = configModel.getConsentGiven()) == null) ? Intrinsics.areEqual((Object) this._consentGiven, (Object) true) : consentGiven.booleanValue();
    }

    @Override // com.onesignal.IOneSignal
    public void setConsentGiven(boolean z) {
        this._consentGiven = Boolean.valueOf(z);
        ConfigModel configModel = this.configModel;
        if (configModel == null) {
            return;
        }
        configModel.setConsentGiven(Boolean.valueOf(z));
    }

    @Override // com.onesignal.IOneSignal
    public boolean getDisableGMSMissingPrompt() {
        ConfigModel configModel = this.configModel;
        return configModel != null ? configModel.getDisableGMSMissingPrompt() : Intrinsics.areEqual((Object) this._disableGMSMissingPrompt, (Object) true);
    }

    @Override // com.onesignal.IOneSignal
    public void setDisableGMSMissingPrompt(boolean z) {
        this._disableGMSMissingPrompt = Boolean.valueOf(z);
        ConfigModel configModel = this.configModel;
        if (configModel == null) {
            return;
        }
        configModel.setDisableGMSMissingPrompt(z);
    }

    @Override // com.onesignal.IOneSignal
    public IDebugManager getDebug() {
        return this.debug;
    }

    @Override // com.onesignal.IOneSignal
    public ISessionManager getSession() throws Exception {
        if (getIsInitialized()) {
            ISessionManager iSessionManager = this._session;
            Intrinsics.checkNotNull(iSessionManager);
            return iSessionManager;
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    @Override // com.onesignal.IOneSignal
    public INotificationsManager getNotifications() throws Exception {
        if (getIsInitialized()) {
            INotificationsManager iNotificationsManager = this._notifications;
            Intrinsics.checkNotNull(iNotificationsManager);
            return iNotificationsManager;
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    @Override // com.onesignal.IOneSignal
    public ILocationManager getLocation() throws Exception {
        if (getIsInitialized()) {
            ILocationManager iLocationManager = this._location;
            Intrinsics.checkNotNull(iLocationManager);
            return iLocationManager;
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    @Override // com.onesignal.IOneSignal
    public IInAppMessagesManager getInAppMessages() throws Exception {
        if (getIsInitialized()) {
            IInAppMessagesManager iInAppMessagesManager = this.iam;
            Intrinsics.checkNotNull(iInAppMessagesManager);
            return iInAppMessagesManager;
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    @Override // com.onesignal.IOneSignal
    public IUserManager getUser() throws Exception {
        if (!getIsInitialized()) {
            throw new Exception("Must call 'initWithContext' before use");
        }
        IUserManager iUserManager = this._user;
        Intrinsics.checkNotNull(iUserManager);
        return iUserManager;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01d4 A[Catch: all -> 0x033b, TryCatch #0 {, blocks: (B:4:0x002c, B:6:0x0033, B:9:0x003c, B:11:0x008b, B:13:0x0098, B:17:0x00a1, B:19:0x00ae, B:24:0x00c1, B:26:0x00cb, B:28:0x00cf, B:29:0x00dc, B:31:0x00e0, B:32:0x00ed, B:34:0x00f1, B:35:0x0102, B:37:0x018e, B:40:0x01a2, B:77:0x032e, B:41:0x01c2, B:43:0x01d4, B:44:0x0219, B:46:0x023a, B:51:0x0261, B:58:0x0273, B:61:0x0280, B:63:0x0285, B:65:0x0291, B:66:0x0293, B:68:0x029c, B:71:0x02c3, B:74:0x02de, B:76:0x02f8, B:67:0x0297, B:54:0x026a, B:49:0x025b), top: B:84:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0219 A[Catch: all -> 0x033b, TryCatch #0 {, blocks: (B:4:0x002c, B:6:0x0033, B:9:0x003c, B:11:0x008b, B:13:0x0098, B:17:0x00a1, B:19:0x00ae, B:24:0x00c1, B:26:0x00cb, B:28:0x00cf, B:29:0x00dc, B:31:0x00e0, B:32:0x00ed, B:34:0x00f1, B:35:0x0102, B:37:0x018e, B:40:0x01a2, B:77:0x032e, B:41:0x01c2, B:43:0x01d4, B:44:0x0219, B:46:0x023a, B:51:0x0261, B:58:0x0273, B:61:0x0280, B:63:0x0285, B:65:0x0291, B:66:0x0293, B:68:0x029c, B:71:0x02c3, B:74:0x02de, B:76:0x02f8, B:67:0x0297, B:54:0x026a, B:49:0x025b), top: B:84:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x023a A[Catch: all -> 0x033b, TryCatch #0 {, blocks: (B:4:0x002c, B:6:0x0033, B:9:0x003c, B:11:0x008b, B:13:0x0098, B:17:0x00a1, B:19:0x00ae, B:24:0x00c1, B:26:0x00cb, B:28:0x00cf, B:29:0x00dc, B:31:0x00e0, B:32:0x00ed, B:34:0x00f1, B:35:0x0102, B:37:0x018e, B:40:0x01a2, B:77:0x032e, B:41:0x01c2, B:43:0x01d4, B:44:0x0219, B:46:0x023a, B:51:0x0261, B:58:0x0273, B:61:0x0280, B:63:0x0285, B:65:0x0291, B:66:0x0293, B:68:0x029c, B:71:0x02c3, B:74:0x02de, B:76:0x02f8, B:67:0x0297, B:54:0x026a, B:49:0x025b), top: B:84:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0272  */
    /* JADX WARN: Code duplicated, block: B:60:0x027e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0285 A[Catch: all -> 0x033b, TryCatch #0 {, blocks: (B:4:0x002c, B:6:0x0033, B:9:0x003c, B:11:0x008b, B:13:0x0098, B:17:0x00a1, B:19:0x00ae, B:24:0x00c1, B:26:0x00cb, B:28:0x00cf, B:29:0x00dc, B:31:0x00e0, B:32:0x00ed, B:34:0x00f1, B:35:0x0102, B:37:0x018e, B:40:0x01a2, B:77:0x032e, B:41:0x01c2, B:43:0x01d4, B:44:0x0219, B:46:0x023a, B:51:0x0261, B:58:0x0273, B:61:0x0280, B:63:0x0285, B:65:0x0291, B:66:0x0293, B:68:0x029c, B:71:0x02c3, B:74:0x02de, B:76:0x02f8, B:67:0x0297, B:54:0x026a, B:49:0x025b), top: B:84:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0291 A[Catch: all -> 0x033b, TryCatch #0 {, blocks: (B:4:0x002c, B:6:0x0033, B:9:0x003c, B:11:0x008b, B:13:0x0098, B:17:0x00a1, B:19:0x00ae, B:24:0x00c1, B:26:0x00cb, B:28:0x00cf, B:29:0x00dc, B:31:0x00e0, B:32:0x00ed, B:34:0x00f1, B:35:0x0102, B:37:0x018e, B:40:0x01a2, B:77:0x032e, B:41:0x01c2, B:43:0x01d4, B:44:0x0219, B:46:0x023a, B:51:0x0261, B:58:0x0273, B:61:0x0280, B:63:0x0285, B:65:0x0291, B:66:0x0293, B:68:0x029c, B:71:0x02c3, B:74:0x02de, B:76:0x02f8, B:67:0x0297, B:54:0x026a, B:49:0x025b), top: B:84:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0297 A[Catch: all -> 0x033b, TryCatch #0 {, blocks: (B:4:0x002c, B:6:0x0033, B:9:0x003c, B:11:0x008b, B:13:0x0098, B:17:0x00a1, B:19:0x00ae, B:24:0x00c1, B:26:0x00cb, B:28:0x00cf, B:29:0x00dc, B:31:0x00e0, B:32:0x00ed, B:34:0x00f1, B:35:0x0102, B:37:0x018e, B:40:0x01a2, B:77:0x032e, B:41:0x01c2, B:43:0x01d4, B:44:0x0219, B:46:0x023a, B:51:0x0261, B:58:0x0273, B:61:0x0280, B:63:0x0285, B:65:0x0291, B:66:0x0293, B:68:0x029c, B:71:0x02c3, B:74:0x02de, B:76:0x02f8, B:67:0x0297, B:54:0x026a, B:49:0x025b), top: B:84:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x02f7  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0219, please report this as an issue */
    @Override // com.onesignal.IOneSignal
    public boolean initWithContext(Context context, String appId) {
        boolean z;
        String string$default;
        String string$default2;
        boolean z2;
        Integer numSafeInt;
        SubscriptionModel subscriptionModel;
        boolean z3;
        String strSafeString;
        String carrierName;
        String appVersion;
        SubscriptionStatus subscriptionStatusFromInt;
        Intrinsics.checkNotNullParameter(context, "context");
        Logging.log(LogLevel.DEBUG, "initWithContext(context: " + context + ", appId: " + appId + ')');
        synchronized (this.initLock) {
            if (getIsInitialized()) {
                Logging.log(LogLevel.DEBUG, "initWithContext: SDK already initialized");
                return true;
            }
            Logging.log(LogLevel.DEBUG, "initWithContext: SDK initializing");
            PreferenceStoreFix.INSTANCE.ensureNoObfuscatedPrefStore(context);
            IApplicationService iApplicationService = (IApplicationService) this.services.getService(IApplicationService.class);
            Intrinsics.checkNotNull(iApplicationService, "null cannot be cast to non-null type com.onesignal.core.internal.application.impl.ApplicationService");
            ((ApplicationService) iApplicationService).start(context);
            Logging.INSTANCE.setApplicationService(iApplicationService);
            this.configModel = ((ConfigModelStore) this.services.getService(ConfigModelStore.class)).getModel();
            this.sessionModel = ((SessionModelStore) this.services.getService(SessionModelStore.class)).getModel();
            if (appId == null) {
                ConfigModel configModel = this.configModel;
                Intrinsics.checkNotNull(configModel);
                if (!configModel.hasProperty("appId")) {
                    Logging.warn$default("initWithContext called without providing appId, and no appId has been established!", null, 2, null);
                    return false;
                }
            }
            if (appId != null) {
                ConfigModel configModel2 = this.configModel;
                Intrinsics.checkNotNull(configModel2);
                if (configModel2.hasProperty("appId")) {
                    ConfigModel configModel3 = this.configModel;
                    Intrinsics.checkNotNull(configModel3);
                    z = !Intrinsics.areEqual(configModel3.getAppId(), appId);
                }
                ConfigModel configModel4 = this.configModel;
                Intrinsics.checkNotNull(configModel4);
                configModel4.setAppId(appId);
            } else {
                z = false;
            }
            if (this._consentRequired != null) {
                ConfigModel configModel5 = this.configModel;
                Intrinsics.checkNotNull(configModel5);
                Boolean bool = this._consentRequired;
                Intrinsics.checkNotNull(bool);
                configModel5.setConsentRequired(bool);
            }
            if (this._consentGiven != null) {
                ConfigModel configModel6 = this.configModel;
                Intrinsics.checkNotNull(configModel6);
                Boolean bool2 = this._consentGiven;
                Intrinsics.checkNotNull(bool2);
                configModel6.setConsentGiven(bool2);
            }
            if (this._disableGMSMissingPrompt != null) {
                ConfigModel configModel7 = this.configModel;
                Intrinsics.checkNotNull(configModel7);
                Boolean bool3 = this._disableGMSMissingPrompt;
                Intrinsics.checkNotNull(bool3);
                configModel7.setDisableGMSMissingPrompt(bool3.booleanValue());
            }
            this._location = (ILocationManager) this.services.getService(ILocationManager.class);
            this._user = (IUserManager) this.services.getService(IUserManager.class);
            this._session = (ISessionManager) this.services.getService(ISessionManager.class);
            this.iam = (IInAppMessagesManager) this.services.getService(IInAppMessagesManager.class);
            this._notifications = (INotificationsManager) this.services.getService(INotificationsManager.class);
            this.operationRepo = (IOperationRepo) this.services.getService(IOperationRepo.class);
            this.propertiesModelStore = (PropertiesModelStore) this.services.getService(PropertiesModelStore.class);
            this.identityModelStore = (IdentityModelStore) this.services.getService(IdentityModelStore.class);
            this.subscriptionModelStore = (SubscriptionModelStore) this.services.getService(SubscriptionModelStore.class);
            this.preferencesService = (IPreferencesService) this.services.getService(IPreferencesService.class);
            StartupService startupService = (StartupService) this.services.getService(StartupService.class);
            this.startupService = startupService;
            Intrinsics.checkNotNull(startupService);
            startupService.bootstrap();
            if (!z) {
                IdentityModelStore identityModelStore = this.identityModelStore;
                Intrinsics.checkNotNull(identityModelStore);
                if (!identityModelStore.getModel().hasProperty(IdentityConstants.ONESIGNAL_ID)) {
                    IPreferencesService iPreferencesService = this.preferencesService;
                    Intrinsics.checkNotNull(iPreferencesService);
                    string$default = IPreferencesService.DefaultImpls.getString$default(iPreferencesService, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_LEGACY_PLAYER_ID, null, 4, null);
                    if (string$default == null) {
                        Logging.debug$default("initWithContext: creating new device-scoped user", null, 2, null);
                        createAndSwitchToNewUser$default(this, false, null, 3, null);
                        IOperationRepo iOperationRepo = this.operationRepo;
                        Intrinsics.checkNotNull(iOperationRepo);
                        ConfigModel configModel8 = this.configModel;
                        Intrinsics.checkNotNull(configModel8);
                        String appId2 = configModel8.getAppId();
                        IdentityModelStore identityModelStore2 = this.identityModelStore;
                        Intrinsics.checkNotNull(identityModelStore2);
                        String onesignalId = identityModelStore2.getModel().getOnesignalId();
                        IdentityModelStore identityModelStore3 = this.identityModelStore;
                        Intrinsics.checkNotNull(identityModelStore3);
                        IOperationRepo.DefaultImpls.enqueue$default(iOperationRepo, new LoginUserOperation(appId2, onesignalId, identityModelStore3.getModel().getExternalId(), null, 8, null), false, 2, null);
                    } else {
                        Logging.debug$default("initWithContext: creating user linked to subscription " + string$default, null, 2, null);
                        IPreferencesService iPreferencesService2 = this.preferencesService;
                        Intrinsics.checkNotNull(iPreferencesService2);
                        string$default2 = IPreferencesService.DefaultImpls.getString$default(iPreferencesService2, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_LEGACY_USER_SYNCVALUES, null, 4, null);
                        if (string$default2 != null) {
                            JSONObject jSONObject = new JSONObject(string$default2);
                            numSafeInt = JSONObjectExtensionsKt.safeInt(jSONObject, "notification_types");
                            subscriptionModel = new SubscriptionModel();
                            subscriptionModel.setId(string$default);
                            subscriptionModel.setType(SubscriptionType.PUSH);
                            int value = SubscriptionStatus.NO_PERMISSION.getValue();
                            if (numSafeInt != null && numSafeInt.intValue() == value) {
                                z3 = false;
                            } else {
                                int value2 = SubscriptionStatus.UNSUBSCRIBE.getValue();
                                if (numSafeInt != null && numSafeInt.intValue() == value2) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            }
                            subscriptionModel.setOptedIn(z3);
                            strSafeString = JSONObjectExtensionsKt.safeString(jSONObject, "identifier");
                            if (strSafeString == null) {
                                strSafeString = "";
                            }
                            subscriptionModel.setAddress(strSafeString);
                            if (numSafeInt != null) {
                                subscriptionStatusFromInt = SubscriptionStatus.INSTANCE.fromInt(numSafeInt.intValue());
                                if (subscriptionStatusFromInt == null) {
                                    subscriptionStatusFromInt = SubscriptionStatus.NO_PERMISSION;
                                }
                                subscriptionModel.setStatus(subscriptionStatusFromInt);
                            } else {
                                subscriptionModel.setStatus(SubscriptionStatus.SUBSCRIBED);
                            }
                            subscriptionModel.setSdk(OneSignalUtils.SDK_VERSION);
                            String RELEASE = Build.VERSION.RELEASE;
                            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                            subscriptionModel.setDeviceOS(RELEASE);
                            carrierName = DeviceUtils.INSTANCE.getCarrierName(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                            if (carrierName == null) {
                                carrierName = "";
                            }
                            subscriptionModel.setCarrier(carrierName);
                            appVersion = AndroidUtils.INSTANCE.getAppVersion(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                            if (appVersion == null) {
                                appVersion = "";
                            }
                            subscriptionModel.setAppVersion(appVersion);
                            ConfigModel configModel9 = this.configModel;
                            Intrinsics.checkNotNull(configModel9);
                            configModel9.setPushSubscriptionId(string$default);
                            SubscriptionModelStore subscriptionModelStore = this.subscriptionModelStore;
                            Intrinsics.checkNotNull(subscriptionModelStore);
                            subscriptionModelStore.add(subscriptionModel, ModelChangeTags.NO_PROPOGATE);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        createAndSwitchToNewUser$default(this, z2, null, 2, null);
                        IOperationRepo iOperationRepo2 = this.operationRepo;
                        Intrinsics.checkNotNull(iOperationRepo2);
                        ConfigModel configModel10 = this.configModel;
                        Intrinsics.checkNotNull(configModel10);
                        String appId3 = configModel10.getAppId();
                        IdentityModelStore identityModelStore4 = this.identityModelStore;
                        Intrinsics.checkNotNull(identityModelStore4);
                        IOperationRepo.DefaultImpls.enqueue$default(iOperationRepo2, new LoginUserFromSubscriptionOperation(appId3, identityModelStore4.getModel().getOnesignalId(), string$default), false, 2, null);
                        IPreferencesService iPreferencesService3 = this.preferencesService;
                        Intrinsics.checkNotNull(iPreferencesService3);
                        iPreferencesService3.saveString(PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_LEGACY_PLAYER_ID, null);
                    }
                } else {
                    StringBuilder sb = new StringBuilder("initWithContext: using cached user ");
                    IdentityModelStore identityModelStore5 = this.identityModelStore;
                    Intrinsics.checkNotNull(identityModelStore5);
                    sb.append(identityModelStore5.getModel().getOnesignalId());
                    Logging.debug$default(sb.toString(), null, 2, null);
                }
            } else {
                IPreferencesService iPreferencesService4 = this.preferencesService;
                Intrinsics.checkNotNull(iPreferencesService4);
                string$default = IPreferencesService.DefaultImpls.getString$default(iPreferencesService4, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_LEGACY_PLAYER_ID, null, 4, null);
                if (string$default == null) {
                    Logging.debug$default("initWithContext: creating new device-scoped user", null, 2, null);
                    createAndSwitchToNewUser$default(this, false, null, 3, null);
                    IOperationRepo iOperationRepo3 = this.operationRepo;
                    Intrinsics.checkNotNull(iOperationRepo3);
                    ConfigModel configModel11 = this.configModel;
                    Intrinsics.checkNotNull(configModel11);
                    String appId4 = configModel11.getAppId();
                    IdentityModelStore identityModelStore6 = this.identityModelStore;
                    Intrinsics.checkNotNull(identityModelStore6);
                    String onesignalId2 = identityModelStore6.getModel().getOnesignalId();
                    IdentityModelStore identityModelStore7 = this.identityModelStore;
                    Intrinsics.checkNotNull(identityModelStore7);
                    IOperationRepo.DefaultImpls.enqueue$default(iOperationRepo3, new LoginUserOperation(appId4, onesignalId2, identityModelStore7.getModel().getExternalId(), null, 8, null), false, 2, null);
                } else {
                    Logging.debug$default("initWithContext: creating user linked to subscription " + string$default, null, 2, null);
                    IPreferencesService iPreferencesService5 = this.preferencesService;
                    Intrinsics.checkNotNull(iPreferencesService5);
                    string$default2 = IPreferencesService.DefaultImpls.getString$default(iPreferencesService5, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_LEGACY_USER_SYNCVALUES, null, 4, null);
                    if (string$default2 != null) {
                        JSONObject jSONObject2 = new JSONObject(string$default2);
                        numSafeInt = JSONObjectExtensionsKt.safeInt(jSONObject2, "notification_types");
                        subscriptionModel = new SubscriptionModel();
                        subscriptionModel.setId(string$default);
                        subscriptionModel.setType(SubscriptionType.PUSH);
                        int value3 = SubscriptionStatus.NO_PERMISSION.getValue();
                        if (numSafeInt != null) {
                            z3 = false;
                            subscriptionModel.setOptedIn(z3);
                            strSafeString = JSONObjectExtensionsKt.safeString(jSONObject2, "identifier");
                            if (strSafeString == null) {
                                strSafeString = "";
                            }
                            subscriptionModel.setAddress(strSafeString);
                            if (numSafeInt != null) {
                                subscriptionStatusFromInt = SubscriptionStatus.INSTANCE.fromInt(numSafeInt.intValue());
                                if (subscriptionStatusFromInt == null) {
                                    subscriptionStatusFromInt = SubscriptionStatus.NO_PERMISSION;
                                }
                                subscriptionModel.setStatus(subscriptionStatusFromInt);
                            } else {
                                subscriptionModel.setStatus(SubscriptionStatus.SUBSCRIBED);
                            }
                            subscriptionModel.setSdk(OneSignalUtils.SDK_VERSION);
                            String RELEASE2 = Build.VERSION.RELEASE;
                            Intrinsics.checkNotNullExpressionValue(RELEASE2, "RELEASE");
                            subscriptionModel.setDeviceOS(RELEASE2);
                            carrierName = DeviceUtils.INSTANCE.getCarrierName(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                            if (carrierName == null) {
                                carrierName = "";
                            }
                            subscriptionModel.setCarrier(carrierName);
                            appVersion = AndroidUtils.INSTANCE.getAppVersion(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                            if (appVersion == null) {
                                appVersion = "";
                            }
                            subscriptionModel.setAppVersion(appVersion);
                            ConfigModel configModel12 = this.configModel;
                            Intrinsics.checkNotNull(configModel12);
                            configModel12.setPushSubscriptionId(string$default);
                            SubscriptionModelStore subscriptionModelStore2 = this.subscriptionModelStore;
                            Intrinsics.checkNotNull(subscriptionModelStore2);
                            subscriptionModelStore2.add(subscriptionModel, ModelChangeTags.NO_PROPOGATE);
                            z2 = true;
                        }
                        int value4 = SubscriptionStatus.UNSUBSCRIBE.getValue();
                        if (numSafeInt != null) {
                            z3 = false;
                            subscriptionModel.setOptedIn(z3);
                            strSafeString = JSONObjectExtensionsKt.safeString(jSONObject2, "identifier");
                            if (strSafeString == null) {
                                strSafeString = "";
                            }
                            subscriptionModel.setAddress(strSafeString);
                            if (numSafeInt != null) {
                                subscriptionStatusFromInt = SubscriptionStatus.INSTANCE.fromInt(numSafeInt.intValue());
                                if (subscriptionStatusFromInt == null) {
                                    subscriptionStatusFromInt = SubscriptionStatus.NO_PERMISSION;
                                }
                                subscriptionModel.setStatus(subscriptionStatusFromInt);
                            } else {
                                subscriptionModel.setStatus(SubscriptionStatus.SUBSCRIBED);
                            }
                            subscriptionModel.setSdk(OneSignalUtils.SDK_VERSION);
                            String RELEASE3 = Build.VERSION.RELEASE;
                            Intrinsics.checkNotNullExpressionValue(RELEASE3, "RELEASE");
                            subscriptionModel.setDeviceOS(RELEASE3);
                            carrierName = DeviceUtils.INSTANCE.getCarrierName(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                            if (carrierName == null) {
                                carrierName = "";
                            }
                            subscriptionModel.setCarrier(carrierName);
                            appVersion = AndroidUtils.INSTANCE.getAppVersion(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                            if (appVersion == null) {
                                appVersion = "";
                            }
                            subscriptionModel.setAppVersion(appVersion);
                            ConfigModel configModel13 = this.configModel;
                            Intrinsics.checkNotNull(configModel13);
                            configModel13.setPushSubscriptionId(string$default);
                            SubscriptionModelStore subscriptionModelStore3 = this.subscriptionModelStore;
                            Intrinsics.checkNotNull(subscriptionModelStore3);
                            subscriptionModelStore3.add(subscriptionModel, ModelChangeTags.NO_PROPOGATE);
                            z2 = true;
                        }
                        z3 = true;
                        subscriptionModel.setOptedIn(z3);
                        strSafeString = JSONObjectExtensionsKt.safeString(jSONObject2, "identifier");
                        if (strSafeString == null) {
                            strSafeString = "";
                        }
                        subscriptionModel.setAddress(strSafeString);
                        if (numSafeInt != null) {
                            subscriptionStatusFromInt = SubscriptionStatus.INSTANCE.fromInt(numSafeInt.intValue());
                            if (subscriptionStatusFromInt == null) {
                                subscriptionStatusFromInt = SubscriptionStatus.NO_PERMISSION;
                            }
                            subscriptionModel.setStatus(subscriptionStatusFromInt);
                        } else {
                            subscriptionModel.setStatus(SubscriptionStatus.SUBSCRIBED);
                        }
                        subscriptionModel.setSdk(OneSignalUtils.SDK_VERSION);
                        String RELEASE4 = Build.VERSION.RELEASE;
                        Intrinsics.checkNotNullExpressionValue(RELEASE4, "RELEASE");
                        subscriptionModel.setDeviceOS(RELEASE4);
                        carrierName = DeviceUtils.INSTANCE.getCarrierName(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                        if (carrierName == null) {
                            carrierName = "";
                        }
                        subscriptionModel.setCarrier(carrierName);
                        appVersion = AndroidUtils.INSTANCE.getAppVersion(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
                        if (appVersion == null) {
                            appVersion = "";
                        }
                        subscriptionModel.setAppVersion(appVersion);
                        ConfigModel configModel14 = this.configModel;
                        Intrinsics.checkNotNull(configModel14);
                        configModel14.setPushSubscriptionId(string$default);
                        SubscriptionModelStore subscriptionModelStore4 = this.subscriptionModelStore;
                        Intrinsics.checkNotNull(subscriptionModelStore4);
                        subscriptionModelStore4.add(subscriptionModel, ModelChangeTags.NO_PROPOGATE);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    createAndSwitchToNewUser$default(this, z2, null, 2, null);
                    IOperationRepo iOperationRepo4 = this.operationRepo;
                    Intrinsics.checkNotNull(iOperationRepo4);
                    ConfigModel configModel15 = this.configModel;
                    Intrinsics.checkNotNull(configModel15);
                    String appId5 = configModel15.getAppId();
                    IdentityModelStore identityModelStore8 = this.identityModelStore;
                    Intrinsics.checkNotNull(identityModelStore8);
                    IOperationRepo.DefaultImpls.enqueue$default(iOperationRepo4, new LoginUserFromSubscriptionOperation(appId5, identityModelStore8.getModel().getOnesignalId(), string$default), false, 2, null);
                    IPreferencesService iPreferencesService6 = this.preferencesService;
                    Intrinsics.checkNotNull(iPreferencesService6);
                    iPreferencesService6.saveString(PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_LEGACY_PLAYER_ID, null);
                }
            }
            StartupService startupService2 = this.startupService;
            Intrinsics.checkNotNull(startupService2);
            startupService2.start();
            setInitialized(true);
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    @Override // com.onesignal.IOneSignal
    public void login(final String externalId, String jwtBearerToken) throws Exception {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        Logging.log(LogLevel.DEBUG, "login(externalId: " + externalId + ", jwtBearerToken: " + jwtBearerToken + ')');
        if (!getIsInitialized()) {
            throw new Exception("Must call 'initWithContext' before 'login'");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "";
        synchronized (this.loginLock) {
            IdentityModelStore identityModelStore = this.identityModelStore;
            Intrinsics.checkNotNull(identityModelStore);
            objectRef.element = identityModelStore.getModel().getExternalId();
            IdentityModelStore identityModelStore2 = this.identityModelStore;
            Intrinsics.checkNotNull(identityModelStore2);
            objectRef2.element = identityModelStore2.getModel().getOnesignalId();
            if (Intrinsics.areEqual(objectRef.element, externalId)) {
                return;
            }
            createAndSwitchToNewUser$default(this, false, new Function2<IdentityModel, PropertiesModel, Unit>() { // from class: com.onesignal.internal.OneSignalImp$login$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(IdentityModel identityModel, PropertiesModel propertiesModel) {
                    invoke2(identityModel, propertiesModel);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(IdentityModel identityModel, PropertiesModel propertiesModel) {
                    Intrinsics.checkNotNullParameter(identityModel, "identityModel");
                    Intrinsics.checkNotNullParameter(propertiesModel, "<anonymous parameter 1>");
                    identityModel.setExternalId(externalId);
                }
            }, 1, null);
            IdentityModelStore identityModelStore3 = this.identityModelStore;
            Intrinsics.checkNotNull(identityModelStore3);
            objectRef3.element = identityModelStore3.getModel().getOnesignalId();
            Unit unit = Unit.INSTANCE;
            ThreadUtilsKt.suspendifyOnThread$default(0, new AnonymousClass2(objectRef3, externalId, objectRef, objectRef2, null), 1, null);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.internal.OneSignalImp$login$2, reason: invalid class name */
    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.internal.OneSignalImp$login$2", f = "OneSignalImp.kt", i = {}, l = {376, 393}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $currentIdentityExternalId;
        final /* synthetic */ Ref.ObjectRef<String> $currentIdentityOneSignalId;
        final /* synthetic */ String $externalId;
        final /* synthetic */ Ref.ObjectRef<String> $newIdentityOneSignalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<String> objectRef, String str, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$newIdentityOneSignalId = objectRef;
            this.$externalId = str;
            this.$currentIdentityExternalId = objectRef2;
            this.$currentIdentityOneSignalId = objectRef3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OneSignalImp.this.new AnonymousClass2(this.$newIdentityOneSignalId, this.$externalId, this.$currentIdentityExternalId, this.$currentIdentityOneSignalId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00aa, code lost:
        
            if (r9.enqueueAndWait(new com.onesignal.user.internal.operations.RefreshUserOperation(r4, r5.getModel().getOnesignalId()), true, r8) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IOperationRepo iOperationRepo = OneSignalImp.this.operationRepo;
                Intrinsics.checkNotNull(iOperationRepo);
                ConfigModel configModel = OneSignalImp.this.configModel;
                Intrinsics.checkNotNull(configModel);
                String appId = configModel.getAppId();
                String str = this.$newIdentityOneSignalId.element;
                String str2 = this.$externalId;
                String str3 = this.$currentIdentityExternalId.element == null ? this.$currentIdentityOneSignalId.element : null;
                this.label = 1;
                obj = iOperationRepo.enqueueAndWait(new LoginUserOperation(appId, str, str2, str3), true, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            if (((Boolean) obj).booleanValue()) {
                IOperationRepo iOperationRepo2 = OneSignalImp.this.operationRepo;
                Intrinsics.checkNotNull(iOperationRepo2);
                ConfigModel configModel2 = OneSignalImp.this.configModel;
                Intrinsics.checkNotNull(configModel2);
                String appId2 = configModel2.getAppId();
                IdentityModelStore identityModelStore = OneSignalImp.this.identityModelStore;
                Intrinsics.checkNotNull(identityModelStore);
                this.label = 2;
            } else {
                Logging.log(LogLevel.ERROR, "Could not login user");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.onesignal.IOneSignal
    public void logout() throws Exception {
        Logging.log(LogLevel.DEBUG, "logout()");
        if (!getIsInitialized()) {
            throw new Exception("Must call 'initWithContext' before 'logout'");
        }
        synchronized (this.loginLock) {
            IdentityModelStore identityModelStore = this.identityModelStore;
            Intrinsics.checkNotNull(identityModelStore);
            if (identityModelStore.getModel().getExternalId() == null) {
                return;
            }
            createAndSwitchToNewUser$default(this, false, null, 3, null);
            IOperationRepo iOperationRepo = this.operationRepo;
            Intrinsics.checkNotNull(iOperationRepo);
            ConfigModel configModel = this.configModel;
            Intrinsics.checkNotNull(configModel);
            String appId = configModel.getAppId();
            IdentityModelStore identityModelStore2 = this.identityModelStore;
            Intrinsics.checkNotNull(identityModelStore2);
            String onesignalId = identityModelStore2.getModel().getOnesignalId();
            IdentityModelStore identityModelStore3 = this.identityModelStore;
            Intrinsics.checkNotNull(identityModelStore3);
            IOperationRepo.DefaultImpls.enqueue$default(iOperationRepo, new LoginUserOperation(appId, onesignalId, identityModelStore3.getModel().getExternalId(), null, 8, null), false, 2, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void createAndSwitchToNewUser$default(OneSignalImp oneSignalImp, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        oneSignalImp.createAndSwitchToNewUser(z, function2);
    }

    private final void createAndSwitchToNewUser(boolean suppressBackendOperation, Function2<? super IdentityModel, ? super PropertiesModel, Unit> modify) {
        Object next;
        String strCreateLocalId;
        String address;
        SubscriptionStatus status;
        String id;
        ConfigModel configModel;
        Logging.debug$default("createAndSwitchToNewUser()", null, 2, null);
        String strCreateLocalId2 = IDManager.INSTANCE.createLocalId();
        IdentityModel identityModel = new IdentityModel();
        identityModel.setOnesignalId(strCreateLocalId2);
        PropertiesModel propertiesModel = new PropertiesModel();
        propertiesModel.setOnesignalId(strCreateLocalId2);
        if (modify != null) {
            modify.invoke(identityModel, propertiesModel);
        }
        ArrayList arrayList = new ArrayList();
        SubscriptionModelStore subscriptionModelStore = this.subscriptionModelStore;
        Intrinsics.checkNotNull(subscriptionModelStore);
        Iterator it2 = subscriptionModelStore.list().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            id = ((SubscriptionModel) next).getId();
            configModel = this.configModel;
            Intrinsics.checkNotNull(configModel);
        } while (!Intrinsics.areEqual(id, configModel.getPushSubscriptionId()));
        SubscriptionModel subscriptionModel = (SubscriptionModel) next;
        SubscriptionModel subscriptionModel2 = new SubscriptionModel();
        if (subscriptionModel == null || (strCreateLocalId = subscriptionModel.getId()) == null) {
            strCreateLocalId = IDManager.INSTANCE.createLocalId();
        }
        subscriptionModel2.setId(strCreateLocalId);
        subscriptionModel2.setType(SubscriptionType.PUSH);
        subscriptionModel2.setOptedIn(subscriptionModel != null ? subscriptionModel.getOptedIn() : true);
        if (subscriptionModel == null || (address = subscriptionModel.getAddress()) == null) {
            address = "";
        }
        subscriptionModel2.setAddress(address);
        if (subscriptionModel == null || (status = subscriptionModel.getStatus()) == null) {
            status = SubscriptionStatus.NO_PERMISSION;
        }
        subscriptionModel2.setStatus(status);
        subscriptionModel2.setSdk(OneSignalUtils.SDK_VERSION);
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        subscriptionModel2.setDeviceOS(RELEASE);
        String carrierName = DeviceUtils.INSTANCE.getCarrierName(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
        if (carrierName == null) {
            carrierName = "";
        }
        subscriptionModel2.setCarrier(carrierName);
        String appVersion = AndroidUtils.INSTANCE.getAppVersion(((IApplicationService) this.services.getService(IApplicationService.class)).getAppContext());
        subscriptionModel2.setAppVersion(appVersion != null ? appVersion : "");
        ConfigModel configModel2 = this.configModel;
        Intrinsics.checkNotNull(configModel2);
        configModel2.setPushSubscriptionId(subscriptionModel2.getId());
        arrayList.add(subscriptionModel2);
        SubscriptionModelStore subscriptionModelStore2 = this.subscriptionModelStore;
        Intrinsics.checkNotNull(subscriptionModelStore2);
        subscriptionModelStore2.clear(ModelChangeTags.NO_PROPOGATE);
        IdentityModelStore identityModelStore = this.identityModelStore;
        Intrinsics.checkNotNull(identityModelStore);
        ISingletonModelStore.DefaultImpls.replace$default(identityModelStore, identityModel, null, 2, null);
        PropertiesModelStore propertiesModelStore = this.propertiesModelStore;
        Intrinsics.checkNotNull(propertiesModelStore);
        ISingletonModelStore.DefaultImpls.replace$default(propertiesModelStore, propertiesModel, null, 2, null);
        if (suppressBackendOperation) {
            SubscriptionModelStore subscriptionModelStore3 = this.subscriptionModelStore;
            Intrinsics.checkNotNull(subscriptionModelStore3);
            subscriptionModelStore3.replaceAll(arrayList, ModelChangeTags.NO_PROPOGATE);
        } else {
            if (subscriptionModel != null) {
                IOperationRepo iOperationRepo = this.operationRepo;
                Intrinsics.checkNotNull(iOperationRepo);
                ConfigModel configModel3 = this.configModel;
                Intrinsics.checkNotNull(configModel3);
                IOperationRepo.DefaultImpls.enqueue$default(iOperationRepo, new TransferSubscriptionOperation(configModel3.getAppId(), subscriptionModel.getId(), strCreateLocalId2), false, 2, null);
                SubscriptionModelStore subscriptionModelStore4 = this.subscriptionModelStore;
                Intrinsics.checkNotNull(subscriptionModelStore4);
                subscriptionModelStore4.replaceAll(arrayList, ModelChangeTags.NO_PROPOGATE);
                return;
            }
            SubscriptionModelStore subscriptionModelStore5 = this.subscriptionModelStore;
            Intrinsics.checkNotNull(subscriptionModelStore5);
            IModelStore.DefaultImpls.replaceAll$default(subscriptionModelStore5, arrayList, null, 2, null);
        }
    }

    @Override // com.onesignal.common.services.IServiceProvider
    public <T> boolean hasService(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return this.services.hasService(c);
    }

    @Override // com.onesignal.common.services.IServiceProvider
    public <T> T getService(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return (T) this.services.getService(c);
    }

    @Override // com.onesignal.common.services.IServiceProvider
    public <T> T getServiceOrNull(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return (T) this.services.getServiceOrNull(c);
    }

    @Override // com.onesignal.common.services.IServiceProvider
    public <T> List<T> getAllServices(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return this.services.getAllServices(c);
    }
}
