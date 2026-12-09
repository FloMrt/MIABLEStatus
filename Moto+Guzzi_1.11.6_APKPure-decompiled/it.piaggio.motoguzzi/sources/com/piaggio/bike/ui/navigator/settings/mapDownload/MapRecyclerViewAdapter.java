package com.piaggio.bike.ui.navigator.settings.mapDownload;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.UtilsKt;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.FragmentNavigatorMapDataItemBinding;
import it.dtales.aprilia.navigator.OfflineMapManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapRecyclerViewAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001'Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012%\b\u0002\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\f2\n\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u0016J\u001e\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u000e\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010&\u001a\u00020\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/mapDownload/MapRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/navigator/settings/mapDownload/MapRecyclerViewAdapter$ViewHolder;", "mRootPackage", "Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;", "mValues", "", "actionFun", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "mapPackage", "", "selectFun", "<init>", "(Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "onAttachedToRecyclerView", "recyclerView", "onDetachedFromRecyclerView", "getItemId", "", "getItemCount", "getItem", "updateData", "rootPackage", "data", "onSelectMapPackage", "onActionMapPackage", "notifyDataSetChangedWithAnimation", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapRecyclerViewAdapter extends RecyclerView.Adapter<ViewHolder> {
    private final Function1<OfflineMapManager.MapPackage, Unit> actionFun;
    private RecyclerView mRecyclerView;
    private OfflineMapManager.MapPackage mRootPackage;
    private List<OfflineMapManager.MapPackage> mValues;
    private final Function1<OfflineMapManager.MapPackage, Unit> selectFun;

    /* JADX INFO: compiled from: MapRecyclerViewAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfflineMapManager.PackageInstallationState.values().length];
            try {
                iArr[OfflineMapManager.PackageInstallationState.INSTALLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfflineMapManager.PackageInstallationState.NOT_INSTALLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MapRecyclerViewAdapter(OfflineMapManager.MapPackage mapPackage, List<OfflineMapManager.MapPackage> mValues, Function1<? super OfflineMapManager.MapPackage, Unit> function1, Function1<? super OfflineMapManager.MapPackage, Unit> function2) {
        Intrinsics.checkNotNullParameter(mValues, "mValues");
        this.mRootPackage = mapPackage;
        this.mValues = mValues;
        this.actionFun = function1;
        this.selectFun = function2;
        setHasStableIds(true);
    }

    public /* synthetic */ MapRecyclerViewAdapter(OfflineMapManager.MapPackage mapPackage, List list, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapPackage, list, (i & 4) != 0 ? null : function1, (i & 8) != 0 ? null : function2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FragmentNavigatorMapDataItemBinding fragmentNavigatorMapDataItemBindingInflate = FragmentNavigatorMapDataItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(fragmentNavigatorMapDataItemBindingInflate, "inflate(...)");
        return new ViewHolder(this, fragmentNavigatorMapDataItemBindingInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        String byteCount$default;
        Intrinsics.checkNotNullParameter(holder, "holder");
        OfflineMapManager.MapPackage item = getItem(position);
        if (item == null) {
            return;
        }
        holder.getMTitleView().setText(item.getName());
        TextView mDescriptionView = holder.getMDescriptionView();
        if (this.mRootPackage != null && position == 0) {
            byteCount$default = holder.getMDescriptionView().getContext().getString(R.string.map_downloader_entire_area, UtilsKt.formatByteCount$default(item.getSizeOnNetworkInBytes(), 0, 2, null));
        } else {
            byteCount$default = UtilsKt.formatByteCount$default(item.getSizeOnNetworkInBytes(), 0, 2, null);
        }
        mDescriptionView.setText(byteCount$default);
        OfflineMapManager.PackageInstallationState installationState = item.getInstallationState();
        int i = installationState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[installationState.ordinal()];
        if (i == 1) {
            holder.getMActionButton().setImageResource(R.drawable.ic_delete_black_24dp);
        } else if (i == 2) {
            holder.getMActionButton().setImageResource(R.drawable.ic_file_download_black_24dp);
        } else {
            holder.getMActionButton().setImageResource(R.drawable.ic_file_download_black_24dp);
        }
        if (item.getChildren() == null) {
            holder.getMActionButton().setVisibility(8);
        } else {
            holder.getMActionButton().setVisibility(item.getChildren().isEmpty() ? 0 : 8);
        }
        if (Intrinsics.areEqual(item, this.mRootPackage)) {
            holder.getMActionButton().setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.mRecyclerView = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mValues.size() + (this.mRootPackage != null ? 1 : 0);
    }

    public final OfflineMapManager.MapPackage getItem(int position) {
        OfflineMapManager.MapPackage mapPackage = this.mRootPackage;
        if (mapPackage != null) {
            return position == 0 ? mapPackage : (OfflineMapManager.MapPackage) CollectionsKt.getOrNull(this.mValues, position - 1);
        }
        return (OfflineMapManager.MapPackage) CollectionsKt.getOrNull(this.mValues, position);
    }

    public final void updateData(OfflineMapManager.MapPackage rootPackage, List<OfflineMapManager.MapPackage> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Log.d("[DEBUG]", "UPDATE  DATA");
        this.mRootPackage = rootPackage;
        this.mValues = data;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        notifyDataSetChangedWithAnimation();
    }

    public final void onSelectMapPackage(OfflineMapManager.MapPackage mapPackage) {
        Intrinsics.checkNotNullParameter(mapPackage, "mapPackage");
        Log.d("[DEBUG]", "on select map package " + mapPackage.getName() + " " + mapPackage.getParentId() + " " + mapPackage.getPackageName());
        Function1<OfflineMapManager.MapPackage, Unit> function1 = this.selectFun;
        if (function1 != null) {
            function1.invoke(mapPackage);
        }
    }

    public final void onActionMapPackage(OfflineMapManager.MapPackage mapPackage) {
        Intrinsics.checkNotNullParameter(mapPackage, "mapPackage");
        Log.d("[DEBUG]", "on action map package");
        Function1<OfflineMapManager.MapPackage, Unit> function1 = this.actionFun;
        if (function1 != null) {
            function1.invoke(mapPackage);
        }
    }

    public final void notifyDataSetChangedWithAnimation() {
        notifyDataSetChanged();
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.scheduleLayoutAnimation();
        }
    }

    /* JADX INFO: compiled from: MapRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/mapDownload/MapRecyclerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentNavigatorMapDataItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/navigator/settings/mapDownload/MapRecyclerViewAdapter;Lcom/piaggio/bike/databinding/FragmentNavigatorMapDataItemBinding;)V", "getItemBinding", "()Lcom/piaggio/bike/databinding/FragmentNavigatorMapDataItemBinding;", "mTitleView", "Landroid/widget/TextView;", "getMTitleView", "()Landroid/widget/TextView;", "mDescriptionView", "getMDescriptionView", "mActionButton", "Landroid/widget/ImageView;", "getMActionButton", "()Landroid/widget/ImageView;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final FragmentNavigatorMapDataItemBinding itemBinding;
        private final ImageView mActionButton;
        private final TextView mDescriptionView;
        private final TextView mTitleView;
        final /* synthetic */ MapRecyclerViewAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final MapRecyclerViewAdapter mapRecyclerViewAdapter, FragmentNavigatorMapDataItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = mapRecyclerViewAdapter;
            this.itemBinding = itemBinding;
            TextView mapDataItemTitle = itemBinding.mapDataItemTitle;
            Intrinsics.checkNotNullExpressionValue(mapDataItemTitle, "mapDataItemTitle");
            this.mTitleView = mapDataItemTitle;
            TextView mapDataItemDescription = itemBinding.mapDataItemDescription;
            Intrinsics.checkNotNullExpressionValue(mapDataItemDescription, "mapDataItemDescription");
            this.mDescriptionView = mapDataItemDescription;
            ImageView mapDataItemActionButton = itemBinding.mapDataItemActionButton;
            Intrinsics.checkNotNullExpressionValue(mapDataItemActionButton, "mapDataItemActionButton");
            this.mActionButton = mapDataItemActionButton;
            mapDataItemActionButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.MapRecyclerViewAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MapRecyclerViewAdapter.ViewHolder._init_$lambda$0(mapRecyclerViewAdapter, this, view);
                }
            });
            itemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.MapRecyclerViewAdapter$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MapRecyclerViewAdapter.ViewHolder._init_$lambda$1(mapRecyclerViewAdapter, this, view);
                }
            });
        }

        public final FragmentNavigatorMapDataItemBinding getItemBinding() {
            return this.itemBinding;
        }

        public final TextView getMTitleView() {
            return this.mTitleView;
        }

        public final TextView getMDescriptionView() {
            return this.mDescriptionView;
        }

        public final ImageView getMActionButton() {
            return this.mActionButton;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(MapRecyclerViewAdapter mapRecyclerViewAdapter, ViewHolder viewHolder, View view) {
            OfflineMapManager.MapPackage item = mapRecyclerViewAdapter.getItem(viewHolder.getLayoutPosition());
            if (item != null) {
                mapRecyclerViewAdapter.onActionMapPackage(item);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(MapRecyclerViewAdapter mapRecyclerViewAdapter, ViewHolder viewHolder, View view) {
            OfflineMapManager.MapPackage item = mapRecyclerViewAdapter.getItem(viewHolder.getLayoutPosition());
            if (item != null) {
                mapRecyclerViewAdapter.onSelectMapPackage(item);
            }
        }
    }
}
