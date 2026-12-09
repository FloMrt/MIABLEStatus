package com.google.firebase.sessions.settings;

import android.util.Log;
import com.here.posclient.analytics.TrackerEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.joda.time.DateTimeConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RemoteSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", i = {0, 0, 0, 1, 1, 2}, l = {125, 128, TrackerEvent.PositioningOfflineOutdoor, 133, 134, 136}, m = "invokeSuspend", n = {"sessionSamplingRate", "sessionTimeoutSeconds", "cacheDuration", "sessionSamplingRate", "cacheDuration", "cacheDuration"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
final class RemoteSettings$updateSettings$2$1 extends SuspendLambda implements Function2<JSONObject, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RemoteSettings this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, Continuation<? super RemoteSettings$updateSettings$2$1> continuation) {
        super(2, continuation);
        this.this$0 = remoteSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.this$0, continuation);
        remoteSettings$updateSettings$2$1.L$0 = obj;
        return remoteSettings$updateSettings$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(JSONObject jSONObject, Continuation<? super Unit> continuation) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x011e A[PHI: r0 r1
      0x011e: PHI (r0v9 kotlin.jvm.internal.Ref$ObjectRef) = 
      (r0v5 kotlin.jvm.internal.Ref$ObjectRef)
      (r0v5 kotlin.jvm.internal.Ref$ObjectRef)
      (r0v11 kotlin.jvm.internal.Ref$ObjectRef)
     binds: [B:44:0x00fc, B:46:0x011a, B:10:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r1v11 kotlin.jvm.internal.Ref$ObjectRef) = 
      (r1v6 kotlin.jvm.internal.Ref$ObjectRef)
      (r1v6 kotlin.jvm.internal.Ref$ObjectRef)
      (r1v15 kotlin.jvm.internal.Ref$ObjectRef)
     binds: [B:44:0x00fc, B:46:0x011a, B:10:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:53:0x0143 A[PHI: r0
      0x0143: PHI (r0v12 kotlin.jvm.internal.Ref$ObjectRef) = 
      (r0v9 kotlin.jvm.internal.Ref$ObjectRef)
      (r0v9 kotlin.jvm.internal.Ref$ObjectRef)
      (r0v16 kotlin.jvm.internal.Ref$ObjectRef)
     binds: [B:49:0x0122, B:51:0x0140, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0149  */
    /* JADX WARN: Code duplicated, block: B:59:0x016b  */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:64:0x018b  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0165, code lost:
    
        if (r13.updateSessionCacheDuration(r0, r12) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a9, code lost:
    
        if (r12.this$0.getSettingsCache().updateSessionCacheUpdatedTime(kotlin.coroutines.jvm.internal.Boxing.boxLong(java.lang.System.currentTimeMillis()), r12) == r4) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Double] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws JSONException {
        Ref.ObjectRef objectRef;
        Boolean bool;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        Integer num;
        SettingsCache settingsCache;
        Integer num2;
        Double d;
        SettingsCache settingsCache2;
        Double d2;
        Integer num3;
        Unit unit;
        SettingsCache settingsCache3;
        Integer numBoxInt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = (JSONObject) this.L$0;
                Log.d(RemoteSettings.TAG, "Fetched settings: " + jSONObject);
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                if (jSONObject.has("app_quality")) {
                    Object obj2 = jSONObject.get("app_quality");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    try {
                        bool = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            if (jSONObject2.has("sampling_rate")) {
                                objectRef6.element = (Double) jSONObject2.get("sampling_rate");
                            }
                            if (jSONObject2.has("session_timeout_seconds")) {
                                objectRef.element = (Integer) jSONObject2.get("session_timeout_seconds");
                            }
                            if (jSONObject2.has("cache_duration")) {
                                objectRef7.element = (Integer) jSONObject2.get("cache_duration");
                            }
                        } catch (JSONException e) {
                            e = e;
                            Log.e(RemoteSettings.TAG, "Error parsing the configs remotely fetched: ", e);
                        }
                    } catch (JSONException e2) {
                        e = e2;
                        bool = null;
                    }
                    break;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    RemoteSettings remoteSettings = this.this$0;
                    bool.booleanValue();
                    SettingsCache settingsCache4 = remoteSettings.getSettingsCache();
                    this.L$0 = objectRef6;
                    this.L$1 = objectRef;
                    this.L$2 = objectRef7;
                    this.label = 1;
                    if (settingsCache4.updateSettingsEnabled(bool, this) != coroutine_suspended) {
                        objectRef4 = objectRef6;
                        objectRef5 = objectRef;
                        objectRef3 = objectRef7;
                        objectRef = objectRef5;
                        objectRef2 = objectRef4;
                        num = (Integer) objectRef.element;
                        if (num != null) {
                            RemoteSettings remoteSettings2 = this.this$0;
                            num.intValue();
                            settingsCache = remoteSettings2.getSettingsCache();
                            num2 = (Integer) objectRef.element;
                            this.L$0 = objectRef2;
                            this.L$1 = objectRef3;
                            this.L$2 = null;
                            this.label = 2;
                            if (settingsCache.updateSessionRestartTimeout(num2, this) != coroutine_suspended) {
                                d = (Double) objectRef2.element;
                                if (d != null) {
                                    RemoteSettings remoteSettings3 = this.this$0;
                                    d.doubleValue();
                                    settingsCache2 = remoteSettings3.getSettingsCache();
                                    d2 = (Double) objectRef2.element;
                                    this.L$0 = objectRef3;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 3;
                                    if (settingsCache2.updateSamplingRate(d2, this) != coroutine_suspended) {
                                        num3 = (Integer) objectRef3.element;
                                        if (num3 != null) {
                                            unit = null;
                                            if (unit != null) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 6;
                                            } else {
                                                settingsCache3 = this.this$0.getSettingsCache();
                                                numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 5;
                                                if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                                    this.L$0 = null;
                                                    this.L$1 = null;
                                                    this.L$2 = null;
                                                    this.label = 6;
                                                }
                                            }
                                        } else {
                                            RemoteSettings remoteSettings4 = this.this$0;
                                            num3.intValue();
                                            SettingsCache settingsCache5 = remoteSettings4.getSettingsCache();
                                            Integer num4 = (Integer) objectRef3.element;
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 4;
                                        }
                                    }
                                } else {
                                    num3 = (Integer) objectRef3.element;
                                    if (num3 != null) {
                                        unit = null;
                                        if (unit != null) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        } else {
                                            settingsCache3 = this.this$0.getSettingsCache();
                                            numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 5;
                                            if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 6;
                                            }
                                        }
                                    } else {
                                        RemoteSettings remoteSettings5 = this.this$0;
                                        num3.intValue();
                                        SettingsCache settingsCache6 = remoteSettings5.getSettingsCache();
                                        Integer num5 = (Integer) objectRef3.element;
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 4;
                                    }
                                }
                            }
                        } else {
                            d = (Double) objectRef2.element;
                            if (d != null) {
                                RemoteSettings remoteSettings6 = this.this$0;
                                d.doubleValue();
                                settingsCache2 = remoteSettings6.getSettingsCache();
                                d2 = (Double) objectRef2.element;
                                this.L$0 = objectRef3;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 3;
                                if (settingsCache2.updateSamplingRate(d2, this) != coroutine_suspended) {
                                    num3 = (Integer) objectRef3.element;
                                    if (num3 != null) {
                                        unit = null;
                                        if (unit != null) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        } else {
                                            settingsCache3 = this.this$0.getSettingsCache();
                                            numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 5;
                                            if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 6;
                                            }
                                        }
                                    } else {
                                        RemoteSettings remoteSettings7 = this.this$0;
                                        num3.intValue();
                                        SettingsCache settingsCache7 = remoteSettings7.getSettingsCache();
                                        Integer num6 = (Integer) objectRef3.element;
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 4;
                                    }
                                }
                            } else {
                                num3 = (Integer) objectRef3.element;
                                if (num3 != null) {
                                    unit = null;
                                    if (unit != null) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    } else {
                                        settingsCache3 = this.this$0.getSettingsCache();
                                        numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        }
                                    }
                                } else {
                                    RemoteSettings remoteSettings8 = this.this$0;
                                    num3.intValue();
                                    SettingsCache settingsCache8 = remoteSettings8.getSettingsCache();
                                    Integer num7 = (Integer) objectRef3.element;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 4;
                                }
                            }
                        }
                    }
                    break;
                } else {
                    objectRef2 = objectRef6;
                    objectRef3 = objectRef7;
                    num = (Integer) objectRef.element;
                    if (num != null) {
                        RemoteSettings remoteSettings9 = this.this$0;
                        num.intValue();
                        settingsCache = remoteSettings9.getSettingsCache();
                        num2 = (Integer) objectRef.element;
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef3;
                        this.L$2 = null;
                        this.label = 2;
                        if (settingsCache.updateSessionRestartTimeout(num2, this) != coroutine_suspended) {
                            d = (Double) objectRef2.element;
                            if (d != null) {
                                RemoteSettings remoteSettings10 = this.this$0;
                                d.doubleValue();
                                settingsCache2 = remoteSettings10.getSettingsCache();
                                d2 = (Double) objectRef2.element;
                                this.L$0 = objectRef3;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 3;
                                if (settingsCache2.updateSamplingRate(d2, this) != coroutine_suspended) {
                                    num3 = (Integer) objectRef3.element;
                                    if (num3 != null) {
                                        unit = null;
                                        if (unit != null) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        } else {
                                            settingsCache3 = this.this$0.getSettingsCache();
                                            numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 5;
                                            if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 6;
                                            }
                                        }
                                    } else {
                                        RemoteSettings remoteSettings11 = this.this$0;
                                        num3.intValue();
                                        SettingsCache settingsCache9 = remoteSettings11.getSettingsCache();
                                        Integer num8 = (Integer) objectRef3.element;
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 4;
                                    }
                                }
                            } else {
                                num3 = (Integer) objectRef3.element;
                                if (num3 != null) {
                                    unit = null;
                                    if (unit != null) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    } else {
                                        settingsCache3 = this.this$0.getSettingsCache();
                                        numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        }
                                    }
                                } else {
                                    RemoteSettings remoteSettings12 = this.this$0;
                                    num3.intValue();
                                    SettingsCache settingsCache10 = remoteSettings12.getSettingsCache();
                                    Integer num9 = (Integer) objectRef3.element;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 4;
                                }
                            }
                        }
                    } else {
                        d = (Double) objectRef2.element;
                        if (d != null) {
                            RemoteSettings remoteSettings13 = this.this$0;
                            d.doubleValue();
                            settingsCache2 = remoteSettings13.getSettingsCache();
                            d2 = (Double) objectRef2.element;
                            this.L$0 = objectRef3;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 3;
                            if (settingsCache2.updateSamplingRate(d2, this) != coroutine_suspended) {
                                num3 = (Integer) objectRef3.element;
                                if (num3 != null) {
                                    unit = null;
                                    if (unit != null) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    } else {
                                        settingsCache3 = this.this$0.getSettingsCache();
                                        numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        }
                                    }
                                } else {
                                    RemoteSettings remoteSettings14 = this.this$0;
                                    num3.intValue();
                                    SettingsCache settingsCache11 = remoteSettings14.getSettingsCache();
                                    Integer num10 = (Integer) objectRef3.element;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 4;
                                }
                            }
                        } else {
                            num3 = (Integer) objectRef3.element;
                            if (num3 != null) {
                                unit = null;
                                if (unit != null) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                } else {
                                    settingsCache3 = this.this$0.getSettingsCache();
                                    numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    }
                                }
                            } else {
                                RemoteSettings remoteSettings15 = this.this$0;
                                num3.intValue();
                                SettingsCache settingsCache12 = remoteSettings15.getSettingsCache();
                                Integer num11 = (Integer) objectRef3.element;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 4;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                objectRef3 = (Ref.ObjectRef) this.L$2;
                objectRef5 = (Ref.ObjectRef) this.L$1;
                objectRef4 = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef5;
                objectRef2 = objectRef4;
                num = (Integer) objectRef.element;
                if (num != null) {
                    RemoteSettings remoteSettings16 = this.this$0;
                    num.intValue();
                    settingsCache = remoteSettings16.getSettingsCache();
                    num2 = (Integer) objectRef.element;
                    this.L$0 = objectRef2;
                    this.L$1 = objectRef3;
                    this.L$2 = null;
                    this.label = 2;
                    if (settingsCache.updateSessionRestartTimeout(num2, this) != coroutine_suspended) {
                        d = (Double) objectRef2.element;
                        if (d != null) {
                            RemoteSettings remoteSettings17 = this.this$0;
                            d.doubleValue();
                            settingsCache2 = remoteSettings17.getSettingsCache();
                            d2 = (Double) objectRef2.element;
                            this.L$0 = objectRef3;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 3;
                            if (settingsCache2.updateSamplingRate(d2, this) != coroutine_suspended) {
                                num3 = (Integer) objectRef3.element;
                                if (num3 != null) {
                                    unit = null;
                                    if (unit != null) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    } else {
                                        settingsCache3 = this.this$0.getSettingsCache();
                                        numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        }
                                    }
                                } else {
                                    RemoteSettings remoteSettings18 = this.this$0;
                                    num3.intValue();
                                    SettingsCache settingsCache13 = remoteSettings18.getSettingsCache();
                                    Integer num12 = (Integer) objectRef3.element;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 4;
                                }
                            }
                        } else {
                            num3 = (Integer) objectRef3.element;
                            if (num3 != null) {
                                unit = null;
                                if (unit != null) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                } else {
                                    settingsCache3 = this.this$0.getSettingsCache();
                                    numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    }
                                }
                            } else {
                                RemoteSettings remoteSettings19 = this.this$0;
                                num3.intValue();
                                SettingsCache settingsCache14 = remoteSettings19.getSettingsCache();
                                Integer num13 = (Integer) objectRef3.element;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 4;
                            }
                        }
                    }
                    break;
                } else {
                    d = (Double) objectRef2.element;
                    if (d != null) {
                        RemoteSettings remoteSettings110 = this.this$0;
                        d.doubleValue();
                        settingsCache2 = remoteSettings110.getSettingsCache();
                        d2 = (Double) objectRef2.element;
                        this.L$0 = objectRef3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (settingsCache2.updateSamplingRate(d2, this) != coroutine_suspended) {
                            num3 = (Integer) objectRef3.element;
                            if (num3 != null) {
                                unit = null;
                                if (unit != null) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                } else {
                                    settingsCache3 = this.this$0.getSettingsCache();
                                    numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    }
                                }
                            } else {
                                RemoteSettings remoteSettings111 = this.this$0;
                                num3.intValue();
                                SettingsCache settingsCache15 = remoteSettings111.getSettingsCache();
                                Integer num14 = (Integer) objectRef3.element;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 4;
                            }
                        }
                    } else {
                        num3 = (Integer) objectRef3.element;
                        if (num3 != null) {
                            unit = null;
                            if (unit != null) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            } else {
                                settingsCache3 = this.this$0.getSettingsCache();
                                numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                }
                            }
                        } else {
                            RemoteSettings remoteSettings112 = this.this$0;
                            num3.intValue();
                            SettingsCache settingsCache16 = remoteSettings112.getSettingsCache();
                            Integer num15 = (Integer) objectRef3.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 4;
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                objectRef3 = (Ref.ObjectRef) this.L$1;
                objectRef2 = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                d = (Double) objectRef2.element;
                if (d != null) {
                    RemoteSettings remoteSettings113 = this.this$0;
                    d.doubleValue();
                    settingsCache2 = remoteSettings113.getSettingsCache();
                    d2 = (Double) objectRef2.element;
                    this.L$0 = objectRef3;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    if (settingsCache2.updateSamplingRate(d2, this) != coroutine_suspended) {
                        num3 = (Integer) objectRef3.element;
                        if (num3 != null) {
                            unit = null;
                            if (unit != null) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            } else {
                                settingsCache3 = this.this$0.getSettingsCache();
                                numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                }
                            }
                        } else {
                            RemoteSettings remoteSettings114 = this.this$0;
                            num3.intValue();
                            SettingsCache settingsCache17 = remoteSettings114.getSettingsCache();
                            Integer num16 = (Integer) objectRef3.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 4;
                        }
                    }
                    break;
                } else {
                    num3 = (Integer) objectRef3.element;
                    if (num3 != null) {
                        unit = null;
                        if (unit != null) {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                        } else {
                            settingsCache3 = this.this$0.getSettingsCache();
                            numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            }
                        }
                    } else {
                        RemoteSettings remoteSettings115 = this.this$0;
                        num3.intValue();
                        SettingsCache settingsCache18 = remoteSettings115.getSettingsCache();
                        Integer num17 = (Integer) objectRef3.element;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                    }
                    break;
                }
                return coroutine_suspended;
            case 3:
                objectRef3 = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                num3 = (Integer) objectRef3.element;
                if (num3 != null) {
                    RemoteSettings remoteSettings116 = this.this$0;
                    num3.intValue();
                    SettingsCache settingsCache19 = remoteSettings116.getSettingsCache();
                    Integer num18 = (Integer) objectRef3.element;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    break;
                } else {
                    unit = null;
                    if (unit != null) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                    } else {
                        settingsCache3 = this.this$0.getSettingsCache();
                        numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 5;
                        if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 4:
                ResultKt.throwOnFailure(obj);
                unit = Unit.INSTANCE;
                if (unit != null) {
                    settingsCache3 = this.this$0.getSettingsCache();
                    numBoxInt = Boxing.boxInt(DateTimeConstants.SECONDS_PER_DAY);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 5;
                    if (settingsCache3.updateSessionCacheDuration(numBoxInt, this) != coroutine_suspended) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                    }
                    break;
                } else {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 6;
                    break;
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 6;
                break;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
