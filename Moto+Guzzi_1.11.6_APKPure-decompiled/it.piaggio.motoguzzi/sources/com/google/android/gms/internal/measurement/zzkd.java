package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
final class zzkd implements zzka {
    private static <E> zzjq<E> zzc(Object obj, long j) {
        return (zzjq) zzmh.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzka
    public final <L> List<L> zza(Object obj, long j) {
        zzjq zzjqVarZzc = zzc(obj, j);
        if (zzjqVarZzc.zzc()) {
            return zzjqVarZzc;
        }
        int size = zzjqVarZzc.size();
        zzjq zzjqVarZza = zzjqVarZzc.zza(size == 0 ? 10 : size << 1);
        zzmh.zza(obj, j, zzjqVarZza);
        return zzjqVarZza;
    }

    zzkd() {
    }

    @Override // com.google.android.gms.internal.measurement.zzka
    public final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzka
    public final <E> void zza(Object obj, Object obj2, long j) {
        zzjq zzjqVarZzc = zzc(obj, j);
        zzjq zzjqVarZzc2 = zzc(obj2, j);
        int size = zzjqVarZzc.size();
        int size2 = zzjqVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzjqVarZzc.zzc()) {
                zzjqVarZzc = zzjqVarZzc.zza(size2 + size);
            }
            zzjqVarZzc.addAll(zzjqVarZzc2);
        }
        if (size > 0) {
            zzjqVarZzc2 = zzjqVarZzc;
        }
        zzmh.zza(obj, j, zzjqVarZzc2);
    }
}
