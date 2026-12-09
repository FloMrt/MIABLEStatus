package com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.contract.ActivityResultContract;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ShareTelemetryDataFile.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/file_upload/ShareTelemetryDataFile;", "Landroidx/activity/result/contract/ActivityResultContract;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/file_upload/ShareTelemetryDataFile$Input;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "input", "parseResult", "resultCode", "", SDKConstants.PARAM_INTENT, "(ILandroid/content/Intent;)Ljava/lang/Boolean;", "Input", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShareTelemetryDataFile extends ActivityResultContract<Input, Boolean> {
    @Override // androidx.activity.result.contract.ActivityResultContract
    public Intent createIntent(Context context, Input input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/x-unknown");
        intent.setFlags(1);
        intent.setClipData(new ClipData("Telemetry data file", new String[]{"text/x-unknown"}, new ClipData.Item(input.getFileUri())));
        intent.putExtra("android.intent.extra.STREAM", input.getFileUri());
        intent.putExtra("android.intent.extra.SUBJECT", input.getFileName());
        intent.putExtra("android.intent.extra.TEXT", "Sharing File...");
        Intent intentCreateChooser = Intent.createChooser(intent, "Share File");
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        return intentCreateChooser;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.activity.result.contract.ActivityResultContract
    public Boolean parseResult(int resultCode, Intent intent) {
        return Boolean.valueOf(resultCode == -1);
    }

    /* JADX INFO: compiled from: ShareTelemetryDataFile.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/file_upload/ShareTelemetryDataFile$Input;", "", "fileName", "", "fileUri", "Landroid/net/Uri;", "<init>", "(Ljava/lang/String;Landroid/net/Uri;)V", "getFileName", "()Ljava/lang/String;", "getFileUri", "()Landroid/net/Uri;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Input {
        private final String fileName;
        private final Uri fileUri;

        public static /* synthetic */ Input copy$default(Input input, String str, Uri uri, int i, Object obj) {
            if ((i & 1) != 0) {
                str = input.fileName;
            }
            if ((i & 2) != 0) {
                uri = input.fileUri;
            }
            return input.copy(str, uri);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Uri getFileUri() {
            return this.fileUri;
        }

        public final Input copy(String fileName, Uri fileUri) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(fileUri, "fileUri");
            return new Input(fileName, fileUri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.fileName, input.fileName) && Intrinsics.areEqual(this.fileUri, input.fileUri);
        }

        public int hashCode() {
            return (this.fileName.hashCode() * 31) + this.fileUri.hashCode();
        }

        public String toString() {
            return "Input(fileName=" + this.fileName + ", fileUri=" + this.fileUri + Constants.CLOSER;
        }

        public Input(String fileName, Uri fileUri) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(fileUri, "fileUri");
            this.fileName = fileName;
            this.fileUri = fileUri;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final Uri getFileUri() {
            return this.fileUri;
        }
    }
}
