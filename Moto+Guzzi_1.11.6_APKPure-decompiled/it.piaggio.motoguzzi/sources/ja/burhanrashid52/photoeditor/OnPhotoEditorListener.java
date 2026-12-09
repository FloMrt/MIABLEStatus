package ja.burhanrashid52.photoeditor;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public interface OnPhotoEditorListener {
    void onAddViewListener(ViewType viewType, int i);

    void onEditTextChangeListener(View view, String str, int i);

    void onRemoveViewListener(int i);

    void onStartViewChangeListener(ViewType viewType);

    void onStopViewChangeListener(ViewType viewType);
}
