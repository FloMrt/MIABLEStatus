package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes3.dex */
public final class DynamiteModule {
    public static final int LOCAL = -1;
    public static final int NONE = 0;
    public static final int NO_SELECTION = 0;
    public static final int REMOTE = 1;
    private static Boolean zzb = null;
    private static String zzc = null;
    private static boolean zzd = false;
    private static int zze = -1;
    private static Boolean zzf;
    private static zzq zzk;
    private static zzr zzl;
    private final Context zzj;
    private static final ThreadLocal zzg = new ThreadLocal();
    private static final ThreadLocal zzh = new zzd();
    private static final VersionPolicy.IVersions zzi = new zze();
    public static final VersionPolicy PREFER_REMOTE = new zzf();
    public static final VersionPolicy PREFER_LOCAL = new zzg();
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzh();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzi();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzj();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzk();
    public static final VersionPolicy zza = new zzl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, zzp zzpVar) {
            super(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, zzp zzpVar) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface VersionPolicy {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        public interface IVersions {
            int zza(Context context, String str);

            int zzb(Context context, String str, boolean z) throws LoadingException;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
        public static class SelectionResult {
            public int localVersion = 0;
            public int remoteVersion = 0;
            public int selection = 0;
        }

        SelectionResult selectModule(Context context, String str, IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzj = context;
    }

    public static int getLocalVersion(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + Constants.QUOTES);
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    public static int getRemoteVersion(Context context, String str) {
        return zza(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x023c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0242  */
    /* JADX WARN: Code duplicated, block: B:116:0x024b  */
    /* JADX WARN: Code duplicated, block: B:121:0x025d A[Catch: all -> 0x029e, TryCatch #5 {all -> 0x029e, blocks: (B:7:0x0050, B:11:0x0082, B:16:0x008a, B:19:0x0090, B:23:0x0099, B:97:0x01f0, B:98:0x01fb, B:100:0x01fd, B:102:0x01ff, B:103:0x0207, B:105:0x0209, B:107:0x0227, B:109:0x0234, B:119:0x0254, B:120:0x025c, B:121:0x025d, B:122:0x026f, B:123:0x0270, B:124:0x029d), top: B:145:0x0050, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0090 A[Catch: all -> 0x029e, TRY_LEAVE, TryCatch #5 {all -> 0x029e, blocks: (B:7:0x0050, B:11:0x0082, B:16:0x008a, B:19:0x0090, B:23:0x0099, B:97:0x01f0, B:98:0x01fb, B:100:0x01fd, B:102:0x01ff, B:103:0x0207, B:105:0x0209, B:107:0x0227, B:109:0x0234, B:119:0x0254, B:120:0x025c, B:121:0x025d, B:122:0x026f, B:123:0x0270, B:124:0x029d), top: B:145:0x0050, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a4 A[Catch: all -> 0x01ec, TryCatch #4 {, blocks: (B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb), top: B:144:0x009e, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TRY_ENTER, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d1 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TRY_ENTER, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0152 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0171 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0178 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0180 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x018f A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x019a A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01aa A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01bf A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01c8 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01d1 A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01da A[Catch: all -> 0x01ef, LoadingException -> 0x01fc, RemoteException -> 0x01fe, TryCatch #8 {RemoteException -> 0x01fe, LoadingException -> 0x01fc, all -> 0x01ef, blocks: (B:25:0x009d, B:31:0x00a9, B:33:0x00b0, B:34:0x00cb, B:38:0x00d1, B:40:0x00d9, B:42:0x00dd, B:43:0x00e8, B:50:0x00f5, B:52:0x00fa, B:54:0x0121, B:56:0x0129, B:57:0x0130, B:58:0x0139, B:53:0x010e, B:61:0x013c, B:62:0x013d, B:63:0x0145, B:64:0x0146, B:65:0x014e, B:68:0x0151, B:69:0x0152, B:71:0x0171, B:73:0x0178, B:75:0x0180, B:81:0x01b9, B:83:0x01bf, B:85:0x01c8, B:86:0x01d0, B:76:0x018f, B:77:0x0197, B:79:0x019a, B:80:0x01aa, B:87:0x01d1, B:88:0x01d9, B:89:0x01da, B:90:0x01e2, B:95:0x01ee, B:44:0x00e9, B:48:0x00f0, B:49:0x00f4, B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb, B:35:0x00cc, B:36:0x00ce), top: B:149:0x009d, inners: #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01e3 A[Catch: all -> 0x01ec, TRY_ENTER, TryCatch #4 {, blocks: (B:26:0x009e, B:28:0x00a4, B:29:0x00a6, B:91:0x01e3, B:92:0x01eb), top: B:144:0x009e, outer: #8 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x025d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0152, please report this as an issue */
    @ResultIgnorabilityUnspecified
    public static DynamiteModule load(Context context, VersionPolicy versionPolicy, String str) throws Throwable {
        long j;
        DynamiteModule dynamiteModuleZzc;
        int i;
        Boolean bool;
        zzq zzqVarZzg;
        int iZze;
        IObjectWrapper iObjectWrapperZzh;
        Object objUnwrap;
        DynamiteModule dynamiteModule;
        zzn zznVar;
        zzr zzrVar;
        zzn zznVar2;
        boolean z;
        Boolean boolValueOf;
        IObjectWrapper iObjectWrapperZze;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        zzp zzpVar = null;
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = zzg;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn(null);
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = zzh;
        Long l = (Long) threadLocal2.get();
        long jLongValue = l.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            VersionPolicy.SelectionResult selectionResultSelectModule = versionPolicy.selectModule(context, str, zzi);
            int i2 = selectionResultSelectModule.localVersion;
            j = jLongValue;
            try {
                Log.i("DynamiteModule", "Considering local module " + str + CertificateUtil.DELIMITER + i2 + " and remote module " + str + CertificateUtil.DELIMITER + selectionResultSelectModule.remoteVersion);
                int i3 = selectionResultSelectModule.selection;
                if (i3 != 0) {
                    if (i3 != -1) {
                        if (i3 == 1 || selectionResultSelectModule.remoteVersion != 0) {
                            if (i3 == -1) {
                                dynamiteModuleZzc = zzc(applicationContext, str);
                            } else {
                                if (i3 == 1) {
                                    throw new LoadingException("VersionPolicy returned invalid code:" + i3, null);
                                }
                                try {
                                    i = selectionResultSelectModule.remoteVersion;
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            if (zzf(context)) {
                                                throw new LoadingException("Remote loading disabled", null);
                                            }
                                            bool = zzb;
                                        }
                                        if (bool != null) {
                                            throw new LoadingException("Failed to determine which loading route to use.", null);
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                            synchronized (DynamiteModule.class) {
                                                zzrVar = zzl;
                                            }
                                            if (zzrVar != null) {
                                                throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            zznVar2 = (zzn) threadLocal.get();
                                            if (zznVar2 != null || zznVar2.zza == null) {
                                                throw new LoadingException("No result cursor", null);
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = zznVar2.zza;
                                            ObjectWrapper.wrap(null);
                                            synchronized (DynamiteModule.class) {
                                                z = zze >= 2;
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            boolValueOf.getClass();
                                            if (z) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                iObjectWrapperZze = zzrVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i, ObjectWrapper.wrap(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                iObjectWrapperZze = zzrVar.zze(ObjectWrapper.wrap(applicationContext2), str, i, ObjectWrapper.wrap(cursor2));
                                            }
                                            Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze);
                                            if (context2 == null) {
                                                throw new LoadingException("Failed to get module context", zzpVar);
                                            }
                                            dynamiteModule = new DynamiteModule(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                            zzqVarZzg = zzg(context);
                                            if (zzqVarZzg != null) {
                                                throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                            }
                                            iZze = zzqVarZzg.zze();
                                            if (iZze >= 3) {
                                                zznVar = (zzn) threadLocal.get();
                                                if (zznVar != null) {
                                                    throw new LoadingException("No cached result cursor holder", null);
                                                }
                                                iObjectWrapperZzh = zzqVarZzg.zzi(ObjectWrapper.wrap(context), str, i, ObjectWrapper.wrap(zznVar.zza));
                                            } else if (iZze == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                iObjectWrapperZzh = zzqVarZzg.zzj(ObjectWrapper.wrap(context), str, i);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                iObjectWrapperZzh = zzqVarZzg.zzh(ObjectWrapper.wrap(context), str, i);
                                            }
                                            objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                                            if (objUnwrap != null) {
                                                throw new LoadingException("Failed to load remote module.", null);
                                            }
                                            dynamiteModule = new DynamiteModule((Context) objUnwrap);
                                        }
                                        dynamiteModuleZzc = dynamiteModule;
                                    } catch (RemoteException e) {
                                        throw new LoadingException("Failed to load remote module.", e, null);
                                    } catch (LoadingException e2) {
                                        throw e2;
                                    } catch (Throwable th) {
                                        CrashUtils.addDynamiteErrorToDropBox(context, th);
                                        throw new LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (LoadingException e3) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e3.getMessage());
                                    int i4 = selectionResultSelectModule.localVersion;
                                    if (i4 == 0 || versionPolicy.selectModule(context, str, new zzo(i4, 0)).selection != -1) {
                                        throw new LoadingException("Remote load failed. No local fallback found.", e3, null);
                                    }
                                    dynamiteModuleZzc = zzc(applicationContext, str);
                                }
                            }
                            if (j == 0) {
                                zzh.remove();
                            } else {
                                zzh.set(l);
                            }
                            cursor = zznVar4.zza;
                            if (cursor != null) {
                                cursor.close();
                            }
                            zzg.set(zznVar3);
                            return dynamiteModuleZzc;
                        }
                    } else if (selectionResultSelectModule.localVersion != 0) {
                        i3 = -1;
                        if (i3 == 1) {
                        }
                        if (i3 == -1) {
                            dynamiteModuleZzc = zzc(applicationContext, str);
                        } else {
                            if (i3 == 1) {
                                throw new LoadingException("VersionPolicy returned invalid code:" + i3, null);
                            }
                            i = selectionResultSelectModule.remoteVersion;
                            synchronized (DynamiteModule.class) {
                                if (zzf(context)) {
                                    throw new LoadingException("Remote loading disabled", null);
                                }
                                bool = zzb;
                                if (bool != null) {
                                    throw new LoadingException("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                    synchronized (DynamiteModule.class) {
                                        zzrVar = zzl;
                                        if (zzrVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        zznVar2 = (zzn) threadLocal.get();
                                        if (zznVar2 != null) {
                                        }
                                        throw new LoadingException("No result cursor", null);
                                    }
                                }
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i);
                                zzqVarZzg = zzg(context);
                                if (zzqVarZzg != null) {
                                    throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                }
                                iZze = zzqVarZzg.zze();
                                if (iZze >= 3) {
                                    zznVar = (zzn) threadLocal.get();
                                    if (zznVar != null) {
                                        throw new LoadingException("No cached result cursor holder", null);
                                    }
                                    iObjectWrapperZzh = zzqVarZzg.zzi(ObjectWrapper.wrap(context), str, i, ObjectWrapper.wrap(zznVar.zza));
                                } else if (iZze == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    iObjectWrapperZzh = zzqVarZzg.zzj(ObjectWrapper.wrap(context), str, i);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    iObjectWrapperZzh = zzqVarZzg.zzh(ObjectWrapper.wrap(context), str, i);
                                }
                                objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                                if (objUnwrap != null) {
                                    throw new LoadingException("Failed to load remote module.", null);
                                }
                                dynamiteModule = new DynamiteModule((Context) objUnwrap);
                                dynamiteModuleZzc = dynamiteModule;
                            }
                        }
                        if (j == 0) {
                            zzh.remove();
                        } else {
                            zzh.set(l);
                        }
                        cursor = zznVar4.zza;
                        if (cursor != null) {
                            cursor.close();
                        }
                        zzg.set(zznVar3);
                        return dynamiteModuleZzc;
                    }
                }
                throw new LoadingException("No acceptable module " + str + " found. Local version is " + selectionResultSelectModule.localVersion + " and remote version is " + selectionResultSelectModule.remoteVersion + Edm.DELIMITER, null);
            } catch (Throwable th2) {
                th = th2;
                if (j == 0) {
                    zzh.remove();
                } else {
                    zzh.set(l);
                }
                Cursor cursor3 = zznVar4.zza;
                if (cursor3 != null) {
                    cursor3.close();
                }
                zzg.set(zznVar3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j = jLongValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x014f A[Catch: all -> 0x01b2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x01b2, blocks: (B:3:0x0002, B:54:0x00c0, B:56:0x00c6, B:62:0x00e8, B:84:0x0140, B:88:0x014f, B:109:0x01aa, B:110:0x01ad, B:104:0x01a1, B:60:0x00cd, B:114:0x01b1, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:52:0x00bd, B:19:0x0044, B:38:0x0083, B:41:0x0086, B:49:0x009f, B:53:0x00bf, B:51:0x00a1), top: B:121:0x0002, inners: #0, #9 }] */
    public static int zza(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = zzb;
                Cursor cursor2 = null;
                int iZzf = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else {
                                    if (classLoader == null) {
                                        if (!zzf(context)) {
                                            return 0;
                                        }
                                        if (zzd || Boolean.TRUE.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iZzb = zzb(context, str, z, true);
                                                String str2 = zzc;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderZza = zzb.zza();
                                                    if (classLoaderZza == null) {
                                                        String str3 = zzc;
                                                        Preconditions.checkNotNull(str3);
                                                        classLoaderZza = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    }
                                                    zzd(classLoaderZza);
                                                    declaredField.set(null, classLoaderZza);
                                                    zzb = Boolean.TRUE;
                                                    return iZzb;
                                                }
                                                return iZzb;
                                            } catch (LoadingException unused) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                        CrashUtils.addDynamiteErrorToDropBox(context, th);
                                        throw th;
                                    }
                                    try {
                                        zzd(classLoader);
                                    } catch (LoadingException unused2) {
                                    }
                                    bool = Boolean.TRUE;
                                }
                                zzb = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return zzb(context, str, z, false);
                    } catch (LoadingException e2) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e2.getMessage());
                        return 0;
                    }
                }
                zzq zzqVarZzg = zzg(context);
                if (zzqVarZzg != null) {
                    try {
                        try {
                            int iZze = zzqVarZzg.zze();
                            if (iZze >= 3) {
                                zzn zznVar = (zzn) zzg.get();
                                if (zznVar == null || (cursor = zznVar.zza) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzqVarZzg.zzk(ObjectWrapper.wrap(context), str, z, ((Long) zzh.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i = cursor3.getInt(0);
                                                cursor2 = (i <= 0 || !zze(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iZzf = i;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e3) {
                                            remoteException = e3;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iZzf = cursor.getInt(0);
                                }
                            } else if (iZze == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iZzf = zzqVarZzg.zzg(ObjectWrapper.wrap(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iZzf = zzqVarZzg.zzf(ObjectWrapper.wrap(context), str, z);
                            }
                        } catch (RemoteException e4) {
                            remoteException = e4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return iZzf;
            }
        } catch (Throwable th5) {
            CrashUtils.addDynamiteErrorToDropBox(context, th5);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:64:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    private static int zzb(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        ?? r4 = 0;
        try {
            try {
                boolean z3 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) zzh.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z4 = false;
                            int i = cursorQuery.getInt(0);
                            if (i > 0) {
                                synchronized (DynamiteModule.class) {
                                    zzc = cursorQuery.getString(2);
                                    int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        zze = cursorQuery.getInt(columnIndex);
                                    }
                                    int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        if (cursorQuery.getInt(columnIndex2) == 0) {
                                            z3 = false;
                                        }
                                        zzd = z3;
                                        z4 = z3;
                                    }
                                }
                                if (zze(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r3 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i;
                        }
                    } catch (Exception e) {
                        exc = e;
                        if (exc instanceof LoadingException) {
                            throw exc;
                        }
                        throw new LoadingException("V2 version check failed: " + exc.getMessage(), exc, r2 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r4 == true ? 1 : 0);
            } catch (Throwable th2) {
                th = th2;
                r1 = context;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e2) {
            exc = e2;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
    }

    private static DynamiteModule zzc(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzd(ClassLoader classLoader) throws LoadingException {
        zzr zzrVar;
        zzp zzpVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                zzrVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzrVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzr(iBinder);
            }
            zzl = zzrVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new LoadingException("Failed to instantiate dynamite loader", e, zzpVar);
        }
    }

    private static boolean zze(Cursor cursor) {
        zzn zznVar = (zzn) zzg.get();
        if (zznVar == null || zznVar.zza != null) {
            return false;
        }
        zznVar.zza = cursor;
        return true;
    }

    private static boolean zzf(Context context) {
        if (Boolean.TRUE.equals(null) || Boolean.TRUE.equals(zzf)) {
            return true;
        }
        boolean z = false;
        if (zzf == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            zzf = boolValueOf;
            boolValueOf.getClass();
            if (z && providerInfoResolveContentProvider.applicationInfo != null && (providerInfoResolveContentProvider.applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zzd = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    private static zzq zzg(Context context) {
        zzq zzqVar;
        synchronized (DynamiteModule.class) {
            zzq zzqVar2 = zzk;
            if (zzqVar2 != null) {
                return zzqVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
                }
                if (zzqVar != null) {
                    zzk = zzqVar;
                    return zzqVar;
                }
            } catch (Exception e) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e.getMessage());
            }
            return null;
        }
    }

    @ResultIgnorabilityUnspecified
    public Context getModuleContext() {
        return this.zzj;
    }

    public IBinder instantiate(String str) throws LoadingException {
        try {
            return (IBinder) this.zzj.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e, null);
        }
    }
}
