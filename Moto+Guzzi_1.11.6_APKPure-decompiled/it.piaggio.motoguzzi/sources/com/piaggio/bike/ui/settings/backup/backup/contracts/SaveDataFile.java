package com.piaggio.bike.ui.settings.backup.backup.contracts;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import androidx.activity.result.contract.ActivityResultContract;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: SaveDataFile.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/contracts/SaveDataFile;", "Landroidx/activity/result/contract/ActivityResultContract;", "Ljava/io/File;", "", "fileType", "", "<init>", "(Ljava/lang/String;)V", "getFileType", "()Ljava/lang/String;", "setFileType", "weakContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", ShareInternalUtility.STAGING_PARAM, "createIntent", "Landroid/content/Intent;", JexlScriptEngine.CONTEXT_KEY, "input", "parseResult", "resultCode", "", SDKConstants.PARAM_INTENT, "(ILandroid/content/Intent;)Ljava/lang/Boolean;", "saveDocument", "uri", "Landroid/net/Uri;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SaveDataFile extends ActivityResultContract<File, Boolean> {
    private File file;
    private String fileType;
    private WeakReference<Context> weakContext;

    /* JADX WARN: Multi-variable type inference failed */
    public SaveDataFile() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SaveDataFile(String str) {
        this.fileType = str;
    }

    public /* synthetic */ SaveDataFile(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public final String getFileType() {
        return this.fileType;
    }

    public final void setFileType(String str) {
        this.fileType = str;
    }

    @Override // androidx.activity.result.contract.ActivityResultContract
    public Intent createIntent(Context context, File input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        this.weakContext = new WeakReference<>(context);
        this.file = input;
        String str = this.fileType;
        if (str == null || StringsKt.isBlank(str)) {
            this.fileType = "application/json";
        }
        Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(this.fileType).putExtra("android.intent.extra.TITLE", input.getName());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        intentPutExtra.putExtra("android.provider.extra.INITIAL_URI", Environment.DIRECTORY_DOCUMENTS);
        return intentPutExtra;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.activity.result.contract.ActivityResultContract
    public Boolean parseResult(int resultCode, Intent intent) {
        WeakReference<Context> weakReference;
        Context context;
        if (intent == null || resultCode != -1 || (weakReference = this.weakContext) == null || (context = weakReference.get()) == null) {
            return false;
        }
        Uri data = intent.getData();
        Intrinsics.checkNotNull(data);
        File file = this.file;
        Intrinsics.checkNotNull(file);
        return Boolean.valueOf(saveDocument(context, data, file));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.BufferedInputStream] */
    private final boolean saveDocument(Context context, Uri uri, File file) throws Throwable {
        ?? r8;
        ?? r9;
        BufferedInputStream bufferedInputStream;
        Exception e;
        ?? r0 = 0;
        try {
            try {
                context = context.getContentResolver().openOutputStream(uri);
                try {
                    uri = new FileInputStream(file.getAbsoluteFile());
                    try {
                        bufferedInputStream = new BufferedInputStream((InputStream) uri);
                        try {
                            byte[] bArr = new byte[1024];
                            Ref.IntRef intRef = new Ref.IntRef();
                            while (true) {
                                int i = bufferedInputStream.read(bArr, 0, 1024);
                                intRef.element = i;
                                if (i == -1) {
                                    break;
                                }
                                if (context != 0) {
                                    context.write(bArr, 0, intRef.element);
                                }
                            }
                            if (context != 0) {
                                context.close();
                            }
                            uri.close();
                            bufferedInputStream.close();
                            return true;
                        } catch (Exception e2) {
                            e = e2;
                            Timber.INSTANCE.e(e);
                            if (context != 0) {
                                context.close();
                            }
                            if (uri != 0) {
                                uri.close();
                            }
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            return false;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bufferedInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        file = null;
                        r0 = context;
                        r8 = uri;
                        r9 = file;
                        if (r0 != 0) {
                            r0.close();
                        }
                        if (r8 != 0) {
                            r8.close();
                        }
                        if (r9 != 0) {
                            r9.close();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    bufferedInputStream = null;
                    e = e4;
                    uri = 0;
                } catch (Throwable th2) {
                    th = th2;
                    uri = 0;
                    file = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e5) {
            uri = 0;
            bufferedInputStream = null;
            e = e5;
            context = 0;
        } catch (Throwable th4) {
            th = th4;
            r8 = 0;
            r9 = 0;
            if (r0 != 0) {
                r0.close();
            }
            if (r8 != 0) {
                r8.close();
            }
            if (r9 != 0) {
                r9.close();
            }
            throw th;
        }
    }
}
