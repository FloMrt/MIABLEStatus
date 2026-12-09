package com.appdoit.utils.imagepicker;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.appdoit.utils.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImagePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 *2\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0017J\u001a\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\"\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0002J\u0012\u0010#\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0003J\b\u0010$\u001a\u00020\u0017H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lcom/appdoit/utils/imagepicker/ImagePicker;", "Lcom/appdoit/utils/imagepicker/ImagePickerContract;", "fragment", "Landroidx/fragment/app/Fragment;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/appdoit/utils/imagepicker/OnImagePickedListener;", "<init>", "(Landroidx/fragment/app/Fragment;Lcom/appdoit/utils/imagepicker/OnImagePickedListener;)V", "imageFile", "Ljava/io/File;", "getImageFile", "()Ljava/io/File;", "setImageFile", "(Ljava/io/File;)V", "neededPermissions", "", "", "[Ljava/lang/String;", "cameraIntent", "Landroid/content/Intent;", "getCameraIntent", "()Landroid/content/Intent;", "choosePicture", "", "includeCamera", "", "handlePermission", "requestCode", "", "grantResults", "", "handleActivityResult", "resultCode", "data", "needToAskPermissions", "handlePickedImageResult", "deletePreviousCameraFiles", "getCameraFileUri", "Landroid/net/Uri;", "activity", "Landroid/app/Activity;", "startImagePickerActivity", "Companion", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ImagePicker implements ImagePickerContract {
    private static final int CAMERA_CAPTURE_PERMISSIONS_REQUEST_CODE_WITHOUT_CAMERA = 101;
    private static final int CAMERA_CAPTURE_PERMISSIONS_REQUEST_CODE_WITH_CAMERA = 100;
    private static final int PICK_IMAGE_CHOOSER_REQUEST_CODE = 102;
    private static final String TAG = "ImagePicker";
    private final Fragment fragment;
    private File imageFile;
    private final OnImagePickedListener listener;
    private final String[] neededPermissions;
    private static String currentCameraFileName = "";

    public ImagePicker(Fragment fragment, OnImagePickedListener listener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.fragment = fragment;
        this.listener = listener;
        this.neededPermissions = new String[]{"android.permission.CAMERA"};
    }

    @Override // com.appdoit.utils.imagepicker.ImagePickerContract
    public File getImageFile() {
        return this.imageFile;
    }

    public void setImageFile(File file) {
        this.imageFile = file;
    }

    private final Intent getCameraIntent() {
        currentCameraFileName = "outputImage" + System.currentTimeMillis() + ".jpg";
        File file = new File(this.fragment.requireContext().getFilesDir(), "images");
        file.mkdirs();
        File file2 = new File(file, currentCameraFileName);
        try {
            file2.createNewFile();
        } catch (IOException e) {
            Log.d(TAG, "openCamera: coudln't crate ");
            e.printStackTrace();
        }
        Log.d(TAG, "openCamera: file exists " + file2.exists() + " " + file2.toURI());
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        Uri uriForFile = FileProvider.getUriForFile(this.fragment.requireContext(), this.fragment.requireContext().getPackageName() + ".smart-image-picket-provider", file2);
        intent.putExtra("output", uriForFile);
        this.fragment.requireContext().grantUriPermission("com.google.android.GoogleCamera", uriForFile, 3);
        return intent;
    }

    @Override // com.appdoit.utils.imagepicker.ImagePickerContract
    public void choosePicture(boolean includeCamera) {
        if (needToAskPermissions()) {
            this.fragment.requestPermissions(this.neededPermissions, includeCamera ? 100 : 101);
        } else {
            startImagePickerActivity(includeCamera);
        }
    }

    @Override // com.appdoit.utils.imagepicker.ImagePickerContract
    public void handlePermission(int requestCode, int[] grantResults) {
        if (requestCode == 100) {
            Intrinsics.checkNotNull(grantResults);
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                startImagePickerActivity(true);
            } else {
                Toast.makeText(this.fragment.getContext(), R.string.canceling, 0).show();
            }
        }
        if (requestCode == 101) {
            Intrinsics.checkNotNull(grantResults);
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                startImagePickerActivity(false);
            } else {
                Toast.makeText(this.fragment.getContext(), R.string.canceling, 0).show();
            }
        }
    }

    @Override // com.appdoit.utils.imagepicker.ImagePickerContract
    public void handleActivityResult(int resultCode, int requestCode, Intent data) {
        if (resultCode == -1 && requestCode == 102) {
            Log.d(TAG, "handleActivityResult: 2");
            handlePickedImageResult(data);
        }
    }

    private final boolean needToAskPermissions() {
        return ContextCompat.checkSelfPermission(this.fragment.requireContext(), "android.permission.CAMERA") != 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    private final void handlePickedImageResult(Intent data) {
        Uri cameraFileUri;
        String action;
        boolean z = true;
        if (data != null && data.getData() != null && ((action = data.getAction()) == null || !Intrinsics.areEqual(action, "android.media.action.IMAGE_CAPTURE"))) {
            z = false;
        }
        if (!z) {
            Intrinsics.checkNotNull(data);
            if (data.getData() == null) {
                FragmentActivity fragmentActivityRequireActivity = this.fragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                cameraFileUri = getCameraFileUri(fragmentActivityRequireActivity);
            } else {
                cameraFileUri = data.getData();
                Intrinsics.checkNotNull(cameraFileUri);
            }
        } else {
            FragmentActivity fragmentActivityRequireActivity2 = this.fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            cameraFileUri = getCameraFileUri(fragmentActivityRequireActivity2);
        }
        if (z) {
            deletePreviousCameraFiles();
        }
        Log.d(TAG, "handlePickedImageResult: " + cameraFileUri);
        String path = cameraFileUri.getPath();
        if (path == null) {
            path = "";
        }
        setImageFile(new File(path));
        this.listener.onImagePicked(cameraFileUri);
    }

    private final void deletePreviousCameraFiles() {
        File[] fileArrListFiles;
        File file = new File(this.fragment.requireContext().getFilesDir(), "images");
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            if (fileArrListFiles.length == 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (!Intrinsics.areEqual(file2.getName(), currentCameraFileName)) {
                    file2.delete();
                }
            }
        }
    }

    private final Uri getCameraFileUri(Activity activity) {
        Uri uriFromFile = Uri.fromFile(new File(activity.getFilesDir(), "images/" + currentCameraFileName));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        return uriFromFile;
    }

    private final void startImagePickerActivity(boolean includeCamera) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        if (includeCamera) {
            arrayList.add(getCameraIntent());
        }
        Intent intent2 = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        if (intent2.resolveActivity(this.fragment.requireActivity().getPackageManager()) != null) {
            intent2.setType("image/*");
        }
        arrayList.add(intent2);
        if (arrayList.isEmpty()) {
            intent = new Intent();
        } else {
            intent = (Intent) arrayList.get(arrayList.size() - 1);
            arrayList.remove(arrayList.size() - 1);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, this.fragment.requireContext().getString(R.string.select_source));
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Intent[0]));
        if (intentCreateChooser.resolveActivity(this.fragment.requireContext().getPackageManager()) == null) {
            return;
        }
        this.fragment.startActivityForResult(intentCreateChooser, 102);
    }
}
