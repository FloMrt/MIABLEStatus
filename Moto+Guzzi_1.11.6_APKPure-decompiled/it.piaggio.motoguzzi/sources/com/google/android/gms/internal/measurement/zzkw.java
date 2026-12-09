package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
final class zzkw<T> implements zzli<T> {
    private final zzkq zza;
    private final zzmc<?, ?> zzb;
    private final boolean zzc;
    private final zziz<?> zzd;

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zza(T t) {
        zzmc<?, ?> zzmcVar = this.zzb;
        int iZzb = zzmcVar.zzb(zzmcVar.zzd(t));
        return this.zzc ? iZzb + this.zzd.zza(t).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzb(T t) {
        int iHashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    static <T> zzkw<T> zza(zzmc<?, ?> zzmcVar, zziz<?> zzizVar, zzkq zzkqVar) {
        return new zzkw<>(zzmcVar, zzizVar, zzkqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final T zza() {
        zzkq zzkqVar = this.zza;
        if (zzkqVar instanceof zzjk) {
            return (T) ((zzjk) zzkqVar).zzcb();
        }
        return (T) zzkqVar.zzcf().zzah();
    }

    private zzkw(zzmc<?, ?> zzmcVar, zziz<?> zzizVar, zzkq zzkqVar) {
        this.zzb = zzmcVar;
        this.zzc = zzizVar.zza(zzkqVar);
        this.zzd = zzizVar;
        this.zza = zzkqVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzc(T t) {
        this.zzb.zzf(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, T t2) {
        zzlk.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzlk.zza(this.zzd, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:45:0x000c->B:53:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, zzlj zzljVar, zzix zzixVar) throws IOException {
        boolean zZzt;
        zzmc<?, ?> zzmcVar = this.zzb;
        zziz<?> zzizVar = this.zzd;
        Object objZzc = zzmcVar.zzc(t);
        zzja<T> zzjaVarZzb = zzizVar.zzb(t);
        while (zzljVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzljVar.zzd();
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZza = zzizVar.zza(zzixVar, this.zza, iZzd >>> 3);
                        if (objZza != null) {
                            zzizVar.zza(zzljVar, objZza, zzixVar, zzjaVarZzb);
                        } else {
                            zZzt = zzmcVar.zza(objZzc, zzljVar);
                        }
                    } else {
                        zZzt = zzljVar.zzt();
                    }
                    if (!zZzt) {
                        zzmcVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    int iZzj = 0;
                    zzhx zzhxVarZzp = null;
                    while (zzljVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzljVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzljVar.zzj();
                            objZza2 = zzizVar.zza(zzixVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZza2 != null) {
                                zzizVar.zza(zzljVar, objZza2, zzixVar, zzjaVarZzb);
                            } else {
                                zzhxVarZzp = zzljVar.zzp();
                            }
                        } else if (!zzljVar.zzt()) {
                            break;
                        }
                    }
                    if (zzljVar.zzd() != 12) {
                        throw zzjt.zzb();
                    }
                    if (zzhxVarZzp != null) {
                        if (objZza2 != null) {
                            zzizVar.zza(zzhxVarZzp, objZza2, zzixVar, zzjaVarZzb);
                        } else {
                            zzmcVar.zza(objZzc, iZzj, zzhxVarZzp);
                        }
                    }
                }
                zZzt = true;
                if (!zZzt) {
                    zzmcVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzmcVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzmcVar.zzb(t, objZzc);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, byte[] bArr, int i, int i2, zzhw zzhwVar) throws IOException {
        int iZzc;
        zzjk zzjkVar = (zzjk) t;
        zzmf zzmfVarZzd = zzjkVar.zzb;
        if (zzmfVarZzd == zzmf.zzc()) {
            zzmfVarZzd = zzmf.zzd();
            zzjkVar.zzb = zzmfVarZzd;
        }
        zzmf zzmfVar = zzmfVarZzd;
        ((zzjk.zzb) t).zza();
        zzjk.zzd zzdVar = null;
        while (i < i2) {
            int iZzc2 = zzht.zzc(bArr, i, zzhwVar);
            int i3 = zzhwVar.zza;
            if (i3 == 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                zzhw zzhwVar2 = zzhwVar;
                int i5 = 0;
                zzhx zzhxVar = null;
                while (true) {
                    if (iZzc2 >= i4) {
                        iZzc = iZzc2;
                        break;
                    }
                    iZzc = zzht.zzc(bArr2, iZzc2, zzhwVar2);
                    int i6 = zzhwVar2.zza;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZzc2 = zzht.zza(i6, bArr2, iZzc, i4, zzhwVar2);
                        } else {
                            iZzc2 = zzht.zzc(bArr2, iZzc, zzhwVar2);
                            i5 = zzhwVar2.zza;
                            zzdVar = (zzjk.zzd) this.zzd.zza(zzhwVar2.zzd, this.zza, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (zzdVar != null) {
                                zzle.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i8 == 2) {
                                iZzc2 = zzht.zza(bArr2, iZzc, zzhwVar2);
                                zzhxVar = (zzhx) zzhwVar2.zzc;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZzc2 = zzht.zza(i6, bArr2, iZzc, i4, zzhwVar2);
                        }
                    }
                }
                if (zzhxVar != null) {
                    zzmfVar.zza((i5 << 3) | 2, zzhxVar);
                }
                i = iZzc;
                bArr = bArr2;
                i2 = i4;
                zzhwVar = zzhwVar2;
            } else if ((i3 & 7) == 2) {
                zzdVar = (zzjk.zzd) this.zzd.zza(zzhwVar.zzd, this.zza, i3 >>> 3);
                if (zzdVar != null) {
                    zzle.zza();
                    throw new NoSuchMethodError();
                }
                i = zzht.zza(i3, bArr, iZzc2, i2, zzmfVar, zzhwVar);
            } else {
                i = zzht.zza(i3, bArr, iZzc2, i2, zzhwVar);
            }
        }
        if (i != i2) {
            throw zzjt.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(T t, zzmx zzmxVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzjc zzjcVar = (zzjc) entry.getKey();
            if (zzjcVar.zzc() != zzmy.MESSAGE || zzjcVar.zze() || zzjcVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzjx) {
                zzmxVar.zza(zzjcVar.zza(), (Object) ((zzjx) entry).zza().zzb());
            } else {
                zzmxVar.zza(zzjcVar.zza(), entry.getValue());
            }
        }
        zzmc<?, ?> zzmcVar = this.zzb;
        zzmcVar.zza(zzmcVar.zzd(t), zzmxVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final boolean zzd(T t) {
        return this.zzd.zza(t).zzg();
    }
}
