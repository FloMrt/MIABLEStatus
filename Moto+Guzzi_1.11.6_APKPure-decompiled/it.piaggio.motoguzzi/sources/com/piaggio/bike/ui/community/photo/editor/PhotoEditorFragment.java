package com.piaggio.bike.ui.community.photo.editor;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.view.KeyEventDispatcher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.view.recyclerView.XRRecyclerViewSimpleItemClickListener;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.AnalyticsEvents;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.databinding.FragmentCommunityPhotoEditorBinding;
import com.piaggio.bike.databinding.ViewCommunityStickerGridItemBinding;
import com.piaggio.bike.ui.community.MainInterface;
import com.piaggio.bike.utils.ImageUtils;
import ja.burhanrashid52.photoeditor.PhotoEditor;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoEditorFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0017J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017J\r\u0010\u001d\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u001eJ\r\u0010\u001f\u001a\u00020\u000eH\u0000¢\u0006\u0002\b J\u000e\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#J\u0015\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&H\u0000¢\u0006\u0002\b'J\u001b\u0010(\u001a\u00020\u000e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020#0*H\u0000¢\u0006\u0002\b+J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b-J\u001d\u0010.\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u00020&H\u0000¢\u0006\u0002\b0J\u0010\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u000203H\u0007J\u0006\u00104\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCommunityPhotoEditorBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorPresenter;", "adapter", "Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment$StickersRecyclerViewAdapter;", "photEditor", "Lja/burhanrashid52/photoeditor/PhotoEditor;", "mutable", "Landroid/graphics/Bitmap;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onStickersClick", "onStickersClick$app_motoguzziRelease", "onFramesClick", "onFramesClick$app_motoguzziRelease", "onImageClick", "d", "Landroid/graphics/drawable/Drawable;", "setupViews", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "Ljava/io/File;", "setupViews$app_motoguzziRelease", "setList", "list", "", "setList$app_motoguzziRelease", "addSticker", "addSticker$app_motoguzziRelease", "changeFrame", "photoFile", "changeFrame$app_motoguzziRelease", "savePhoto", "imagePath", "", "openImageViewer", "Companion", "StickersRecyclerViewAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoEditorFragment extends BaseViewBindingFragment<FragmentCommunityPhotoEditorBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private StickersRecyclerViewAdapter adapter;
    private Bitmap mutable;
    private PhotoEditor photEditor;
    private PhotoEditorPresenter presenter;

    @JvmStatic
    public static final PhotoEditorFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.community.photo.editor.PhotoEditorFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoEditorFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCommunityPhotoEditorBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCommunityPhotoEditorBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCommunityPhotoEditorBinding;", 0);
        }

        public final FragmentCommunityPhotoEditorBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCommunityPhotoEditorBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCommunityPhotoEditorBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public PhotoEditorFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: PhotoEditorFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final PhotoEditorFragment newInstance() {
            return new PhotoEditorFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PhotoEditorPresenter photoEditorPresenter = new PhotoEditorPresenter(this);
        this.presenter = photoEditorPresenter;
        photoEditorPresenter.start();
        getViewBinding().btStickers.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.editor.PhotoEditorFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.onStickersClick$app_motoguzziRelease();
            }
        });
        getViewBinding().btFrames.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.editor.PhotoEditorFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.onFramesClick$app_motoguzziRelease();
            }
        });
        getViewBinding().recyclerView.addOnItemTouchListener(new XRRecyclerViewSimpleItemClickListener() { // from class: com.piaggio.bike.ui.community.photo.editor.PhotoEditorFragment.onViewCreated.3
            @Override // com.appdoit.utils.view.recyclerView.XRRecyclerViewSimpleItemClickListener, com.appdoit.utils.view.recyclerView.XRRecyclerViewItemClickListener
            public boolean onItemClick(RecyclerView recyclerView, View view2, int position) {
                Drawable item;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(view2, "view");
                StickersRecyclerViewAdapter stickersRecyclerViewAdapter = PhotoEditorFragment.this.adapter;
                if (stickersRecyclerViewAdapter == null || (item = stickersRecyclerViewAdapter.getItem(position)) == null) {
                    return true;
                }
                PhotoEditorFragment.this.onImageClick(item);
                return true;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.fragment_photo_editor, menu);
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.photo_editor_menu_save) {
            PhotoEditorPresenter photoEditorPresenter = this.presenter;
            if (photoEditorPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                photoEditorPresenter = null;
            }
            photoEditorPresenter.onForward();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public final void onStickersClick$app_motoguzziRelease() {
        PhotoEditorPresenter photoEditorPresenter = this.presenter;
        if (photoEditorPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            photoEditorPresenter = null;
        }
        photoEditorPresenter.setSelectionMode(PhotoEditorPresenter.PhotoEditorSelectionMode.MODE_STICKER);
    }

    public final void onFramesClick$app_motoguzziRelease() {
        PhotoEditorPresenter photoEditorPresenter = this.presenter;
        if (photoEditorPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            photoEditorPresenter = null;
        }
        photoEditorPresenter.setSelectionMode(PhotoEditorPresenter.PhotoEditorSelectionMode.MODE_FRAME);
    }

    public final void onImageClick(Drawable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        PhotoEditorPresenter photoEditorPresenter = this.presenter;
        if (photoEditorPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            photoEditorPresenter = null;
        }
        photoEditorPresenter.onDrawableSelected(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupViews$app_motoguzziRelease(File photo) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        ImageUtils imageUtils = ImageUtils.INSTANCE;
        ImageView source = getViewBinding().photoEditorView.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        long time = new Date().getTime();
        StringBuilder sb = new StringBuilder();
        sb.append(time);
        imageUtils.setImageFromFile(source, photo, sb.toString());
        this.adapter = new StickersRecyclerViewAdapter(null, 1, 0 == true ? 1 : 0);
        getViewBinding().recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        getViewBinding().recyclerView.setAdapter(this.adapter);
        this.photEditor = new PhotoEditor.Builder(getContext(), getViewBinding().photoEditorView).build();
    }

    public final void setList$app_motoguzziRelease(List<? extends Drawable> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        StickersRecyclerViewAdapter stickersRecyclerViewAdapter = this.adapter;
        Intrinsics.checkNotNull(stickersRecyclerViewAdapter);
        stickersRecyclerViewAdapter.updateList(list);
    }

    public final void addSticker$app_motoguzziRelease(Drawable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        PhotoEditor photoEditor = this.photEditor;
        Intrinsics.checkNotNull(photoEditor);
        photoEditor.addImage(ImageUtils.INSTANCE.drawableToBitmap(d));
    }

    public final void changeFrame$app_motoguzziRelease(Drawable d, File photoFile) {
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(photoFile, "photoFile");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(photoFile.getAbsolutePath());
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(ImageUtils.INSTANCE.drawableToBitmap(d), bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        this.mutable = null;
        this.mutable = Bitmap.createBitmap(bitmapDecodeFile).copy(Bitmap.Config.RGB_565, true);
        Bitmap bitmap = this.mutable;
        Intrinsics.checkNotNull(bitmap);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, (Paint) null);
        canvas.save();
        ImageUtils imageUtils = ImageUtils.INSTANCE;
        ImageView source = getViewBinding().photoEditorView.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        Bitmap bitmap2 = this.mutable;
        long time = new Date().getTime();
        StringBuilder sb = new StringBuilder();
        sb.append(time);
        imageUtils.setImageFromBitmap(source, bitmap2, sb.toString());
    }

    public final void savePhoto(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        PhotoEditor photoEditor = this.photEditor;
        if (photoEditor != null) {
            photoEditor.saveImage(imagePath, new PhotoEditor.OnSaveListener() { // from class: com.piaggio.bike.ui.community.photo.editor.PhotoEditorFragment.savePhoto.1
                @Override // ja.burhanrashid52.photoeditor.PhotoEditor.OnSaveListener
                public void onSuccess(String imagePath2) {
                    Intrinsics.checkNotNullParameter(imagePath2, "imagePath");
                    PhotoEditorPresenter photoEditorPresenter = PhotoEditorFragment.this.presenter;
                    if (photoEditorPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        photoEditorPresenter = null;
                    }
                    photoEditorPresenter.onImageSaved(imagePath2);
                }

                @Override // ja.burhanrashid52.photoeditor.PhotoEditor.OnSaveListener
                public void onFailure(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Log.e("SAVE_IMAGE", exception.getMessage());
                    Toast.makeText(PhotoEditorFragment.this.requireContext(), PhotoEditorFragment.this.getString(R.string.fun_photo_sticker_save_error) + System.lineSeparator() + exception.getMessage(), 1).show();
                }
            });
        }
    }

    public final void openImageViewer() {
        KeyEventDispatcher.Component activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.piaggio.bike.ui.community.MainInterface");
        ((MainInterface) activity).openImageViewer();
    }

    /* JADX INFO: compiled from: PhotoEditorFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B\u0017\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\fJ\u0014\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment$StickersRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment$StickersRecyclerViewAdapter$ViewHolder;", "mValues", "", "Landroid/graphics/drawable/Drawable;", "<init>", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "getItemId", "", "getItem", "updateList", "data", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StickersRecyclerViewAdapter extends RecyclerView.Adapter<ViewHolder> {
        private List<? extends Drawable> mValues;

        /* JADX WARN: Multi-variable type inference failed */
        public StickersRecyclerViewAdapter() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        public StickersRecyclerViewAdapter(List<? extends Drawable> mValues) {
            Intrinsics.checkNotNullParameter(mValues, "mValues");
            this.mValues = mValues;
            setHasStableIds(true);
        }

        public /* synthetic */ StickersRecyclerViewAdapter(ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : arrayList);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ViewCommunityStickerGridItemBinding viewCommunityStickerGridItemBindingInflate = ViewCommunityStickerGridItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCommunityStickerGridItemBindingInflate, "inflate(...)");
            return new ViewHolder(this, viewCommunityStickerGridItemBindingInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.getImageView().setImageDrawable(this.mValues.get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mValues.size();
        }

        public final Drawable getItem(int position) {
            return (Drawable) CollectionsKt.getOrNull(this.mValues, position);
        }

        public final void updateList(List<? extends Drawable> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.mValues = data;
            notifyDataSetChanged();
        }

        /* JADX INFO: compiled from: PhotoEditorFragment.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment$StickersRecyclerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/ViewCommunityStickerGridItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment$StickersRecyclerViewAdapter;Lcom/piaggio/bike/databinding/ViewCommunityStickerGridItemBinding;)V", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder extends RecyclerView.ViewHolder {
            private final ImageView imageView;
            final /* synthetic */ StickersRecyclerViewAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(StickersRecyclerViewAdapter stickersRecyclerViewAdapter, ViewCommunityStickerGridItemBinding itemBinding) {
                super(itemBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
                this.this$0 = stickersRecyclerViewAdapter;
                ImageView stickerImage = itemBinding.stickerImage;
                Intrinsics.checkNotNullExpressionValue(stickerImage, "stickerImage");
                this.imageView = stickerImage;
            }

            public final ImageView getImageView() {
                return this.imageView;
            }
        }
    }
}
