package com.piaggio.bike.ui.vehicle.statistics.tabs.activities;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.date.XRDateUtils;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.backuper.ActivityBackuper;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.databinding.FragmentTabActivitiesItemBinding;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivitiesAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\b\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u000eR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/ActivitiesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/ActivitiesAdapter$ActivityHolder;", "<init>", "()V", ActivityBackuper.KEY_ACTIVITY, "", "Lcom/piaggio/bike/database/entities/Activity;", "updateActivities", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "getItemAt", "ActivityHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActivitiesAdapter extends RecyclerView.Adapter<ActivityHolder> {
    private List<Activity> activities = new ArrayList();

    public final void updateActivities(List<Activity> activities) {
        Intrinsics.checkNotNullParameter(activities, "activities");
        this.activities = activities;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ActivityHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FragmentTabActivitiesItemBinding fragmentTabActivitiesItemBindingInflate = FragmentTabActivitiesItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(fragmentTabActivitiesItemBindingInflate, "inflate(...)");
        return new ActivityHolder(fragmentTabActivitiesItemBindingInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ActivityHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.activities.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.activities.size();
    }

    public final Activity getItemAt(int position) {
        return (Activity) CollectionsKt.getOrNull(this.activities, position);
    }

    /* JADX INFO: compiled from: ActivitiesAdapter.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0007R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020/X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/ActivitiesAdapter$ActivityHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentTabActivitiesItemBinding;", "<init>", "(Lcom/piaggio/bike/databinding/FragmentTabActivitiesItemBinding;)V", "icon", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "setIcon", "(Landroid/widget/ImageView;)V", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", "description", "getDescription", "setDescription", "date", "getDate", "setDate", InfluenceConstants.TIME, "getTime", "setTime", "chevron", "Landroid/view/View;", "getChevron", "()Landroid/view/View;", "setChevron", "(Landroid/view/View;)V", "gpsIndicator", "getGpsIndicator", "setGpsIndicator", "dateFormat", "Ljava/text/SimpleDateFormat;", "getDateFormat", "()Ljava/text/SimpleDateFormat;", "hourFormat", "getHourFormat", "fuelConsumtionFormat", "Ljava/text/DecimalFormat;", "getFuelConsumtionFormat", "()Ljava/text/DecimalFormat;", "fuelBelowValue", "", "getFuelBelowValue", "()I", "bind", "", "activity", "Lcom/piaggio/bike/database/entities/Activity;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ActivityHolder extends RecyclerView.ViewHolder {
        private View chevron;
        private TextView date;
        private final SimpleDateFormat dateFormat;
        private TextView description;
        private final int fuelBelowValue;
        private final DecimalFormat fuelConsumtionFormat;
        private View gpsIndicator;
        private final SimpleDateFormat hourFormat;
        private ImageView icon;
        private TextView time;
        private TextView title;

        /* JADX INFO: compiled from: ActivitiesAdapter.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Activity.Type.values().length];
                try {
                    iArr[Activity.Type.TRIP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Activity.Type.BATTERY_KO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Activity.Type.ENGINE_CHECK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Activity.Type.LOW_FUEL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Activity.Type.REFILLED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActivityHolder(FragmentTabActivitiesItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.dateFormat = new SimpleDateFormat("EE dd MMM", Locale.getDefault());
            this.hourFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
            this.fuelConsumtionFormat = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
            this.fuelBelowValue = 15;
            ImageView icon = itemBinding.icon;
            Intrinsics.checkNotNullExpressionValue(icon, "icon");
            this.icon = icon;
            TextView title = itemBinding.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            this.title = title;
            TextView description = itemBinding.description;
            Intrinsics.checkNotNullExpressionValue(description, "description");
            this.description = description;
            TextView date = itemBinding.date;
            Intrinsics.checkNotNullExpressionValue(date, "date");
            this.date = date;
            TextView time = itemBinding.time;
            Intrinsics.checkNotNullExpressionValue(time, "time");
            this.time = time;
            ImageView chevron = itemBinding.chevron;
            Intrinsics.checkNotNullExpressionValue(chevron, "chevron");
            this.chevron = chevron;
            TextView gpsIndicator = itemBinding.gpsIndicator;
            Intrinsics.checkNotNullExpressionValue(gpsIndicator, "gpsIndicator");
            this.gpsIndicator = gpsIndicator;
        }

        public final ImageView getIcon() {
            return this.icon;
        }

        public final void setIcon(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.icon = imageView;
        }

        public final TextView getTitle() {
            return this.title;
        }

        public final void setTitle(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.title = textView;
        }

        public final TextView getDescription() {
            return this.description;
        }

        public final void setDescription(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.description = textView;
        }

        public final TextView getDate() {
            return this.date;
        }

        public final void setDate(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.date = textView;
        }

        public final TextView getTime() {
            return this.time;
        }

        public final void setTime(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.time = textView;
        }

        public final View getChevron() {
            return this.chevron;
        }

        public final void setChevron(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.chevron = view;
        }

        public final View getGpsIndicator() {
            return this.gpsIndicator;
        }

        public final void setGpsIndicator(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.gpsIndicator = view;
        }

        public final SimpleDateFormat getDateFormat() {
            return this.dateFormat;
        }

        public final SimpleDateFormat getHourFormat() {
            return this.hourFormat;
        }

        public final DecimalFormat getFuelConsumtionFormat() {
            return this.fuelConsumtionFormat;
        }

        public final int getFuelBelowValue() {
            return this.fuelBelowValue;
        }

        public final void bind(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
            Resources resources = this.itemView.getResources();
            this.chevron.setVisibility(8);
            this.gpsIndicator.setVisibility(8);
            int i = WhenMappings.$EnumSwitchMapping$0[activity.getType().ordinal()];
            if (i == 1) {
                double dDistanceFromMetricToCurrentUnit = vehicleDataManager.distanceFromMetricToCurrentUnit(activity.getUpdatedValue());
                String symbol = vehicleDataManager.getDistanceUnit().getSymbol();
                String str = this.fuelConsumtionFormat.format(vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(activity.getAvgTripFuelConsumption()));
                String symbol2 = vehicleDataManager.getFuelConsumptionUnit().getSymbol();
                Long endTimestamp = activity.getEndTimestamp();
                String string = this.itemView.getContext().getString(R.string.statistics_activity_distance_in_time, Double.valueOf(dDistanceFromMetricToCurrentUnit), symbol, XRDateUtils.INSTANCE.convertSecondsToHHMMSS(((endTimestamp != null ? endTimestamp.longValue() : activity.getUpdateTimestamp()) - activity.getTimestamp()) / ((long) 1000)), str, symbol2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.title.setText(activity.getEndTimestamp() == null ? R.string.statistics_activity_last_trip_title : R.string.statistics_activity_trip_title);
                this.description.setText(string);
                this.icon.setImageResource(R.drawable.ic_your_trip);
                this.chevron.setVisibility(0);
                if (vehicleDataManager.getDataFile(activity).exists()) {
                    this.gpsIndicator.setVisibility(0);
                } else {
                    this.gpsIndicator.setVisibility(8);
                }
            } else if (i == 2) {
                this.icon.setImageResource(R.drawable.ic_battery_ko);
                this.title.setText(R.string.statistics_activity_battery_ko_title);
                this.description.setText(R.string.statistics_activity_battery_ko_subtitle);
            } else if (i == 3) {
                this.icon.setImageResource(R.drawable.ic_engine_problem);
                this.title.setText(R.string.statistics_activity_engine_check_title);
                this.description.setText(R.string.statistics_activity_engine_check_subtitle);
            } else if (i == 4) {
                this.icon.setImageResource(R.drawable.ic_add_fuel);
                this.title.setText(R.string.statistics_activity_low_fuel_title);
                this.description.setText(resources.getString(R.string.statistics_activity_low_fuel_subtitle, Integer.valueOf(this.fuelBelowValue)));
            } else if (i == 5) {
                this.icon.setImageResource(R.drawable.ic_add_fuel);
                this.title.setText(R.string.statistics_activity_refilled_title);
                this.description.setText(R.string.statistics_activity_refilled_subtitle);
            } else {
                this.icon.setImageResource(R.drawable.ic_unknow_event);
                this.title.setText(R.string.statistics_activity_unknown_title);
                this.description.setText("");
            }
            Date date = new Date(activity.getTimestamp());
            this.date.setText(this.dateFormat.format(date));
            this.time.setText(this.hourFormat.format(date));
        }
    }
}
