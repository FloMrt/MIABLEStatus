package com.piaggio.bike.utils;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.data.sos.SosObserverManager;
import com.piaggio.bike.ui.sos.exception.CannotGetLocationException;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: LocationHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/utils/LocationHelper;", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "sosObserverManager", "Lcom/piaggio/bike/data/sos/SosObserverManager;", "<init>", "(Landroid/content/Context;Lcom/piaggio/bike/data/sos/SosObserverManager;)V", "getContext", "()Landroid/content/Context;", "fusedLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "getLocationPermissionState", "", "getLocationSettingsState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentLocation", "Lcom/google/android/gms/maps/model/LatLng;", "getCurrentCountryCode", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationHelper {
    private final Context context;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private final SosObserverManager sosObserverManager;

    @Inject
    public LocationHelper(@ApplicationContext Context context, SosObserverManager sosObserverManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sosObserverManager, "sosObserverManager");
        this.context = context;
        this.sosObserverManager = sosObserverManager;
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        this.fusedLocationProviderClient = fusedLocationProviderClient;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getLocationPermissionState() {
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING);
        arrayListArrayListOf.add(LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING);
        Context context = this.context;
        String[] strArr = (String[]) arrayListArrayListOf.toArray(new String[0]);
        return ContextExtensionKt.isPermissionGranted(context, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final Object getLocationSettingsState(Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        LocationRequest locationRequestBuild = new LocationRequest.Builder(100, 3600000L).build();
        Intrinsics.checkNotNullExpressionValue(locationRequestBuild, "build(...)");
        LocationSettingsRequest locationSettingsRequestBuild = new LocationSettingsRequest.Builder().addLocationRequest(locationRequestBuild).build();
        Intrinsics.checkNotNullExpressionValue(locationSettingsRequestBuild, "build(...)");
        Task<LocationSettingsResponse> taskCheckLocationSettings = LocationServices.getSettingsClient(getContext()).checkLocationSettings(locationSettingsRequestBuild);
        final Function1<LocationSettingsResponse, Unit> function1 = new Function1<LocationSettingsResponse, Unit>() { // from class: com.piaggio.bike.utils.LocationHelper$getLocationSettingsState$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LocationSettingsResponse locationSettingsResponse) {
                invoke2(locationSettingsResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LocationSettingsResponse locationSettingsResponse) {
                Timber.INSTANCE.d("Location settings enabled: " + locationSettingsResponse.getLocationSettingsStates(), new Object[0]);
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1373constructorimpl(true));
            }
        };
        taskCheckLocationSettings.addOnSuccessListener(new OnSuccessListener(function1) { // from class: com.piaggio.bike.utils.LocationHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0
            private final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.function = function1;
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final /* synthetic */ void onSuccess(Object obj) {
                this.function.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.piaggio.bike.utils.LocationHelper$getLocationSettingsState$2$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1373constructorimpl(ResultKt.createFailure(exception)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object getCurrentLocation(Continuation<? super LatLng> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        CurrentLocationRequest currentLocationRequestBuild = new CurrentLocationRequest.Builder().setPriority(100).setMaxUpdateAgeMillis(15000L).build();
        Intrinsics.checkNotNullExpressionValue(currentLocationRequestBuild, "build(...)");
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        Task<Location> currentLocation = this.sosObserverManager.getIsAppForegrounded() ? this.fusedLocationProviderClient.getCurrentLocation(currentLocationRequestBuild, new CancellationToken() { // from class: com.piaggio.bike.utils.LocationHelper$getCurrentLocation$2$token$1
            @Override // com.google.android.gms.tasks.CancellationToken
            public boolean isCancellationRequested() {
                return false;
            }

            @Override // com.google.android.gms.tasks.CancellationToken
            public CancellationToken onCanceledRequested(OnTokenCanceledListener p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                CancellationToken token = cancellationTokenSource.getToken();
                Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
                return token;
            }
        }) : this.fusedLocationProviderClient.getLastLocation();
        Intrinsics.checkNotNull(currentLocation);
        currentLocation.addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.utils.LocationHelper$getCurrentLocation$2$1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task<Location> task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (task.getException() != null) {
                    Timber.Companion companion = Timber.INSTANCE;
                    Exception exception = task.getException();
                    Intrinsics.checkNotNull(exception);
                    companion.d("Location not found with error: " + exception.getMessage(), new Object[0]);
                    CancellableContinuation<LatLng> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(ResultKt.createFailure(new CannotGetLocationException())));
                    return;
                }
                Location result = task.getResult();
                if (result == null) {
                    Timber.INSTANCE.d("Location not found with error: location is null", new Object[0]);
                    CancellableContinuation<LatLng> cancellableContinuation2 = cancellableContinuationImpl2;
                    Result.Companion companion3 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m1373constructorimpl(ResultKt.createFailure(new CannotGetLocationException())));
                    return;
                }
                Timber.INSTANCE.d("Location found: (" + result.getLatitude() + ", " + result.getLongitude() + Constants.CLOSER, new Object[0]);
                CancellableContinuation<LatLng> cancellableContinuation3 = cancellableContinuationImpl2;
                Result.Companion companion4 = Result.INSTANCE;
                cancellableContinuation3.resumeWith(Result.m1373constructorimpl(new LatLng(result.getLatitude(), result.getLongitude())));
            }
        });
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.piaggio.bike.utils.LocationHelper$getCurrentLocation$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                cancellationTokenSource.cancel();
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object getCurrentCountryCode(Continuation<? super String> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        CurrentLocationRequest currentLocationRequestBuild = new CurrentLocationRequest.Builder().setPriority(100).setMaxUpdateAgeMillis(15000L).build();
        Intrinsics.checkNotNullExpressionValue(currentLocationRequestBuild, "build(...)");
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        Task<Location> currentLocation = this.sosObserverManager.getIsAppForegrounded() ? this.fusedLocationProviderClient.getCurrentLocation(currentLocationRequestBuild, new CancellationToken() { // from class: com.piaggio.bike.utils.LocationHelper$getCurrentCountryCode$2$token$1
            @Override // com.google.android.gms.tasks.CancellationToken
            public boolean isCancellationRequested() {
                return false;
            }

            @Override // com.google.android.gms.tasks.CancellationToken
            public CancellationToken onCanceledRequested(OnTokenCanceledListener p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                CancellationToken token = cancellationTokenSource.getToken();
                Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
                return token;
            }
        }) : this.fusedLocationProviderClient.getLastLocation();
        Intrinsics.checkNotNull(currentLocation);
        currentLocation.addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.utils.LocationHelper$getCurrentCountryCode$2$1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task<Location> task) throws IOException {
                Address address;
                Intrinsics.checkNotNullParameter(task, "task");
                if (task.getException() != null) {
                    Timber.Companion companion = Timber.INSTANCE;
                    Exception exception = task.getException();
                    Intrinsics.checkNotNull(exception);
                    companion.d("Location not found with error: " + exception.getMessage(), new Object[0]);
                    CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1373constructorimpl(ResultKt.createFailure(new CannotGetLocationException())));
                    return;
                }
                Location result = task.getResult();
                if (result == null) {
                    Timber.INSTANCE.d("Location not found with error: location is null", new Object[0]);
                    CancellableContinuation<String> cancellableContinuation2 = cancellableContinuationImpl2;
                    Result.Companion companion3 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m1373constructorimpl(ResultKt.createFailure(new CannotGetLocationException())));
                    return;
                }
                Timber.INSTANCE.d("Location found: (" + result.getLatitude() + ", " + result.getLongitude() + Constants.CLOSER, new Object[0]);
                CancellableContinuation<String> cancellableContinuation3 = cancellableContinuationImpl2;
                List<Address> fromLocation = new Geocoder(this.getContext()).getFromLocation(result.getLatitude(), result.getLongitude(), 1);
                String countryCode = (fromLocation == null || (address = (Address) CollectionsKt.firstOrNull((List) fromLocation)) == null) ? null : address.getCountryCode();
                Result.Companion companion4 = Result.INSTANCE;
                cancellableContinuation3.resumeWith(Result.m1373constructorimpl(countryCode));
            }
        });
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.piaggio.bike.utils.LocationHelper$getCurrentCountryCode$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                cancellationTokenSource.cancel();
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
