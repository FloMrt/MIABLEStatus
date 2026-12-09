package com.google.android.gms.internal.auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfy {
    private static final zzfy zza = new zzfy();
    private final ConcurrentMap<Class<?>, zzgb<?>> zzc = new ConcurrentHashMap();
    private final zzgc zzb = new zzfi();

    private zzfy() {
    }

    public static zzfy zza() {
        return zza;
    }

    public final <T> zzgb<T> zzb(Class<T> cls) {
        zzev.zzf(cls, "messageType");
        zzgb<T> zzgbVar = (zzgb) this.zzc.get(cls);
        if (zzgbVar != null) {
            return zzgbVar;
        }
        zzgb<T> zzgbVarZza = this.zzb.zza(cls);
        zzev.zzf(cls, "messageType");
        zzev.zzf(zzgbVarZza, "schema");
        zzgb<T> zzgbVar2 = (zzgb) this.zzc.putIfAbsent(cls, zzgbVarZza);
        return zzgbVar2 == null ? zzgbVarZza : zzgbVar2;
    }
}
