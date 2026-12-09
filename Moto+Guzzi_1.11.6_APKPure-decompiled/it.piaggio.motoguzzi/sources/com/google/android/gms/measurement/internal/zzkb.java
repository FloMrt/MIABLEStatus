package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
final class zzkb implements Runnable {
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdd zza;
    private final /* synthetic */ zziz zzb;

    zzkb(zziz zzizVar, com.google.android.gms.internal.measurement.zzdd zzddVar) {
        this.zza = zzddVar;
        this.zzb = zzizVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        zzml zzmlVarZzp = this.zzb.zzp();
        if (zzmlVarZzp.zzk().zzn().zzj()) {
            if (!zzmlVarZzp.zzk().zza(zzmlVarZzp.zzb().currentTimeMillis()) && zzmlVarZzp.zzk().zzl.zza() != 0) {
                lValueOf = Long.valueOf(zzmlVarZzp.zzk().zzl.zza());
            }
            if (lValueOf != null) {
                this.zzb.zzu.zzt().zza(this.zza, lValueOf.longValue());
            }
            try {
                this.zza.zza(null);
            } catch (RemoteException e) {
                this.zzb.zzu.zzj().zzg().zza("getSessionId failed with exception", e);
                return;
            }
        }
        zzmlVarZzp.zzj().zzv().zza("Analytics storage consent denied; will not get session id");
        lValueOf = null;
        if (lValueOf != null) {
            this.zzb.zzu.zzt().zza(this.zza, lValueOf.longValue());
        } else {
            this.zza.zza(null);
        }
    }
}
