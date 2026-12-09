package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcz<T> {
    public static final /* synthetic */ int zzd = 0;

    @Nullable
    private static volatile zzcy zze = null;
    private static volatile boolean zzf = false;
    final zzcx zzb;
    final String zzc;
    private final T zzj;
    private volatile int zzk = -1;
    private volatile T zzl;
    private final boolean zzm;
    private static final Object zza = new Object();
    private static final AtomicReference<Collection<zzcz<?>>> zzg = new AtomicReference<>();
    private static final zzdb zzh = new zzdb(zzcr.zza, null);
    private static final AtomicInteger zzi = new AtomicInteger();

    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ zzcz(zzcx zzcxVar, String str, Object obj, boolean z, zzct zzctVar) {
        if (zzcxVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zzb = zzcxVar;
        this.zzc = str;
        this.zzj = obj;
        this.zzm = true;
    }

    static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context context) {
        if (zze == null) {
            Object obj = zza;
            synchronized (obj) {
                if (zze == null) {
                    synchronized (obj) {
                        zzcy zzcyVar = zze;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zzcyVar == null || zzcyVar.zza() != context) {
                            zzcg.zzd();
                            zzda.zzc();
                            zzcn.zze();
                            zze = new zzcd(context, zzdk.zza(new zzdg() { // from class: com.google.android.gms.internal.auth.zzcs
                                @Override // com.google.android.gms.internal.auth.zzdg
                                public final Object zza() {
                                    zzde zzdeVarZzc;
                                    zzde zzdeVarZzc2;
                                    Context contextCreateDeviceProtectedStorageContext = context;
                                    int i = zzcz.zzd;
                                    String str = Build.TYPE;
                                    String str2 = Build.TAGS;
                                    if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                                        return zzde.zzc();
                                    }
                                    if (zzcc.zza() && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                                        contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                                    }
                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                    try {
                                        StrictMode.allowThreadDiskWrites();
                                        try {
                                            File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                            zzdeVarZzc = file.exists() ? zzde.zzd(file) : zzde.zzc();
                                        } catch (RuntimeException e) {
                                            Log.e("HermeticFileOverrides", "no data dir", e);
                                            zzdeVarZzc = zzde.zzc();
                                        }
                                        if (zzdeVarZzc.zzb()) {
                                            File file2 = (File) zzdeVarZzc.zza();
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                                try {
                                                    HashMap map = new HashMap();
                                                    HashMap map2 = new HashMap();
                                                    while (true) {
                                                        String line = bufferedReader.readLine();
                                                        if (line == null) {
                                                            break;
                                                        }
                                                        String[] strArrSplit = line.split(" ", 3);
                                                        if (strArrSplit.length != 3) {
                                                            Log.e("HermeticFileOverrides", line.length() != 0 ? "Invalid: ".concat(line) : new String("Invalid: "));
                                                        } else {
                                                            String str3 = new String(strArrSplit[0]);
                                                            String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                            String strDecode2 = (String) map2.get(strArrSplit[2]);
                                                            if (strDecode2 == null) {
                                                                String str4 = new String(strArrSplit[2]);
                                                                strDecode2 = Uri.decode(str4);
                                                                if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                                    map2.put(str4, strDecode2);
                                                                }
                                                            }
                                                            if (!map.containsKey(str3)) {
                                                                map.put(str3, new HashMap());
                                                            }
                                                            ((Map) map.get(str3)).put(strDecode, strDecode2);
                                                        }
                                                    }
                                                    String strValueOf = String.valueOf(file2);
                                                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 7);
                                                    sb.append("Parsed ");
                                                    sb.append(strValueOf);
                                                    Log.i("HermeticFileOverrides", sb.toString());
                                                    zzco zzcoVar = new zzco(map);
                                                    bufferedReader.close();
                                                    zzdeVarZzc2 = zzde.zzd(zzcoVar);
                                                } catch (Throwable th) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                    throw th;
                                                }
                                            } catch (IOException e2) {
                                                throw new RuntimeException(e2);
                                            }
                                        } else {
                                            zzdeVarZzc2 = zzde.zzc();
                                        }
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        return zzdeVarZzc2;
                                    } catch (Throwable th3) {
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        throw th3;
                                    }
                                }
                            }));
                            zzi.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    abstract T zza(Object obj);

    public final String zzc() {
        String str = this.zzb.zzd;
        return this.zzc;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0110 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0113 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:26:0x006f, B:25:0x0069, B:53:0x00ea, B:55:0x00fa, B:57:0x0110, B:58:0x0113, B:59:0x0117, B:41:0x00be, B:43:0x00c4, B:47:0x00da, B:49:0x00e0, B:52:0x00e8, B:46:0x00d6, B:28:0x0074, B:30:0x007a, B:32:0x0088, B:36:0x00ad, B:38:0x00b7, B:34:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:69:0x001c }] */
    public final T zzb() {
        zzck zzckVarZza;
        Object objZzb;
        T tZza;
        zzcx zzcxVar;
        zzcx zzcxVar2;
        String str;
        String strZzc;
        zzde<zzco> zzdeVarZza;
        String strZza;
        if (!this.zzm && this.zzc == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i = zzi.get();
        if (this.zzk < i) {
            synchronized (this) {
                if (this.zzk < i) {
                    zzcy zzcyVar = zze;
                    if (zzcyVar == null) {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                    zzcx zzcxVar3 = this.zzb;
                    boolean z = zzcxVar3.zzf;
                    boolean z2 = zzcxVar3.zzg;
                    String strZzc2 = zzcn.zza(zzcyVar.zza()).zzb("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                    if (strZzc2 == null || !zzcb.zzc.matcher(strZzc2).matches()) {
                        if (this.zzb.zzb == null) {
                            Context contextZza = zzcyVar.zza();
                            String str2 = this.zzb.zza;
                            zzckVarZza = zzda.zza(contextZza, null);
                        } else if (zzcp.zza(zzcyVar.zza(), this.zzb.zzb)) {
                            boolean z3 = this.zzb.zzh;
                            zzckVarZza = zzcg.zza(zzcyVar.zza().getContentResolver(), this.zzb.zzb);
                        } else {
                            zzckVarZza = null;
                        }
                        if (zzckVarZza != null && (objZzb = zzckVarZza.zzb(zzc())) != null) {
                            tZza = zza(objZzb);
                        }
                        if (tZza != null) {
                            zzcxVar = this.zzb;
                            if (zzcxVar.zze) {
                                tZza = null;
                            } else {
                                zzdd<Context, Boolean> zzddVar = zzcxVar.zzi;
                                zzcn zzcnVarZza = zzcn.zza(zzcyVar.zza());
                                zzcxVar2 = this.zzb;
                                if (zzcxVar2.zze) {
                                    str = null;
                                } else {
                                    String str3 = zzcxVar2.zzc;
                                    str = this.zzc;
                                }
                                strZzc = zzcnVarZza.zzb(str);
                                if (strZzc != null) {
                                    tZza = zza(strZzc);
                                } else {
                                    tZza = null;
                                }
                            }
                            if (tZza == null) {
                                tZza = this.zzj;
                            }
                        }
                        zzdeVarZza = zzcyVar.zzb().zza();
                        if (zzdeVarZza.zzb()) {
                            zzco zzcoVarZza = zzdeVarZza.zza();
                            zzcx zzcxVar4 = this.zzb;
                            Uri uri = zzcxVar4.zzb;
                            String str4 = zzcxVar4.zza;
                            strZza = zzcoVarZza.zza(uri, null, zzcxVar4.zzd, this.zzc);
                            if (strZza == null) {
                                tZza = this.zzj;
                            } else {
                                tZza = zza(strZza);
                            }
                        }
                        this.zzl = tZza;
                        this.zzk = i;
                    } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                        String strValueOf = String.valueOf(zzc());
                        Log.d("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
                    }
                    tZza = null;
                    if (tZza != null) {
                        zzcxVar = this.zzb;
                        if (zzcxVar.zze) {
                            zzdd<Context, Boolean> zzddVar2 = zzcxVar.zzi;
                            zzcn zzcnVarZza2 = zzcn.zza(zzcyVar.zza());
                            zzcxVar2 = this.zzb;
                            if (zzcxVar2.zze) {
                                str = null;
                            } else {
                                String str5 = zzcxVar2.zzc;
                                str = this.zzc;
                            }
                            strZzc = zzcnVarZza2.zzb(str);
                            if (strZzc != null) {
                                tZza = zza(strZzc);
                            } else {
                                tZza = null;
                            }
                        } else {
                            tZza = null;
                        }
                        if (tZza == null) {
                            tZza = this.zzj;
                        }
                    }
                    zzdeVarZza = zzcyVar.zzb().zza();
                    if (zzdeVarZza.zzb()) {
                        zzco zzcoVarZza2 = zzdeVarZza.zza();
                        zzcx zzcxVar5 = this.zzb;
                        Uri uri2 = zzcxVar5.zzb;
                        String str6 = zzcxVar5.zza;
                        strZza = zzcoVarZza2.zza(uri2, null, zzcxVar5.zzd, this.zzc);
                        if (strZza == null) {
                            tZza = this.zzj;
                        } else {
                            tZza = zza(strZza);
                        }
                    }
                    this.zzl = tZza;
                    this.zzk = i;
                }
            }
        }
        return this.zzl;
    }
}
