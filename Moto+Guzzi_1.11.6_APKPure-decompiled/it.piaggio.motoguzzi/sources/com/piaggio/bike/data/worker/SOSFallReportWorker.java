package com.piaggio.bike.data.worker;

import android.app.Notification;
import android.content.Context;
import android.media.RingtoneManager;
import androidx.core.app.NotificationCompat;
import androidx.work.CoroutineWorker;
import androidx.work.Data;
import androidx.work.ForegroundInfo;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.gigya.android.sdk.account.models.Phone;
import com.gigya.android.sdk.account.models.Profile;
import com.google.android.gms.maps.model.LatLng;
import com.piaggio.bike.R;
import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.notification.AppNotificationManager;
import com.piaggio.bike.data.repository.SosRepository;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.sos.SosNotificationManager;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.utils.LocationHelper;
import com.yalantis.ucrop.UCrop;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;
import timber.log.Timber;

/* JADX INFO: compiled from: SOSFallReportWorker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBG\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0016J\r\u0010\u0019\u001a\u00070\u001a¢\u0006\u0002\b\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/data/worker/SOSFallReportWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "sosRepository", "Lcom/piaggio/bike/data/repository/SosRepository;", "locationHelper", "Lcom/piaggio/bike/utils/LocationHelper;", "brand", "", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "sosNotificationManager", "Lcom/piaggio/bike/data/sos/SosNotificationManager;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/piaggio/bike/data/repository/SosRepository;Lcom/piaggio/bike/utils/LocationHelper;Ljava/lang/String;Lcom/piaggio/bike/data/sos/SosManager;Lcom/piaggio/bike/data/sos/SosNotificationManager;)V", "lastErrorCode", "", "getForegroundInfo", "Landroidx/work/ForegroundInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Landroidx/work/ListenableWorker$Result;", "createRetrySOSFallNotification", "Landroid/app/Notification;", "Lorg/jspecify/annotations/NonNull;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SOSFallReportWorker extends CoroutineWorker {
    private static final int MAX_ATTEMPT = 180;
    private static final int NOTIFICATION_ID = 1024;
    public static final String WORKER_NAME = "SOS_FALL_REPORT";
    public static final String WORKER_OUTPUT = "SOS_FALL_REPORT_OUTPUT";
    private final Context appContext;
    private final String brand;
    private int lastErrorCode;
    private final LocationHelper locationHelper;
    private final SosManager sosManager;
    private final SosNotificationManager sosNotificationManager;
    private final SosRepository sosRepository;

    /* JADX INFO: renamed from: com.piaggio.bike.data.worker.SOSFallReportWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: SOSFallReportWorker.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.worker.SOSFallReportWorker", f = "SOSFallReportWorker.kt", i = {0, 0, 1, 1, 2, 2, 2, 2}, l = {87, 94, UCrop.RESULT_ERROR}, m = "doWork", n = {"canFetchLocation", "isPermissionGranted", "canFetchLocation", "isPermissionGranted", "currentLocation", "currentUserPhone", "canFetchLocation", "isPermissionGranted"}, nl = {88, 93, 102}, s = {"I$0", "Z$0", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SOSFallReportWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @AssistedInject
    public SOSFallReportWorker(@Assisted Context appContext, @Assisted WorkerParameters workerParams, SosRepository sosRepository, LocationHelper locationHelper, @Brand String brand, SosManager sosManager, SosNotificationManager sosNotificationManager) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(sosRepository, "sosRepository");
        Intrinsics.checkNotNullParameter(locationHelper, "locationHelper");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(sosManager, "sosManager");
        Intrinsics.checkNotNullParameter(sosNotificationManager, "sosNotificationManager");
        this.appContext = appContext;
        this.sosRepository = sosRepository;
        this.locationHelper = locationHelper;
        this.brand = brand;
        this.sosManager = sosManager;
        this.sosNotificationManager = sosNotificationManager;
        this.lastErrorCode = -1;
    }

    @Override // androidx.work.CoroutineWorker
    public Object getForegroundInfo(Continuation<? super ForegroundInfo> continuation) {
        return new ForegroundInfo(1024, createRetrySOSFallNotification());
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c9 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x003a, B:65:0x012e, B:19:0x004b, B:49:0x00d8, B:51:0x00e2, B:53:0x00ea, B:55:0x00f0, B:57:0x00f6, B:59:0x00fe, B:62:0x0106, B:46:0x00c9, B:50:0x00db, B:44:0x00bf, B:36:0x00a3, B:24:0x0058, B:39:0x00ac), top: B:72:0x0026, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[Catch: all -> 0x0050, PHI: r0 r1 r14
      0x00d8: PHI (r0v11 boolean) = (r0v9 boolean), (r0v15 boolean) binds: [B:47:0x00d5, B:19:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r1v5 int) = (r1v2 int), (r1v9 int) binds: [B:47:0x00d5, B:19:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r14v15 java.lang.Object) = (r14v10 java.lang.Object), (r14v1 java.lang.Object) binds: [B:47:0x00d5, B:19:0x004b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0050, blocks: (B:14:0x003a, B:65:0x012e, B:19:0x004b, B:49:0x00d8, B:51:0x00e2, B:53:0x00ea, B:55:0x00f0, B:57:0x00f6, B:59:0x00fe, B:62:0x0106, B:46:0x00c9, B:50:0x00db, B:44:0x00bf, B:36:0x00a3, B:24:0x0058, B:39:0x00ac), top: B:72:0x0026, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00db A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x003a, B:65:0x012e, B:19:0x004b, B:49:0x00d8, B:51:0x00e2, B:53:0x00ea, B:55:0x00f0, B:57:0x00f6, B:59:0x00fe, B:62:0x0106, B:46:0x00c9, B:50:0x00db, B:44:0x00bf, B:36:0x00a3, B:24:0x0058, B:39:0x00ac), top: B:72:0x0026, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ea A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x003a, B:65:0x012e, B:19:0x004b, B:49:0x00d8, B:51:0x00e2, B:53:0x00ea, B:55:0x00f0, B:57:0x00f6, B:59:0x00fe, B:62:0x0106, B:46:0x00c9, B:50:0x00db, B:44:0x00bf, B:36:0x00a3, B:24:0x0058, B:39:0x00ac), top: B:72:0x0026, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0104  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x012b, code lost:
    
        if (r14 == r9) goto L64;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean locationPermissionState;
        boolean z;
        LatLng latLng;
        GigyaManager.PiaggioGigyaAccount accountData;
        String number;
        Profile profile;
        List<Phone> phones;
        Phone phone;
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
        Object currentLocation = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        int i2 = 0;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        locationPermissionState = anonymousClass2.Z$0;
                        int i3 = anonymousClass2.I$0;
                        ResultKt.throwOnFailure(currentLocation);
                        i2 = i3;
                    } else if (i == 2) {
                        z = anonymousClass2.Z$0;
                        i2 = anonymousClass2.I$0;
                        ResultKt.throwOnFailure(currentLocation);
                        latLng = (LatLng) currentLocation;
                        accountData = GigyaManager.INSTANCE.getAccountData();
                        if (accountData != null || (profile = accountData.getProfile()) == null || (phones = profile.getPhones()) == null || (phone = (Phone) CollectionsKt.firstOrNull((List) phones)) == null || (number = phone.getNumber()) == null) {
                            number = "";
                        }
                        String str = number;
                        int i4 = i2;
                        SosRepository sosRepository = this.sosRepository;
                        String str2 = this.brand;
                        double d = latLng.latitude;
                        double d2 = latLng.longitude;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(latLng);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        anonymousClass2.I$0 = i4;
                        anonymousClass2.Z$0 = z;
                        anonymousClass2.label = 3;
                        currentLocation = sosRepository.reportFall(str2, d, d2, str, anonymousClass2);
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z2 = anonymousClass2.Z$0;
                        int i5 = anonymousClass2.I$0;
                        ResultKt.throwOnFailure(currentLocation);
                    }
                    this.sosManager.onUpdateSosEvent((SosEvent) currentLocation);
                    this.sosNotificationManager.showSosSendingEventNotification(true);
                    ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
                    Intrinsics.checkNotNull(resultSuccess);
                    return resultSuccess;
                }
                ResultKt.throwOnFailure(currentLocation);
                if (isStopped()) {
                    ListenableWorker.Result resultFailure = ListenableWorker.Result.failure(new Data.Builder().putInt(WORKER_OUTPUT, this.lastErrorCode).build());
                    Intrinsics.checkNotNullExpressionValue(resultFailure, "failure(...)");
                    return resultFailure;
                }
                if (getRunAttemptCount() > MAX_ATTEMPT) {
                    ListenableWorker.Result resultFailure2 = ListenableWorker.Result.failure(new Data.Builder().putInt(WORKER_OUTPUT, this.lastErrorCode).build());
                    Intrinsics.checkNotNullExpressionValue(resultFailure2, "failure(...)");
                    return resultFailure2;
                }
                locationPermissionState = this.locationHelper.getLocationPermissionState();
                if (locationPermissionState) {
                    LocationHelper locationHelper = this.locationHelper;
                    anonymousClass2.I$0 = 1;
                    anonymousClass2.Z$0 = locationPermissionState;
                    anonymousClass2.label = 1;
                    if (locationHelper.getLocationSettingsState(anonymousClass2) != coroutine_suspended) {
                        i2 = 1;
                    }
                } else {
                    z = locationPermissionState;
                    if (i2 != 0) {
                        LocationHelper locationHelper2 = this.locationHelper;
                        anonymousClass2.I$0 = i2;
                        anonymousClass2.Z$0 = z;
                        anonymousClass2.label = 2;
                        currentLocation = locationHelper2.getCurrentLocation(anonymousClass2);
                        if (currentLocation == coroutine_suspended) {
                            latLng = (LatLng) currentLocation;
                            accountData = GigyaManager.INSTANCE.getAccountData();
                            if (accountData != null) {
                                number = "";
                            } else {
                                number = "";
                            }
                            String str3 = number;
                            int i6 = i2;
                            SosRepository sosRepository2 = this.sosRepository;
                            String str4 = this.brand;
                            double d3 = latLng.latitude;
                            double d4 = latLng.longitude;
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(latLng);
                            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            anonymousClass2.I$0 = i6;
                            anonymousClass2.Z$0 = z;
                            anonymousClass2.label = 3;
                            currentLocation = sosRepository2.reportFall(str4, d3, d4, str3, anonymousClass2);
                        }
                    } else {
                        latLng = new LatLng(0.0d, 0.0d);
                        accountData = GigyaManager.INSTANCE.getAccountData();
                        if (accountData != null) {
                            number = "";
                        } else {
                            number = "";
                        }
                        String str5 = number;
                        int i7 = i2;
                        SosRepository sosRepository3 = this.sosRepository;
                        String str6 = this.brand;
                        double d5 = latLng.latitude;
                        double d6 = latLng.longitude;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(latLng);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                        anonymousClass2.I$0 = i7;
                        anonymousClass2.Z$0 = z;
                        anonymousClass2.label = 3;
                        currentLocation = sosRepository3.reportFall(str6, d5, d6, str5, anonymousClass2);
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                Timber.INSTANCE.e(th);
                Unit unit = Unit.INSTANCE;
            }
            z = locationPermissionState;
            if (i2 != 0) {
                LocationHelper locationHelper3 = this.locationHelper;
                anonymousClass2.I$0 = i2;
                anonymousClass2.Z$0 = z;
                anonymousClass2.label = 2;
                currentLocation = locationHelper3.getCurrentLocation(anonymousClass2);
                if (currentLocation == coroutine_suspended) {
                    latLng = (LatLng) currentLocation;
                    accountData = GigyaManager.INSTANCE.getAccountData();
                    if (accountData != null) {
                        number = "";
                    } else {
                        number = "";
                    }
                    String str7 = number;
                    int i8 = i2;
                    SosRepository sosRepository4 = this.sosRepository;
                    String str8 = this.brand;
                    double d7 = latLng.latitude;
                    double d8 = latLng.longitude;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(latLng);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                    anonymousClass2.I$0 = i8;
                    anonymousClass2.Z$0 = z;
                    anonymousClass2.label = 3;
                    currentLocation = sosRepository4.reportFall(str8, d7, d8, str7, anonymousClass2);
                }
            } else {
                latLng = new LatLng(0.0d, 0.0d);
                accountData = GigyaManager.INSTANCE.getAccountData();
                if (accountData != null) {
                    number = "";
                } else {
                    number = "";
                }
                String str9 = number;
                int i9 = i2;
                SosRepository sosRepository5 = this.sosRepository;
                String str10 = this.brand;
                double d9 = latLng.latitude;
                double d10 = latLng.longitude;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(latLng);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str9);
                anonymousClass2.I$0 = i9;
                anonymousClass2.Z$0 = z;
                anonymousClass2.label = 3;
                currentLocation = sosRepository5.reportFall(str10, d9, d10, str9, anonymousClass2);
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            Timber.INSTANCE.e(th2);
            if (th2 instanceof HttpException) {
                this.lastErrorCode = th2.code();
            }
            ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
            Intrinsics.checkNotNull(resultRetry);
            return resultRetry;
        }
    }

    private final Notification createRetrySOSFallNotification() {
        Notification notificationBuild = new NotificationCompat.Builder(getApplicationContext(), AppNotificationManager.CHANNEL_ID_SOS).setSmallIcon(R.drawable.ic_warning).setContentTitle(getApplicationContext().getString(R.string.sos_sending_event_notification_title)).setContentText("Report Falling time: " + (getRunAttemptCount() + 1)).setSound(RingtoneManager.getDefaultUri(2)).setAutoCancel(true).setPriority(2).setVisibility(1).setVibrate(new long[0]).setCategory("msg").build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }
}
