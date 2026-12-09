package com.appdoit.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XRApplicationLifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0002 !B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/appdoit/utils/XRApplicationLifecycle;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "mXrApplicationLifecycleInterface", "Lcom/appdoit/utils/XRApplicationLifecycle$XRApplicationLifecycleInterface;", "<init>", "(Lcom/appdoit/utils/XRApplicationLifecycle$XRApplicationLifecycleInterface;)V", "mStateOfLifecycle", "Lcom/appdoit/utils/XRApplicationLifecycle$ActivityLifecycleStatus;", "mApplicationOpened", "", "mResumedCount", "", "mStoppedCount", "mLastActivityHashCode", "Ljava/lang/Integer;", "value", "Landroid/app/Activity;", "currentActivity", "getCurrentActivity", "()Landroid/app/Activity;", "onActivityCreated", "", "activity", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityResumed", "onActivityPaused", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "ActivityLifecycleStatus", "XRApplicationLifecycleInterface", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class XRApplicationLifecycle implements Application.ActivityLifecycleCallbacks {
    private Activity currentActivity;
    private boolean mApplicationOpened;
    private Integer mLastActivityHashCode;
    private int mResumedCount;
    private ActivityLifecycleStatus mStateOfLifecycle = ActivityLifecycleStatus.UNKNOWN;
    private int mStoppedCount;
    private final XRApplicationLifecycleInterface mXrApplicationLifecycleInterface;

    /* JADX INFO: compiled from: XRApplicationLifecycle.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/appdoit/utils/XRApplicationLifecycle$ActivityLifecycleStatus;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "ACTIVITY_CREATED", "ACTIVITY_STARTED", "ACTIVITY_RESUMED", "ACTIVITY_PAUSED", "ACTIVITY_STOPPED", "ACTIVITY_DESTROYED", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ActivityLifecycleStatus {
        UNKNOWN,
        ACTIVITY_CREATED,
        ACTIVITY_STARTED,
        ACTIVITY_RESUMED,
        ACTIVITY_PAUSED,
        ACTIVITY_STOPPED,
        ACTIVITY_DESTROYED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ActivityLifecycleStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: XRApplicationLifecycle.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/appdoit/utils/XRApplicationLifecycle$XRApplicationLifecycleInterface;", "", "onApplicationBackground", "", "activity", "Landroid/app/Activity;", "onApplicationForeground", "isFirstForeground", "", "onApplicationOpened", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface XRApplicationLifecycleInterface {
        void onApplicationBackground(Activity activity);

        void onApplicationForeground(Activity activity, boolean isFirstForeground);

        void onApplicationOpened(Activity activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public XRApplicationLifecycle(XRApplicationLifecycleInterface xRApplicationLifecycleInterface) {
        this.mXrApplicationLifecycleInterface = xRApplicationLifecycleInterface;
    }

    public final Activity getCurrentActivity() {
        return this.currentActivity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mStateOfLifecycle = ActivityLifecycleStatus.ACTIVITY_CREATED;
        if (this.mApplicationOpened) {
            return;
        }
        this.mApplicationOpened = true;
        XRApplicationLifecycleInterface xRApplicationLifecycleInterface = this.mXrApplicationLifecycleInterface;
        if (xRApplicationLifecycleInterface != null) {
            xRApplicationLifecycleInterface.onApplicationOpened(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mStateOfLifecycle = ActivityLifecycleStatus.ACTIVITY_DESTROYED;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        int i;
        XRApplicationLifecycleInterface xRApplicationLifecycleInterface;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mStateOfLifecycle = ActivityLifecycleStatus.ACTIVITY_RESUMED;
        Integer num = this.mLastActivityHashCode;
        if (num != null) {
            int iHashCode = activity.hashCode();
            if (num == null || num.intValue() != iHashCode) {
                i = this.mResumedCount;
                if (i == this.mStoppedCount && (xRApplicationLifecycleInterface = this.mXrApplicationLifecycleInterface) != null) {
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xRApplicationLifecycleInterface.onApplicationForeground(activity, z);
                }
                this.mResumedCount++;
            }
        } else {
            i = this.mResumedCount;
            if (i == this.mStoppedCount) {
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                xRApplicationLifecycleInterface.onApplicationForeground(activity, z);
            }
            this.mResumedCount++;
        }
        this.mLastActivityHashCode = Integer.valueOf(activity.hashCode());
        this.currentActivity = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mStateOfLifecycle = ActivityLifecycleStatus.ACTIVITY_PAUSED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mStateOfLifecycle = ActivityLifecycleStatus.ACTIVITY_STARTED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        XRApplicationLifecycleInterface xRApplicationLifecycleInterface;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mStateOfLifecycle = ActivityLifecycleStatus.ACTIVITY_STOPPED;
        int i = this.mStoppedCount + 1;
        this.mStoppedCount = i;
        if (this.mResumedCount == i && !activity.isFinishing() && (xRApplicationLifecycleInterface = this.mXrApplicationLifecycleInterface) != null) {
            xRApplicationLifecycleInterface.onApplicationBackground(activity);
        }
        this.mLastActivityHashCode = null;
        this.currentActivity = null;
    }
}
