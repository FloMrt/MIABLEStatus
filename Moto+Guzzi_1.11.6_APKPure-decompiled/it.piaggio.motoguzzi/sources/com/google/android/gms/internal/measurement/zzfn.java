package com.google.android.gms.internal.measurement;

import com.here.posclient.PositionEstimate;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfn {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zza extends zzjk<zza, C0031zza> implements zzks {
        private static final zza zzc;
        private static volatile zzld<zza> zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzk = "";
        private String zzl = "";

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.zzfn$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class C0031zza extends zzjk.zza<zza, C0031zza> implements zzks {
            private C0031zza() {
                super(zza.zzc);
            }

            /* synthetic */ C0031zza(zzfm zzfmVar) {
                this();
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zza();
                case 2:
                    return new C0031zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zza> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zza.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zza zzaVar = new zza();
            zzc = zzaVar;
            zzjk.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzb extends zzjk<zzb, zza> implements zzks {
        private static final zzb zzc;
        private static volatile zzld<zzb> zzd;
        private int zze;
        private boolean zzf;
        private boolean zzg;
        private boolean zzh;
        private boolean zzi;
        private boolean zzj;
        private boolean zzk;
        private boolean zzl;

        public static zza zza() {
            return zzc.zzbz();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzb, zza> implements zzks {
            public final zza zza(boolean z) {
                zzaj();
                ((zzb) this.zza).zza(z);
                return this;
            }

            public final zza zzb(boolean z) {
                zzaj();
                ((zzb) this.zza).zzb(z);
                return this;
            }

            public final zza zzc(boolean z) {
                zzaj();
                ((zzb) this.zza).zzc(z);
                return this;
            }

            public final zza zzd(boolean z) {
                zzaj();
                ((zzb) this.zza).zzd(z);
                return this;
            }

            public final zza zze(boolean z) {
                zzaj();
                ((zzb) this.zza).zze(z);
                return this;
            }

            public final zza zzf(boolean z) {
                zzaj();
                ((zzb) this.zza).zzf(z);
                return this;
            }

            public final zza zzg(boolean z) {
                zzaj();
                ((zzb) this.zza).zzg(z);
                return this;
            }

            private zza() {
                super(zzb.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public static zzb zzc() {
            return zzc;
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzb> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzb.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzc = zzbVar;
            zzjk.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zze |= 32;
            this.zzk = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(boolean z) {
            this.zze |= 16;
            this.zzj = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(boolean z) {
            this.zze |= 1;
            this.zzf = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(boolean z) {
            this.zze |= 64;
            this.zzl = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(boolean z) {
            this.zze |= 2;
            this.zzg = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(boolean z) {
            this.zze |= 4;
            this.zzh = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(boolean z) {
            this.zze |= 8;
            this.zzi = z;
        }

        public final boolean zzd() {
            return this.zzk;
        }

        public final boolean zze() {
            return this.zzj;
        }

        public final boolean zzf() {
            return this.zzf;
        }

        public final boolean zzg() {
            return this.zzl;
        }

        public final boolean zzh() {
            return this.zzg;
        }

        public final boolean zzi() {
            return this.zzh;
        }

        public final boolean zzj() {
            return this.zzi;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzc extends zzjk<zzc, zza> implements zzks {
        private static final zzc zzc;
        private static volatile zzld<zzc> zzd;
        private int zze;
        private int zzf;
        private zzl zzg;
        private zzl zzh;
        private boolean zzi;

        public final int zza() {
            return this.zzf;
        }

        public static zza zzb() {
            return zzc.zzbz();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzc, zza> implements zzks {
            public final zza zza(int i) {
                zzaj();
                ((zzc) this.zza).zza(i);
                return this;
            }

            public final zza zza(zzl.zza zzaVar) {
                zzaj();
                ((zzc) this.zza).zza((zzl) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zza(boolean z) {
                zzaj();
                ((zzc) this.zza).zza(z);
                return this;
            }

            public final zza zza(zzl zzlVar) {
                zzaj();
                ((zzc) this.zza).zzb(zzlVar);
                return this;
            }

            private zza() {
                super(zzc.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public final zzl zzd() {
            zzl zzlVar = this.zzg;
            return zzlVar == null ? zzl.zzg() : zzlVar;
        }

        public final zzl zze() {
            zzl zzlVar = this.zzh;
            return zzlVar == null ? zzl.zzg() : zzlVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzc> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzc.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzc = zzcVar;
            zzjk.zza((Class<zzc>) zzc.class, zzcVar);
        }

        private zzc() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(int i) {
            this.zze |= 1;
            this.zzf = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzl zzlVar) {
            zzlVar.getClass();
            this.zzg = zzlVar;
            this.zze |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zze |= 8;
            this.zzi = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(zzl zzlVar) {
            zzlVar.getClass();
            this.zzh = zzlVar;
            this.zze |= 4;
        }

        public final boolean zzf() {
            return this.zzi;
        }

        public final boolean zzg() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzh() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzi() {
            return (this.zze & 4) != 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzd extends zzjk<zzd, zza> implements zzks {
        private static final zzd zzc;
        private static volatile zzld<zzd> zzd;
        private int zze;
        private int zzf;
        private long zzg;

        public final int zza() {
            return this.zzf;
        }

        public final long zzb() {
            return this.zzg;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzd, zza> implements zzks {
            public final zza zza(long j) {
                zzaj();
                ((zzd) this.zza).zza(j);
                return this;
            }

            public final zza zza(int i) {
                zzaj();
                ((zzd) this.zza).zza(i);
                return this;
            }

            private zza() {
                super(zzd.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public static zza zzc() {
            return zzc.zzbz();
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzd> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzd.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzc = zzdVar;
            zzjk.zza((Class<zzd>) zzd.class, zzdVar);
        }

        private zzd() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(long j) {
            this.zze |= 2;
            this.zzg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(int i) {
            this.zze |= 1;
            this.zzf = i;
        }

        public final boolean zze() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzf() {
            return (this.zze & 1) != 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zze extends zzjk<zze, zza> implements zzks {
        private static final zze zzc;
        private static volatile zzld<zze> zzd;
        private int zze;
        private zzjq<zzg> zzf = zzce();
        private String zzg = "";
        private long zzh;
        private long zzi;
        private int zzj;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zze, zza> implements zzks {
            public final int zza() {
                return ((zze) this.zza).zzb();
            }

            public final long zzb() {
                return ((zze) this.zza).zzc();
            }

            public final long zzc() {
                return ((zze) this.zza).zzd();
            }

            public final zza zza(Iterable<? extends zzg> iterable) {
                zzaj();
                ((zze) this.zza).zza(iterable);
                return this;
            }

            public final zza zza(zzg.zza zzaVar) {
                zzaj();
                ((zze) this.zza).zza((zzg) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zza(zzg zzgVar) {
                zzaj();
                ((zze) this.zza).zza(zzgVar);
                return this;
            }

            public final zza zzd() {
                zzaj();
                ((zze) this.zza).zzl();
                return this;
            }

            public final zza zza(int i) {
                zzaj();
                ((zze) this.zza).zzb(i);
                return this;
            }

            public final zza zza(String str) {
                zzaj();
                ((zze) this.zza).zza(str);
                return this;
            }

            public final zza zza(int i, zzg.zza zzaVar) {
                zzaj();
                ((zze) this.zza).zza(i, (zzg) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zza(int i, zzg zzgVar) {
                zzaj();
                ((zze) this.zza).zza(i, zzgVar);
                return this;
            }

            public final zza zza(long j) {
                zzaj();
                ((zze) this.zza).zza(j);
                return this;
            }

            public final zza zzb(long j) {
                zzaj();
                ((zze) this.zza).zzb(j);
                return this;
            }

            public final zzg zzb(int i) {
                return ((zze) this.zza).zza(i);
            }

            public final String zze() {
                return ((zze) this.zza).zzg();
            }

            public final List<zzg> zzf() {
                return Collections.unmodifiableList(((zze) this.zza).zzh());
            }

            private zza() {
                super(zze.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }

            public final boolean zzg() {
                return ((zze) this.zza).zzk();
            }
        }

        public final int zza() {
            return this.zzj;
        }

        public final int zzb() {
            return this.zzf.size();
        }

        public final long zzc() {
            return this.zzi;
        }

        public final long zzd() {
            return this.zzh;
        }

        public static zza zze() {
            return zzc.zzbz();
        }

        public final zzg zza(int i) {
            return this.zzf.get(i);
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", zzg.class, "zzg", "zzh", "zzi", "zzj"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zze> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zze.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final String zzg() {
            return this.zzg;
        }

        public final List<zzg> zzh() {
            return this.zzf;
        }

        static {
            zze zzeVar = new zze();
            zzc = zzeVar;
            zzjk.zza((Class<zze>) zze.class, zzeVar);
        }

        private zze() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<? extends zzg> iterable) {
            zzm();
            zzho.zza(iterable, this.zzf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzg zzgVar) {
            zzgVar.getClass();
            zzm();
            this.zzf.add(zzgVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzl() {
            this.zzf = zzce();
        }

        private final void zzm() {
            zzjq<zzg> zzjqVar = this.zzf;
            if (zzjqVar.zzc()) {
                return;
            }
            this.zzf = zzjk.zza(zzjqVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            zzm();
            this.zzf.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zze |= 1;
            this.zzg = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(int i, zzg zzgVar) {
            zzgVar.getClass();
            zzm();
            this.zzf.set(i, zzgVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(long j) {
            this.zze |= 4;
            this.zzi = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(long j) {
            this.zze |= 2;
            this.zzh = j;
        }

        public final boolean zzi() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzk() {
            return (this.zze & 2) != 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzf extends zzjk<zzf, zza> implements zzks {
        private static final zzf zzc;
        private static volatile zzld<zzf> zzd;
        private int zze;
        private String zzf = "";
        private long zzg;

        public static zza zza() {
            return zzc.zzbz();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzf, zza> implements zzks {
            public final zza zza(long j) {
                zzaj();
                ((zzf) this.zza).zza(j);
                return this;
            }

            public final zza zza(String str) {
                zzaj();
                ((zzf) this.zza).zza(str);
                return this;
            }

            private zza() {
                super(zzf.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzf> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzf.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzc = zzfVar;
            zzjk.zza((Class<zzf>) zzf.class, zzfVar);
        }

        private zzf() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(long j) {
            this.zze |= 2;
            this.zzg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zze |= 1;
            this.zzf = str;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzg extends zzjk<zzg, zza> implements zzks {
        private static final zzg zzc;
        private static volatile zzld<zzg> zzd;
        private int zze;
        private long zzh;
        private float zzi;
        private double zzj;
        private String zzf = "";
        private String zzg = "";
        private zzjq<zzg> zzk = zzce();

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzg, zza> implements zzks {
            public final int zza() {
                return ((zzg) this.zza).zzc();
            }

            public final zza zza(Iterable<? extends zzg> iterable) {
                zzaj();
                ((zzg) this.zza).zza(iterable);
                return this;
            }

            public final zza zza(zza zzaVar) {
                zzaj();
                ((zzg) this.zza).zze((zzg) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zzb() {
                zzaj();
                ((zzg) this.zza).zzo();
                return this;
            }

            public final zza zzc() {
                zzaj();
                ((zzg) this.zza).zzp();
                return this;
            }

            public final zza zzd() {
                zzaj();
                ((zzg) this.zza).zzq();
                return this;
            }

            public final zza zze() {
                zzaj();
                ((zzg) this.zza).zzr();
                return this;
            }

            public final zza zza(double d) {
                zzaj();
                ((zzg) this.zza).zza(d);
                return this;
            }

            public final zza zza(long j) {
                zzaj();
                ((zzg) this.zza).zza(j);
                return this;
            }

            public final zza zza(String str) {
                zzaj();
                ((zzg) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                zzaj();
                ((zzg) this.zza).zzb(str);
                return this;
            }

            public final String zzf() {
                return ((zzg) this.zza).zzg();
            }

            public final String zzg() {
                return ((zzg) this.zza).zzh();
            }

            private zza() {
                super(zzg.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public final double zza() {
            return this.zzj;
        }

        public final float zzb() {
            return this.zzi;
        }

        public final int zzc() {
            return this.zzk.size();
        }

        public final long zzd() {
            return this.zzh;
        }

        public static zza zze() {
            return zzc.zzbz();
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzg.class});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzg> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzg.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final String zzg() {
            return this.zzf;
        }

        public final String zzh() {
            return this.zzg;
        }

        public final List<zzg> zzi() {
            return this.zzk;
        }

        static {
            zzg zzgVar = new zzg();
            zzc = zzgVar;
            zzjk.zza((Class<zzg>) zzg.class, zzgVar);
        }

        private zzg() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<? extends zzg> iterable) {
            zzs();
            zzho.zza(iterable, this.zzk);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(zzg zzgVar) {
            zzgVar.getClass();
            zzs();
            this.zzk.add(zzgVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzo() {
            this.zze &= -17;
            this.zzj = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzp() {
            this.zze &= -5;
            this.zzh = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzq() {
            this.zzk = zzce();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzr() {
            this.zze &= -3;
            this.zzg = zzc.zzg;
        }

        private final void zzs() {
            zzjq<zzg> zzjqVar = this.zzk;
            if (zzjqVar.zzc()) {
                return;
            }
            this.zzk = zzjk.zza(zzjqVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(double d) {
            this.zze |= 16;
            this.zzj = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(long j) {
            this.zze |= 4;
            this.zzh = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zze |= 1;
            this.zzf = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zze |= 2;
            this.zzg = str;
        }

        public final boolean zzj() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzk() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzl() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzm() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzn() {
            return (this.zze & 2) != 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzh extends zzjk<zzh, zza> implements zzks {
        private static final zzh zzc;
        private static volatile zzld<zzh> zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";
        private zza zzh;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzh, zza> implements zzks {
            private zza() {
                super(zzh.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzh> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzh.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzh zzhVar = new zzh();
            zzc = zzhVar;
            zzjk.zza((Class<zzh>) zzh.class, zzhVar);
        }

        private zzh() {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzi extends zzjk<zzi, zza> implements zzks {
        private static final zzi zzc;
        private static volatile zzld<zzi> zzd;
        private int zze;
        private zzjq<zzj> zzf = zzce();
        private String zzg = "";
        private String zzh = "";
        private int zzi;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzi, zza> implements zzks {
            public final int zza() {
                return ((zzi) this.zza).zza();
            }

            public final zza zza(zzj.zza zzaVar) {
                zzaj();
                ((zzi) this.zza).zza((zzj) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zza(String str) {
                zzaj();
                ((zzi) this.zza).zza(str);
                return this;
            }

            public final zzj zza(int i) {
                return ((zzi) this.zza).zza(0);
            }

            private zza() {
                super(zzi.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public final int zza() {
            return this.zzf.size();
        }

        public static zza zzb() {
            return zzc.zzbz();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public enum zzb implements zzjm {
            SDK(0),
            SGTM(1);

            private final int zzd;

            @Override // com.google.android.gms.internal.measurement.zzjm
            public final int zza() {
                return this.zzd;
            }

            public static zzb zza(int i) {
                if (i == 0) {
                    return SDK;
                }
                if (i != 1) {
                    return null;
                }
                return SGTM;
            }

            public static zzjp zzb() {
                return zzfq.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + Typography.greater;
            }

            zzb(int i) {
                this.zzd = i;
            }
        }

        public final zzj zza(int i) {
            return this.zzf.get(0);
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", zzj.class, "zzg", "zzh", "zzi", zzb.zzb()});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzi> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzi.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final String zzd() {
            return this.zzh;
        }

        public final List<zzj> zze() {
            return this.zzf;
        }

        static {
            zzi zziVar = new zzi();
            zzc = zziVar;
            zzjk.zza((Class<zzi>) zzi.class, zziVar);
        }

        private zzi() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzj zzjVar) {
            zzjVar.getClass();
            zzjq<zzj> zzjqVar = this.zzf;
            if (!zzjqVar.zzc()) {
                this.zzf = zzjk.zza(zzjqVar);
            }
            this.zzf.add(zzjVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zze |= 2;
            this.zzh = str;
        }

        public final boolean zzf() {
            return (this.zze & 2) != 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzj extends zzjk<zzj, zza> implements zzks {
        private static final zzj zzc;
        private static volatile zzld<zzj> zzd;
        private long zzab;
        private int zzac;
        private boolean zzaf;
        private int zzai;
        private int zzaj;
        private int zzak;
        private long zzam;
        private long zzan;
        private int zzaq;
        private zzk zzas;
        private long zzau;
        private long zzav;
        private int zzay;
        private boolean zzaz;
        private boolean zzbb;
        private zzh zzbc;
        private long zzbg;
        private boolean zzbh;
        private boolean zzbj;
        private int zzbl;
        private zzb zzbn;
        private int zzbo;
        private int zze;
        private int zzf;
        private int zzg;
        private long zzj;
        private long zzk;
        private long zzl;
        private long zzm;
        private long zzn;
        private int zzs;
        private long zzw;
        private long zzx;
        private boolean zzz;
        private zzjq<zze> zzh = zzce();
        private zzjq<zzn> zzi = zzce();
        private String zzo = "";
        private String zzp = "";
        private String zzq = "";
        private String zzr = "";
        private String zzt = "";
        private String zzu = "";
        private String zzv = "";
        private String zzy = "";
        private String zzaa = "";
        private String zzad = "";
        private String zzae = "";
        private zzjq<zzc> zzag = zzce();
        private String zzah = "";
        private String zzal = "";
        private String zzao = "";
        private String zzap = "";
        private String zzar = "";
        private zzjo zzat = zzcc();
        private String zzaw = "";
        private String zzax = "";
        private String zzba = "";
        private String zzbd = "";
        private zzjq<String> zzbe = zzjk.zzce();
        private String zzbf = "";
        private String zzbi = "";
        private String zzbk = "";
        private String zzbm = "";

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzj, zza> implements zzks {
            public final int zza() {
                return ((zzj) this.zza).zza();
            }

            public final int zzb() {
                return ((zzj) this.zza).zzb();
            }

            public final int zzc() {
                return ((zzj) this.zza).zze();
            }

            public final int zzd() {
                return ((zzj) this.zza).zzi();
            }

            public final long zze() {
                return ((zzj) this.zza).zzm();
            }

            public final long zzf() {
                return ((zzj) this.zza).zzq();
            }

            public final zze zza(int i) {
                return ((zzj) this.zza).zza(i);
            }

            public final zza zza(Iterable<? extends zzc> iterable) {
                zzaj();
                ((zzj) this.zza).zza(iterable);
                return this;
            }

            public final zza zzb(Iterable<? extends zze> iterable) {
                zzaj();
                ((zzj) this.zza).zzb(iterable);
                return this;
            }

            public final zza zzc(Iterable<? extends Integer> iterable) {
                zzaj();
                ((zzj) this.zza).zzc(iterable);
                return this;
            }

            public final zza zzd(Iterable<String> iterable) {
                zzaj();
                ((zzj) this.zza).zzd(iterable);
                return this;
            }

            public final zza zze(Iterable<? extends zzn> iterable) {
                zzaj();
                ((zzj) this.zza).zze(iterable);
                return this;
            }

            public final zza zza(zze.zza zzaVar) {
                zzaj();
                ((zzj) this.zza).zza((zze) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zza(zzn.zza zzaVar) {
                zzaj();
                ((zzj) this.zza).zza((zzn) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zza(zzn zznVar) {
                zzaj();
                ((zzj) this.zza).zza(zznVar);
                return this;
            }

            public final zza zzg() {
                zzaj();
                ((zzj) this.zza).zzck();
                return this;
            }

            public final zza zzh() {
                zzaj();
                ((zzj) this.zza).zzcl();
                return this;
            }

            public final zza zzi() {
                zzaj();
                ((zzj) this.zza).zzcm();
                return this;
            }

            public final zza zzj() {
                zzaj();
                ((zzj) this.zza).zzcn();
                return this;
            }

            public final zza zzk() {
                zzaj();
                ((zzj) this.zza).zzco();
                return this;
            }

            public final zza zzl() {
                zzaj();
                ((zzj) this.zza).zzcp();
                return this;
            }

            public final zza zzm() {
                zzaj();
                ((zzj) this.zza).zzcq();
                return this;
            }

            public final zza zzn() {
                zzaj();
                ((zzj) this.zza).zzcr();
                return this;
            }

            public final zza zzo() {
                zzaj();
                ((zzj) this.zza).zzcs();
                return this;
            }

            public final zza zzp() {
                zzaj();
                ((zzj) this.zza).zzct();
                return this;
            }

            public final zza zzq() {
                zzaj();
                ((zzj) this.zza).zzcu();
                return this;
            }

            public final zza zzr() {
                zzaj();
                ((zzj) this.zza).zzcv();
                return this;
            }

            public final zza zzb(int i) {
                zzaj();
                ((zzj) this.zza).zzd(i);
                return this;
            }

            public final zza zzc(int i) {
                zzaj();
                ((zzj) this.zza).zze(i);
                return this;
            }

            public final zza zzd(int i) {
                zzaj();
                ((zzj) this.zza).zzf(i);
                return this;
            }

            public final zza zza(String str) {
                zzaj();
                ((zzj) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                zzaj();
                ((zzj) this.zza).zzb(str);
                return this;
            }

            public final zza zzc(String str) {
                zzaj();
                ((zzj) this.zza).zzc(str);
                return this;
            }

            public final zza zzd(String str) {
                zzaj();
                ((zzj) this.zza).zzd(str);
                return this;
            }

            public final zza zze(String str) {
                zzaj();
                ((zzj) this.zza).zze(str);
                return this;
            }

            public final zza zze(int i) {
                zzaj();
                ((zzj) this.zza).zzg(i);
                return this;
            }

            public final zza zza(zzb zzbVar) {
                zzaj();
                ((zzj) this.zza).zza(zzbVar);
                return this;
            }

            public final zza zzf(int i) {
                zzaj();
                ((zzj) this.zza).zzh(i);
                return this;
            }

            public final zza zza(long j) {
                zzaj();
                ((zzj) this.zza).zza(j);
                return this;
            }

            public final zza zzb(long j) {
                zzaj();
                ((zzj) this.zza).zzb(j);
                return this;
            }

            public final zza zzf(String str) {
                zzaj();
                ((zzj) this.zza).zzf(str);
                return this;
            }

            public final zza zzg(String str) {
                zzaj();
                ((zzj) this.zza).zzg(str);
                return this;
            }

            public final zza zzh(String str) {
                zzaj();
                ((zzj) this.zza).zzh(str);
                return this;
            }

            public final zza zzg(int i) {
                zzaj();
                ((zzj) this.zza).zzi(i);
                return this;
            }

            public final zza zzc(long j) {
                zzaj();
                ((zzj) this.zza).zzc(j);
                return this;
            }

            public final zza zzi(String str) {
                zzaj();
                ((zzj) this.zza).zzi(str);
                return this;
            }

            public final zza zzj(String str) {
                zzaj();
                ((zzj) this.zza).zzj((String) null);
                return this;
            }

            public final zza zzd(long j) {
                zzaj();
                ((zzj) this.zza).zzd(j);
                return this;
            }

            public final zza zza(boolean z) {
                zzaj();
                ((zzj) this.zza).zza(z);
                return this;
            }

            public final zza zze(long j) {
                zzaj();
                ((zzj) this.zza).zze(j);
                return this;
            }

            public final zza zzk(String str) {
                zzaj();
                ((zzj) this.zza).zzk(str);
                return this;
            }

            public final zza zza(int i, zze.zza zzaVar) {
                zzaj();
                ((zzj) this.zza).zza(i, (zze) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zza(int i, zze zzeVar) {
                zzaj();
                ((zzj) this.zza).zza(i, zzeVar);
                return this;
            }

            public final zza zzl(String str) {
                zzaj();
                ((zzj) this.zza).zzl(str);
                return this;
            }

            public final zza zzm(String str) {
                zzaj();
                ((zzj) this.zza).zzm(str);
                return this;
            }

            public final zza zzf(long j) {
                zzaj();
                ((zzj) this.zza).zzf(j);
                return this;
            }

            public final zza zzn(String str) {
                zzaj();
                ((zzj) this.zza).zzn(str);
                return this;
            }

            public final zza zzb(boolean z) {
                zzaj();
                ((zzj) this.zza).zzb(z);
                return this;
            }

            public final zza zzc(boolean z) {
                zzaj();
                ((zzj) this.zza).zzc(z);
                return this;
            }

            public final zza zzo(String str) {
                zzaj();
                ((zzj) this.zza).zzo(str);
                return this;
            }

            public final zza zzp(String str) {
                zzaj();
                ((zzj) this.zza).zzp(str);
                return this;
            }

            public final zza zza(zzk.zza zzaVar) {
                zzaj();
                ((zzj) this.zza).zza((zzk) ((zzjk) zzaVar.zzag()));
                return this;
            }

            public final zza zzg(long j) {
                zzaj();
                ((zzj) this.zza).zzg(j);
                return this;
            }

            public final zza zzh(long j) {
                zzaj();
                ((zzj) this.zza).zzh(j);
                return this;
            }

            public final zza zzh(int i) {
                zzaj();
                ((zzj) this.zza).zzj(1);
                return this;
            }

            public final zza zzq(String str) {
                zzaj();
                ((zzj) this.zza).zzq(str);
                return this;
            }

            public final zza zzi(int i) {
                zzaj();
                ((zzj) this.zza).zzk(i);
                return this;
            }

            public final zza zzd(boolean z) {
                zzaj();
                ((zzj) this.zza).zzd(z);
                return this;
            }

            public final zza zzr(String str) {
                zzaj();
                ((zzj) this.zza).zzr(str);
                return this;
            }

            public final zza zzi(long j) {
                zzaj();
                ((zzj) this.zza).zzi(j);
                return this;
            }

            public final zza zzj(long j) {
                zzaj();
                ((zzj) this.zza).zzj(j);
                return this;
            }

            public final zza zzj(int i) {
                zzaj();
                ((zzj) this.zza).zzl(i);
                return this;
            }

            public final zza zzk(long j) {
                zzaj();
                ((zzj) this.zza).zzk(j);
                return this;
            }

            public final zza zzl(long j) {
                zzaj();
                ((zzj) this.zza).zzl(j);
                return this;
            }

            public final zza zza(int i, zzn zznVar) {
                zzaj();
                ((zzj) this.zza).zza(i, zznVar);
                return this;
            }

            public final zza zzs(String str) {
                zzaj();
                ((zzj) this.zza).zzs(str);
                return this;
            }

            public final zzn zzk(int i) {
                return ((zzj) this.zza).zzb(i);
            }

            public final String zzs() {
                return ((zzj) this.zza).zzy();
            }

            public final String zzt() {
                return ((zzj) this.zza).zzz();
            }

            public final String zzu() {
                return ((zzj) this.zza).zzac();
            }

            public final String zzv() {
                return ((zzj) this.zza).zzae();
            }

            public final String zzw() {
                return ((zzj) this.zza).h_();
            }

            public final String zzx() {
                return ((zzj) this.zza).zzak();
            }

            public final String zzy() {
                return ((zzj) this.zza).zzam();
            }

            public final List<zze> zzz() {
                return Collections.unmodifiableList(((zzj) this.zza).zzaq());
            }

            public final List<zzn> zzaa() {
                return Collections.unmodifiableList(((zzj) this.zza).zzar());
            }

            private zza() {
                super(zzj.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }

            public final boolean zzab() {
                return ((zzj) this.zza).zzat();
            }

            public final boolean zzac() {
                return ((zzj) this.zza).zzau();
            }
        }

        public final int zza() {
            return this.zzbl;
        }

        public final int zzb() {
            return this.zzai;
        }

        public final int zzc() {
            return this.zzac;
        }

        public final int zzd() {
            return this.zzbo;
        }

        public final int zze() {
            return this.zzh.size();
        }

        public final int zzf() {
            return this.zzg;
        }

        public final int zzg() {
            return this.zzaq;
        }

        public final int zzh() {
            return this.zzs;
        }

        public final int zzi() {
            return this.zzi.size();
        }

        public final long zzj() {
            return this.zzam;
        }

        public final long zzk() {
            return this.zzab;
        }

        public final long zzl() {
            return this.zzau;
        }

        public final long zzm() {
            return this.zzl;
        }

        public final long zzn() {
            return this.zzw;
        }

        public final long zzo() {
            return this.zzn;
        }

        public final long zzp() {
            return this.zzm;
        }

        public final long zzq() {
            return this.zzk;
        }

        public final long zzr() {
            return this.zzbg;
        }

        public final long zzs() {
            return this.zzj;
        }

        public final long zzt() {
            return this.zzx;
        }

        public final zzb zzu() {
            zzb zzbVar = this.zzbn;
            return zzbVar == null ? zzb.zzc() : zzbVar;
        }

        public final zze zza(int i) {
            return this.zzh.get(i);
        }

        public static zza zzv() {
            return zzc.zzbz();
        }

        public final zzn zzb(int i) {
            return this.zzi.get(i);
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            zzfm zzfmVar = null;
            switch (zzfm.zza[i - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001=\u0000\u0002\u0001M=\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7", new Object[]{"zze", "zzf", "zzg", "zzh", zze.class, "zzi", zzn.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzm", "zzaf", "zzag", zzc.class, "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax", "zzay", zzfp.zzb(), "zzaz", "zzba", "zzbb", "zzbc", "zzbd", "zzbe", "zzbf", "zzbg", "zzbh", "zzbi", "zzbj", "zzbk", "zzbl", "zzbm", "zzbn", "zzbo"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzj> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzj.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final String zzx() {
            return this.zzar;
        }

        public final String zzy() {
            return this.zzu;
        }

        public final String zzz() {
            return this.zzaa;
        }

        public final String zzaa() {
            return this.zzt;
        }

        public final String zzab() {
            return this.zzv;
        }

        public final String zzac() {
            return this.zzbi;
        }

        public final String zzad() {
            return this.zzax;
        }

        public final String zzae() {
            return this.zzbk;
        }

        public final String zzaf() {
            return this.zzq;
        }

        public final String zzag() {
            return this.zzao;
        }

        public final String zzah() {
            return this.zzah;
        }

        public final String h_() {
            return this.zzae;
        }

        public final String zzaj() {
            return this.zzad;
        }

        public final String zzak() {
            return this.zzp;
        }

        public final String zzal() {
            return this.zzo;
        }

        public final String zzam() {
            return this.zzy;
        }

        public final String zzan() {
            return this.zzbd;
        }

        public final String zzao() {
            return this.zzr;
        }

        public final List<zzc> zzap() {
            return this.zzag;
        }

        public final List<zze> zzaq() {
            return this.zzh;
        }

        public final List<zzn> zzar() {
            return this.zzi;
        }

        static {
            zzj zzjVar = new zzj();
            zzc = zzjVar;
            zzjk.zza((Class<zzj>) zzj.class, zzjVar);
        }

        private zzj() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<? extends zzc> iterable) {
            zzjq<zzc> zzjqVar = this.zzag;
            if (!zzjqVar.zzc()) {
                this.zzag = zzjk.zza(zzjqVar);
            }
            zzho.zza(iterable, this.zzag);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(Iterable<? extends zze> iterable) {
            zzcw();
            zzho.zza(iterable, this.zzh);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(Iterable<? extends Integer> iterable) {
            zzjo zzjoVar = this.zzat;
            if (!zzjoVar.zzc()) {
                int size = zzjoVar.size();
                this.zzat = zzjoVar.zza(size == 0 ? 10 : size << 1);
            }
            zzho.zza(iterable, this.zzat);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(Iterable<String> iterable) {
            zzjq<String> zzjqVar = this.zzbe;
            if (!zzjqVar.zzc()) {
                this.zzbe = zzjk.zza(zzjqVar);
            }
            zzho.zza(iterable, this.zzbe);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(Iterable<? extends zzn> iterable) {
            zzcx();
            zzho.zza(iterable, this.zzi);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zze zzeVar) {
            zzeVar.getClass();
            zzcw();
            this.zzh.add(zzeVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzn zznVar) {
            zznVar.getClass();
            zzcx();
            this.zzi.add(zznVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzck() {
            this.zze &= -262145;
            this.zzaa = zzc.zzaa;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcl() {
            this.zzag = zzce();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcm() {
            this.zze &= -257;
            this.zzq = zzc.zzq;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcn() {
            this.zze &= Integer.MAX_VALUE;
            this.zzao = zzc.zzao;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzco() {
            this.zzh = zzce();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcp() {
            this.zze &= -2097153;
            this.zzad = zzc.zzad;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcq() {
            this.zze &= -131073;
            this.zzz = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcr() {
            this.zze &= -33;
            this.zzn = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcs() {
            this.zze &= -17;
            this.zzm = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzct() {
            this.zze &= -65537;
            this.zzy = zzc.zzy;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcu() {
            this.zzf &= -8193;
            this.zzbd = zzc.zzbd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzcv() {
            this.zze &= -268435457;
            this.zzal = zzc.zzal;
        }

        private final void zzcw() {
            zzjq<zze> zzjqVar = this.zzh;
            if (zzjqVar.zzc()) {
                return;
            }
            this.zzh = zzjk.zza(zzjqVar);
        }

        private final void zzcx() {
            zzjq<zzn> zzjqVar = this.zzi;
            if (zzjqVar.zzc()) {
                return;
            }
            this.zzi = zzjk.zza(zzjqVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(int i) {
            zzcw();
            this.zzh.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(int i) {
            zzcx();
            this.zzi.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(int i) {
            this.zzf |= 1048576;
            this.zzbl = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzf |= 4;
            this.zzar = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zze |= 4096;
            this.zzu = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(String str) {
            str.getClass();
            this.zze |= 262144;
            this.zzaa = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(String str) {
            str.getClass();
            this.zze |= 2048;
            this.zzt = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(String str) {
            str.getClass();
            this.zze |= 8192;
            this.zzv = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(int i) {
            this.zze |= PositionEstimate.Value.GNSS_TIME;
            this.zzai = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzb zzbVar) {
            zzbVar.getClass();
            this.zzbn = zzbVar;
            this.zzf |= 4194304;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzh(int i) {
            this.zze |= 1048576;
            this.zzac = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(long j) {
            this.zzf |= 32;
            this.zzav = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(long j) {
            this.zze |= PositionEstimate.Value.CELL_NETWORK_TYPE;
            this.zzam = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(String str) {
            str.getClass();
            this.zzf |= 131072;
            this.zzbi = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(String str) {
            str.getClass();
            this.zzf |= 128;
            this.zzax = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzh(String str) {
            str.getClass();
            this.zzf |= 524288;
            this.zzbk = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzi(int i) {
            this.zzf |= 8388608;
            this.zzbo = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(long j) {
            this.zze |= 524288;
            this.zzab = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzi(String str) {
            str.getClass();
            this.zze |= 256;
            this.zzq = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzj(String str) {
            str.getClass();
            this.zze |= Integer.MIN_VALUE;
            this.zzao = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(long j) {
            this.zzf |= 16;
            this.zzau = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzf |= 65536;
            this.zzbh = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(long j) {
            this.zze |= 8;
            this.zzl = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzk(String str) {
            str.getClass();
            this.zzf |= 16384;
            this.zzbf = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(int i, zze zzeVar) {
            zzeVar.getClass();
            zzcw();
            this.zzh.set(i, zzeVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzl(String str) {
            str.getClass();
            this.zze |= 16777216;
            this.zzah = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzm(String str) {
            str.getClass();
            this.zze |= 4194304;
            this.zzae = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(long j) {
            this.zze |= 16384;
            this.zzw = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzn(String str) {
            str.getClass();
            this.zze |= 2097152;
            this.zzad = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(boolean z) {
            this.zzf |= 262144;
            this.zzbj = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(boolean z) {
            this.zze |= 131072;
            this.zzz = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzo(String str) {
            str.getClass();
            this.zze |= 128;
            this.zzp = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzp(String str) {
            str.getClass();
            this.zze |= 64;
            this.zzo = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzk zzkVar) {
            zzkVar.getClass();
            this.zzas = zzkVar;
            this.zzf |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(long j) {
            this.zze |= 32;
            this.zzn = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzh(long j) {
            this.zze |= 16;
            this.zzm = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzj(int i) {
            this.zze |= 1;
            this.zzg = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzq(String str) {
            str.getClass();
            this.zze |= 65536;
            this.zzy = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzk(int i) {
            this.zzf |= 2;
            this.zzaq = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(boolean z) {
            this.zze |= 8388608;
            this.zzaf = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzr(String str) {
            str.getClass();
            this.zzf |= 8192;
            this.zzbd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzi(long j) {
            this.zze |= 4;
            this.zzk = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzj(long j) {
            this.zzf |= 32768;
            this.zzbg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzl(int i) {
            this.zze |= 1024;
            this.zzs = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzk(long j) {
            this.zze |= 2;
            this.zzj = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzl(long j) {
            this.zze |= 32768;
            this.zzx = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(int i, zzn zznVar) {
            zznVar.getClass();
            zzcx();
            this.zzi.set(i, zznVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzs(String str) {
            str.getClass();
            this.zze |= 512;
            this.zzr = str;
        }

        public final boolean zzas() {
            return this.zzbh;
        }

        public final boolean zzat() {
            return this.zzbj;
        }

        public final boolean zzau() {
            return this.zzz;
        }

        public final boolean zzav() {
            return this.zzaf;
        }

        public final boolean zzaw() {
            return (this.zze & PositionEstimate.Value.GNSS_TIME) != 0;
        }

        public final boolean zzax() {
            return (this.zzf & 4194304) != 0;
        }

        public final boolean zzay() {
            return (this.zze & 1048576) != 0;
        }

        public final boolean zzaz() {
            return (this.zze & PositionEstimate.Value.CELL_NETWORK_TYPE) != 0;
        }

        public final boolean zzba() {
            return (this.zzf & 131072) != 0;
        }

        public final boolean zzbb() {
            return (this.zzf & 128) != 0;
        }

        public final boolean zzbc() {
            return (this.zzf & 524288) != 0;
        }

        public final boolean zzbd() {
            return (this.zzf & 8388608) != 0;
        }

        public final boolean zzbe() {
            return (this.zze & 524288) != 0;
        }

        public final boolean zzbf() {
            return (this.zzf & 16) != 0;
        }

        public final boolean zzbg() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzbh() {
            return (this.zze & 16384) != 0;
        }

        public final boolean zzbi() {
            return (this.zzf & 262144) != 0;
        }

        public final boolean zzbj() {
            return (this.zze & 131072) != 0;
        }

        public final boolean zzbk() {
            return (this.zze & 32) != 0;
        }

        public final boolean zzbl() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzbm() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzbn() {
            return (this.zzf & 2) != 0;
        }

        public final boolean zzbo() {
            return (this.zze & 8388608) != 0;
        }

        public final boolean zzbp() {
            return (this.zzf & 8192) != 0;
        }

        public final boolean zzbq() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzbr() {
            return (this.zzf & 32768) != 0;
        }

        public final boolean zzbs() {
            return (this.zze & 1024) != 0;
        }

        public final boolean zzbt() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzbu() {
            return (this.zze & 32768) != 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzk extends zzjk<zzk, zza> implements zzks {
        private static final zzk zzc;
        private static volatile zzld<zzk> zzd;
        private int zze;
        private int zzf = 1;
        private zzjq<zzf> zzg = zzce();

        public static zza zza() {
            return zzc.zzbz();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzk, zza> implements zzks {
            public final zza zza(zzf.zza zzaVar) {
                zzaj();
                ((zzk) this.zza).zza((zzf) ((zzjk) zzaVar.zzag()));
                return this;
            }

            private zza() {
                super(zzk.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public enum zzb implements zzjm {
            RADS(1),
            PROVISIONING(2);

            private final int zzd;

            @Override // com.google.android.gms.internal.measurement.zzjm
            public final int zza() {
                return this.zzd;
            }

            public static zzb zza(int i) {
                if (i == 1) {
                    return RADS;
                }
                if (i != 2) {
                    return null;
                }
                return PROVISIONING;
            }

            public static zzjp zzb() {
                return zzfr.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + Typography.greater;
            }

            zzb(int i) {
                this.zzd = i;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", zzf.class});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzk> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzk.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzk zzkVar = new zzk();
            zzc = zzkVar;
            zzjk.zza((Class<zzk>) zzk.class, zzkVar);
        }

        private zzk() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzf zzfVar) {
            zzfVar.getClass();
            zzjq<zzf> zzjqVar = this.zzg;
            if (!zzjqVar.zzc()) {
                this.zzg = zzjk.zza(zzjqVar);
            }
            this.zzg.add(zzfVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzl extends zzjk<zzl, zza> implements zzks {
        private static final zzl zzc;
        private static volatile zzld<zzl> zzd;
        private zzjr zze = zzcd();
        private zzjr zzf = zzcd();
        private zzjq<zzd> zzg = zzce();
        private zzjq<zzm> zzh = zzce();

        public final int zza() {
            return this.zzg.size();
        }

        public final int zzb() {
            return this.zzf.size();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzl, zza> implements zzks {
            public final zza zza(Iterable<? extends zzd> iterable) {
                zzaj();
                ((zzl) this.zza).zza(iterable);
                return this;
            }

            public final zza zzb(Iterable<? extends Long> iterable) {
                zzaj();
                ((zzl) this.zza).zzb(iterable);
                return this;
            }

            public final zza zzc(Iterable<? extends zzm> iterable) {
                zzaj();
                ((zzl) this.zza).zzc(iterable);
                return this;
            }

            public final zza zzd(Iterable<? extends Long> iterable) {
                zzaj();
                ((zzl) this.zza).zzd(iterable);
                return this;
            }

            public final zza zza() {
                zzaj();
                ((zzl) this.zza).zzl();
                return this;
            }

            public final zza zzb() {
                zzaj();
                ((zzl) this.zza).zzm();
                return this;
            }

            public final zza zzc() {
                zzaj();
                ((zzl) this.zza).zzn();
                return this;
            }

            public final zza zzd() {
                zzaj();
                ((zzl) this.zza).zzo();
                return this;
            }

            private zza() {
                super(zzl.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public final int zzc() {
            return this.zzh.size();
        }

        public final int zzd() {
            return this.zze.size();
        }

        public static zza zze() {
            return zzc.zzbz();
        }

        public static zzl zzg() {
            return zzc;
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzl();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", zzd.class, "zzh", zzm.class});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzl> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzl.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final List<zzd> zzh() {
            return this.zzg;
        }

        public final List<Long> zzi() {
            return this.zzf;
        }

        public final List<zzm> zzj() {
            return this.zzh;
        }

        public final List<Long> zzk() {
            return this.zze;
        }

        static {
            zzl zzlVar = new zzl();
            zzc = zzlVar;
            zzjk.zza((Class<zzl>) zzl.class, zzlVar);
        }

        private zzl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<? extends zzd> iterable) {
            zzjq<zzd> zzjqVar = this.zzg;
            if (!zzjqVar.zzc()) {
                this.zzg = zzjk.zza(zzjqVar);
            }
            zzho.zza(iterable, this.zzg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(Iterable<? extends Long> iterable) {
            zzjr zzjrVar = this.zzf;
            if (!zzjrVar.zzc()) {
                this.zzf = zzjk.zza(zzjrVar);
            }
            zzho.zza(iterable, this.zzf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(Iterable<? extends zzm> iterable) {
            zzjq<zzm> zzjqVar = this.zzh;
            if (!zzjqVar.zzc()) {
                this.zzh = zzjk.zza(zzjqVar);
            }
            zzho.zza(iterable, this.zzh);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(Iterable<? extends Long> iterable) {
            zzjr zzjrVar = this.zze;
            if (!zzjrVar.zzc()) {
                this.zze = zzjk.zza(zzjrVar);
            }
            zzho.zza(iterable, this.zze);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzl() {
            this.zzg = zzce();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzm() {
            this.zzf = zzcd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzn() {
            this.zzh = zzce();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzo() {
            this.zze = zzcd();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzm extends zzjk<zzm, zza> implements zzks {
        private static final zzm zzc;
        private static volatile zzld<zzm> zzd;
        private int zze;
        private int zzf;
        private zzjr zzg = zzcd();

        public final int zza() {
            return this.zzg.size();
        }

        public final int zzb() {
            return this.zzf;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzm, zza> implements zzks {
            public final zza zza(Iterable<? extends Long> iterable) {
                zzaj();
                ((zzm) this.zza).zza(iterable);
                return this;
            }

            public final zza zza(int i) {
                zzaj();
                ((zzm) this.zza).zzb(i);
                return this;
            }

            private zza() {
                super(zzm.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public final long zza(int i) {
            return this.zzg.zzb(i);
        }

        public static zza zzc() {
            return zzc.zzbz();
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzm();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzm> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzm.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final List<Long> zze() {
            return this.zzg;
        }

        static {
            zzm zzmVar = new zzm();
            zzc = zzmVar;
            zzjk.zza((Class<zzm>) zzm.class, zzmVar);
        }

        private zzm() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<? extends Long> iterable) {
            zzjr zzjrVar = this.zzg;
            if (!zzjrVar.zzc()) {
                this.zzg = zzjk.zza(zzjrVar);
            }
            zzho.zza(iterable, this.zzg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zze |= 1;
            this.zzf = i;
        }

        public final boolean zzf() {
            return (this.zze & 1) != 0;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
    public static final class zzn extends zzjk<zzn, zza> implements zzks {
        private static final zzn zzc;
        private static volatile zzld<zzn> zzd;
        private int zze;
        private long zzf;
        private String zzg = "";
        private String zzh = "";
        private long zzi;
        private float zzj;
        private double zzk;

        public final double zza() {
            return this.zzk;
        }

        public final float zzb() {
            return this.zzj;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.1 */
        public static final class zza extends zzjk.zza<zzn, zza> implements zzks {
            public final zza zza() {
                zzaj();
                ((zzn) this.zza).zzn();
                return this;
            }

            public final zza zzb() {
                zzaj();
                ((zzn) this.zza).zzo();
                return this;
            }

            public final zza zzc() {
                zzaj();
                ((zzn) this.zza).zzp();
                return this;
            }

            public final zza zza(double d) {
                zzaj();
                ((zzn) this.zza).zza(d);
                return this;
            }

            public final zza zza(long j) {
                zzaj();
                ((zzn) this.zza).zza(j);
                return this;
            }

            public final zza zza(String str) {
                zzaj();
                ((zzn) this.zza).zza(str);
                return this;
            }

            public final zza zzb(long j) {
                zzaj();
                ((zzn) this.zza).zzb(j);
                return this;
            }

            public final zza zzb(String str) {
                zzaj();
                ((zzn) this.zza).zzb(str);
                return this;
            }

            private zza() {
                super(zzn.zzc);
            }

            /* synthetic */ zza(zzfm zzfmVar) {
                this();
            }
        }

        public final long zzc() {
            return this.zzi;
        }

        public final long zzd() {
            return this.zzf;
        }

        public static zza zze() {
            return zzc.zzbz();
        }

        @Override // com.google.android.gms.internal.measurement.zzjk
        protected final Object zza(int i, Object obj, Object obj2) {
            zzld zzcVar;
            int i2 = zzfm.zza[i - 1];
            zzfm zzfmVar = null;
            switch (i2) {
                case 1:
                    return new zzn();
                case 2:
                    return new zza(zzfmVar);
                case 3:
                    return zza(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzc;
                case 5:
                    zzld<zzn> zzldVar = zzd;
                    if (zzldVar != null) {
                        return zzldVar;
                    }
                    synchronized (zzn.class) {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzjk.zzc(zzc);
                            zzd = zzcVar;
                        }
                        break;
                    }
                    return zzcVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final String zzg() {
            return this.zzg;
        }

        public final String zzh() {
            return this.zzh;
        }

        static {
            zzn zznVar = new zzn();
            zzc = zznVar;
            zzjk.zza((Class<zzn>) zzn.class, zznVar);
        }

        private zzn() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzn() {
            this.zze &= -33;
            this.zzk = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzo() {
            this.zze &= -9;
            this.zzi = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzp() {
            this.zze &= -5;
            this.zzh = zzc.zzh;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(double d) {
            this.zze |= 32;
            this.zzk = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(long j) {
            this.zze |= 8;
            this.zzi = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zze |= 2;
            this.zzg = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(long j) {
            this.zze |= 1;
            this.zzf = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            str.getClass();
            this.zze |= 4;
            this.zzh = str;
        }

        public final boolean zzi() {
            return (this.zze & 32) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzk() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzl() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzm() {
            return (this.zze & 4) != 0;
        }
    }
}
