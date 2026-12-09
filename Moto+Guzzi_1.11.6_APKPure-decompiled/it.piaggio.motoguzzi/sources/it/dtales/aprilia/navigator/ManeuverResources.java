package it.dtales.aprilia.navigator;

import android.content.Context;
import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.ManeuverAction;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManeuverResources.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lit/dtales/aprilia/navigator/ManeuverResources;", "", "<init>", "()V", "Companion", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManeuverResources {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int NEXT_NEXT_MANEUVER_THRESHOLD = 750;
    private static final Map<Enum<?>, Integer> RESOURCE_MAP;

    /* JADX INFO: compiled from: ManeuverResources.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lit/dtales/aprilia/navigator/ManeuverResources$Companion;", "", "<init>", "()V", "NEXT_NEXT_MANEUVER_THRESHOLD", "", "RESOURCE_MAP", "", "", "getInstruction", "", "mContext", "Landroid/content/Context;", "maneuver", "Lcom/here/sdk/routing/Maneuver;", "getString", "id", "(Landroid/content/Context;Ljava/lang/Integer;)Ljava/lang/String;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getInstruction(Context mContext, Maneuver maneuver) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(maneuver, "maneuver");
            return getString(mContext, (Integer) ManeuverResources.RESOURCE_MAP.get(maneuver.getAction()));
        }

        public final String getString(Context mContext, Integer id) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (id == null || id.intValue() == 0) {
                return null;
            }
            return mContext.getString(id.intValue());
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        RESOURCE_MAP = concurrentHashMap;
        concurrentHashMap.put(ManeuverAction.DEPART, Integer.valueOf(R.string.msdkui_maneuver_head_to));
        concurrentHashMap.put(ManeuverAction.ARRIVE, Integer.valueOf(R.string.msdkui_maneuver_arrive_at_02y));
        concurrentHashMap.put(ManeuverAction.CONTINUE_ON, Integer.valueOf(R.string.msdkui_maneuver_continue));
        concurrentHashMap.put(ManeuverAction.ENTER_HIGHWAY_FROM_RIGHT, Integer.valueOf(R.string.msdkui_maneuver_turn_keep_right));
        concurrentHashMap.put(ManeuverAction.ENTER_HIGHWAY_FROM_LEFT, Integer.valueOf(R.string.msdkui_maneuver_turn_keep_left));
        concurrentHashMap.put(ManeuverAction.LEFT_RAMP, Integer.valueOf(R.string.msdkui_maneuver_turn_keep_left));
        concurrentHashMap.put(ManeuverAction.RIGHT_RAMP, Integer.valueOf(R.string.msdkui_maneuver_turn_keep_right));
        concurrentHashMap.put(ManeuverAction.LEFT_EXIT, Integer.valueOf(R.string.msdkui_maneuver_leave_highway));
        concurrentHashMap.put(ManeuverAction.RIGHT_EXIT, Integer.valueOf(R.string.msdkui_maneuver_leave_highway));
        concurrentHashMap.put(ManeuverAction.LEFT_U_TURN, Integer.valueOf(R.string.msdkui_maneuver_uturn));
        concurrentHashMap.put(ManeuverAction.RIGHT_U_TURN, Integer.valueOf(R.string.msdkui_maneuver_uturn));
        concurrentHashMap.put(ManeuverAction.SHARP_LEFT_TURN, Integer.valueOf(R.string.msdkui_maneuver_turn_sharply_left));
        concurrentHashMap.put(ManeuverAction.SHARP_RIGHT_TURN, Integer.valueOf(R.string.msdkui_maneuver_turn_sharply_right));
        concurrentHashMap.put(ManeuverAction.LEFT_FORK, Integer.valueOf(R.string.msdkui_maneuver_turn_keep_left));
        concurrentHashMap.put(ManeuverAction.RIGHT_FORK, Integer.valueOf(R.string.msdkui_maneuver_turn_keep_right));
        concurrentHashMap.put(ManeuverAction.MIDDLE_FORK, Integer.valueOf(R.string.msdkui_maneuver_turn_keep_middle));
        concurrentHashMap.put(ManeuverAction.SLIGHT_LEFT_TURN, Integer.valueOf(R.string.msdkui_maneuver_turn_slightly_left));
        concurrentHashMap.put(ManeuverAction.SLIGHT_RIGHT_TURN, Integer.valueOf(R.string.msdkui_maneuver_turn_slightly_right));
        concurrentHashMap.put(ManeuverAction.LEFT_TURN, Integer.valueOf(R.string.msdkui_maneuver_turn_left));
        concurrentHashMap.put(ManeuverAction.RIGHT_TURN, Integer.valueOf(R.string.msdkui_maneuver_turn_right));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_ENTER, Integer.valueOf(R.string.msdkui_enter_roundabout));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_ENTER, Integer.valueOf(R.string.msdkui_enter_roundabout));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT1, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_1));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT2, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_2));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT3, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_3));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT4, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_4));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT5, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_5));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT6, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_6));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT7, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_7));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT8, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_8));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT9, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_9));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT10, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_10));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT11, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_11));
        concurrentHashMap.put(ManeuverAction.RIGHT_ROUNDABOUT_EXIT12, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_12));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT1, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_1));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT2, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_2));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT3, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_3));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT4, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_4));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT5, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_5));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT6, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_6));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT7, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_7));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT8, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_8));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT9, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_9));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT10, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_10));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT11, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_11));
        concurrentHashMap.put(ManeuverAction.LEFT_ROUNDABOUT_EXIT12, Integer.valueOf(R.string.msdkui_maneuver_turn_roundabout_exit_12));
    }
}
