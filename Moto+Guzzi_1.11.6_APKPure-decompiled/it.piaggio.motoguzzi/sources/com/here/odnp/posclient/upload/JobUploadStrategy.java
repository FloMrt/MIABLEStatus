package com.here.odnp.posclient.upload;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.SystemClock;
import com.here.odnp.util.Log;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class JobUploadStrategy implements IUploadScheduler {
    private static final int JOB_SCHEDULE_ID_HIGH_1 = 33105;
    private static final int JOB_SCHEDULE_ID_HIGH_2 = 33106;
    private static final int JOB_SCHEDULE_ID_LOW = 33103;
    private static final int JOB_SCHEDULE_ID_MEDIUM = 33104;
    private static final int JOB_SCHEDULE_ID_UNDEFINED = 0;
    private static final int JOB_SCHEDULE_ID_UPLOAD_FP_BASE = 33100;
    private static final int JOB_SCHEDULE_ID_WAIT_1 = 33101;
    private static final int JOB_SCHEDULE_ID_WAIT_2 = 33102;
    private static final String TAG = "odnp.posclient.upload.JobUploadStrategy";
    private static volatile JobUploadStrategy mSchedulerInstance;
    private UploadJobExtras mActiveJobExtra;
    private static final long INITIAL_BACKOFF_MILLIS = TimeUnit.MINUTES.toMillis(30);
    private static final long DEADLINE_LOW_PRIORITY = TimeUnit.MINUTES.toMillis(480);
    private static final long DEADLINE_MEDIUM_PRIORITY = TimeUnit.MINUTES.toMillis(960);
    private static final long DEADLINE_HIGH_PRIORITY = TimeUnit.DAYS.toMillis(11);
    private static final Object mLock = new Object();

    @Override // com.here.odnp.posclient.upload.IUploadScheduler
    public void close() {
    }

    public enum UploadPriority {
        UNDEFINED(0, 0),
        WAIT(1, JobUploadStrategy.DEADLINE_LOW_PRIORITY),
        LOW(2, JobUploadStrategy.DEADLINE_LOW_PRIORITY),
        MEDIUM(3, JobUploadStrategy.DEADLINE_MEDIUM_PRIORITY),
        HIGH(4, JobUploadStrategy.DEADLINE_HIGH_PRIORITY);

        private final int id;
        private long maxRunTime;

        UploadPriority(int i, long j) {
            this.id = i;
            this.maxRunTime = j;
        }

        public int getValue() {
            return this.id;
        }

        public static UploadPriority getPriorityByInt(int i) {
            if (i == 1) {
                return WAIT;
            }
            if (i == 2) {
                return LOW;
            }
            if (i == 3) {
                return MEDIUM;
            }
            if (i == 4) {
                return HIGH;
            }
            return UNDEFINED;
        }

        public boolean higherPriority(UploadPriority uploadPriority) {
            return this.id > uploadPriority.id;
        }

        public int getNextJobScheduleId(JobInfo jobInfo) {
            int i = AnonymousClass1.$SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[ordinal()];
            if (i == 1 || i == 2) {
                return (jobInfo == null || jobInfo.getId() != JobUploadStrategy.JOB_SCHEDULE_ID_WAIT_1) ? JobUploadStrategy.JOB_SCHEDULE_ID_WAIT_1 : JobUploadStrategy.JOB_SCHEDULE_ID_WAIT_2;
            }
            if (i == 3) {
                return JobUploadStrategy.JOB_SCHEDULE_ID_LOW;
            }
            if (i == 4) {
                return JobUploadStrategy.JOB_SCHEDULE_ID_MEDIUM;
            }
            if (i != 5) {
                return 0;
            }
            return (jobInfo == null || jobInfo.getId() != JobUploadStrategy.JOB_SCHEDULE_ID_HIGH_1) ? JobUploadStrategy.JOB_SCHEDULE_ID_HIGH_1 : JobUploadStrategy.JOB_SCHEDULE_ID_HIGH_2;
        }
    }

    /* JADX INFO: renamed from: com.here.odnp.posclient.upload.JobUploadStrategy$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority;

        static {
            int[] iArr = new int[UploadPriority.values().length];
            $SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority = iArr;
            try {
                iArr[UploadPriority.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[UploadPriority.WAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[UploadPriority.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[UploadPriority.MEDIUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[UploadPriority.HIGH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private JobUploadStrategy() {
    }

    public static JobUploadStrategy getUploadScheduler() {
        if (mSchedulerInstance == null) {
            synchronized (mLock) {
                if (mSchedulerInstance == null) {
                    mSchedulerInstance = new JobUploadStrategy();
                }
            }
        }
        return mSchedulerInstance;
    }

    public void schedule(Context context, UploadPriority uploadPriority, long j, int i) {
        if (uploadPriority == UploadPriority.WAIT && i < 1) {
            scheduleJob(context, UploadPriority.LOW, j, 0);
        } else {
            scheduleJob(context, uploadPriority, j, i);
        }
    }

    @Override // com.here.odnp.posclient.upload.IUploadScheduler
    public void schedule(Context context, int i) {
        if (i < 1) {
            scheduleJob(context, UploadPriority.LOW, 0L, 0);
        } else {
            scheduleJob(context, UploadPriority.WAIT, 0L, i);
        }
    }

    @Override // com.here.odnp.posclient.upload.IUploadScheduler
    public void dataUploaded(Context context) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            JobInfo currentJobInfo = getCurrentJobInfo(context, jobScheduler);
            if (currentJobInfo != null) {
                this.mActiveJobExtra = UploadJobExtras.parseJobExtras(currentJobInfo);
            } else {
                this.mActiveJobExtra = null;
            }
        }
    }

    private void scheduleJob(Context context, UploadPriority uploadPriority, long j, int i) {
        JobInfo jobInfo;
        long uploadFlags;
        long j2;
        UploadPriority uploadPriority2 = uploadPriority;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        JobInfo currentJobInfo = getCurrentJobInfo(context, jobScheduler);
        UploadJobExtras jobExtras = UploadJobExtras.parseJobExtras(currentJobInfo);
        long millis = TimeUnit.SECONDS.toMillis(i);
        if (this.mActiveJobExtra != null && jobExtras.updateTime() == this.mActiveJobExtra.updateTime()) {
            jobInfo = null;
        } else {
            if (jobExtras.getPriority() != UploadPriority.UNDEFINED && !uploadPriority2.higherPriority(jobExtras.getPriority())) {
                if (rescheduleJob(context, jobExtras, false, false, 0, millis) && currentJobInfo != null) {
                    jobScheduler.cancel(currentJobInfo.getId());
                }
                this.mActiveJobExtra = null;
                return;
            }
            jobInfo = currentJobInfo;
        }
        if (uploadPriority2 == UploadPriority.UNDEFINED) {
            uploadPriority2 = UploadPriority.WAIT;
        }
        UploadPriority uploadPriority3 = uploadPriority2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jobInfo != null) {
            long jCreateTime = jobExtras.createTime();
            uploadFlags = jobExtras.getUploadFlags();
            j2 = jCreateTime;
        } else {
            uploadFlags = j;
            j2 = jElapsedRealtime;
        }
        if (callPlatformScheduler(jobScheduler, buildJob(context, currentJobInfo, new UploadJobExtras(uploadPriority3, uploadFlags, j2, jElapsedRealtime, i)))) {
            Log.d(TAG, "scheduleJob: Priority %s", uploadPriority3.toString());
            if (jobExtras.getPriority() != UploadPriority.UNDEFINED && jobInfo != null) {
                Log.d(TAG, "scheduleJob: Cancel priority %s", jobExtras.getPriority().toString());
                jobScheduler.cancel(jobInfo.getId());
            }
        } else {
            Log.d(TAG, "scheduleJob: Failed", new Object[0]);
        }
        this.mActiveJobExtra = null;
    }

    public boolean rescheduleJob(Context context, UploadJobExtras uploadJobExtras, boolean z, boolean z2, int i, long j) {
        int seconds;
        UploadPriority uploadPriorityNextPriority;
        JobInfo jobInfoBuildJob;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        checkTimestamps(uploadJobExtras, jElapsedRealtime);
        long remainingTime = getRemainingTime(uploadJobExtras, jElapsedRealtime, i);
        JobInfo currentJobInfo = getCurrentJobInfo(context, jobScheduler);
        if (z) {
            uploadPriorityNextPriority = nextPriority(uploadJobExtras.getPriority());
            jobInfoBuildJob = buildJob(context, currentJobInfo, new UploadJobExtras(uploadPriorityNextPriority, uploadJobExtras, SystemClock.elapsedRealtime(), 0));
        } else {
            long minLatency = getMinLatency(i);
            if (minLatency >= remainingTime) {
                UploadPriority uploadPriorityNextPriority2 = nextPriority(uploadJobExtras.getPriority());
                jElapsedRealtime += remainingTime;
                if (minLatency > uploadPriorityNextPriority2.maxRunTime) {
                    minLatency = uploadPriorityNextPriority2.maxRunTime;
                }
                seconds = (int) TimeUnit.MILLISECONDS.toSeconds(minLatency);
                uploadPriorityNextPriority = uploadPriorityNextPriority2;
            } else {
                if (!z2 && uploadJobExtras.getPriority() == UploadPriority.WAIT) {
                    long remainingWaitTime = getRemainingWaitTime(jElapsedRealtime, uploadJobExtras);
                    Log.d(TAG, "rescheduleJob: Remaining time %d minutes, requested %d minutes", Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(remainingWaitTime)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j)));
                    if (remainingWaitTime > TimeUnit.MINUTES.toMillis(2L) + j) {
                        UploadPriority uploadPriority = UploadPriority.WAIT;
                        seconds = (int) TimeUnit.MILLISECONDS.toSeconds(j);
                        uploadPriorityNextPriority = uploadPriority;
                    }
                }
                return false;
            }
            jobInfoBuildJob = buildJob(context, currentJobInfo, new UploadJobExtras(uploadPriorityNextPriority, uploadJobExtras, jElapsedRealtime, seconds));
        }
        boolean zCallPlatformScheduler = callPlatformScheduler(jobScheduler, jobInfoBuildJob);
        Log.d(TAG, "rescheduleJob: Priority %s (%b)", uploadPriorityNextPriority.toString(), Boolean.valueOf(zCallPlatformScheduler));
        return zCallPlatformScheduler;
    }

    private JobInfo buildJob(Context context, JobInfo jobInfo, UploadJobExtras uploadJobExtras) {
        ComponentName componentName = getComponentName(context);
        UploadPriority priority = uploadJobExtras.getPriority();
        JobInfo.Builder builder = new JobInfo.Builder(priority.getNextJobScheduleId(jobInfo), componentName);
        builder.setExtras(uploadJobExtras.getBundle());
        setJobCriteria(builder, priority, TimeUnit.SECONDS.toMillis(uploadJobExtras.minLatency()));
        setBackOffCriteria(priority, builder);
        return buildJob_v26(context, builder);
    }

    private JobInfo buildJob_v21(JobInfo.Builder builder) {
        return builder.build();
    }

    private JobInfo buildJob_v23(Context context, JobInfo.Builder builder) {
        addPersistent(context, builder);
        return builder.build();
    }

    private JobInfo buildJob_v26(Context context, JobInfo.Builder builder) {
        addPersistent(context, builder);
        builder.setRequiresBatteryNotLow(true);
        return builder.build();
    }

    private void addPersistent(Context context, JobInfo.Builder builder) {
        if (context.checkSelfPermission("android.permission.RECEIVE_BOOT_COMPLETED") == 0) {
            builder.setPersisted(true);
        }
    }

    private void setBackOffCriteria(UploadPriority uploadPriority, JobInfo.Builder builder) {
        if (uploadPriority == UploadPriority.HIGH) {
            builder.setRequiresDeviceIdle(false);
            builder.setBackoffCriteria(INITIAL_BACKOFF_MILLIS, 1);
        } else {
            builder.setRequiresDeviceIdle(true);
        }
    }

    private void setJobCriteria(JobInfo.Builder builder, UploadPriority uploadPriority, long j) {
        int i = AnonymousClass1.$SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[uploadPriority.ordinal()];
        if (i == 1) {
            throw new IllegalStateException();
        }
        if (i == 2) {
            builder.setRequiredNetworkType(2).setRequiresCharging(true).setOverrideDeadline(DEADLINE_LOW_PRIORITY + j).setMinimumLatency(j);
            return;
        }
        if (i == 3) {
            builder.setRequiredNetworkType(2).setRequiresCharging(true).setOverrideDeadline(DEADLINE_LOW_PRIORITY + j).setMinimumLatency(j);
            return;
        }
        if (i == 4) {
            setNotRoamingNetwork(builder);
            builder.setRequiresCharging(true).setOverrideDeadline(DEADLINE_MEDIUM_PRIORITY + j).setMinimumLatency(j);
        } else {
            if (i != 5) {
                return;
            }
            setNotRoamingNetwork(builder);
            builder.setRequiresCharging(false).setOverrideDeadline(DEADLINE_HIGH_PRIORITY + j).setMinimumLatency(j);
        }
    }

    private void setNotRoamingNetwork(JobInfo.Builder builder) {
        builder.setEstimatedNetworkBytes(0L, 100000L);
        NetworkRequest.Builder builder2 = new NetworkRequest.Builder();
        builder2.addCapability(12);
        builder2.addCapability(16);
        builder2.removeCapability(15);
        builder2.addCapability(18);
        builder.setRequiredNetwork(builder2.build());
    }

    private ComponentName getComponentName(Context context) {
        return new ComponentName(context, "com.here.services.internal.UploadService");
    }

    private UploadPriority nextPriority(UploadPriority uploadPriority) {
        int i = AnonymousClass1.$SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[uploadPriority.ordinal()];
        if (i == 1) {
            return UploadPriority.WAIT;
        }
        if (i == 2) {
            return UploadPriority.MEDIUM;
        }
        if (i == 3) {
            return UploadPriority.MEDIUM;
        }
        if (i == 4) {
            return UploadPriority.HIGH;
        }
        if (i == 5) {
            return UploadPriority.HIGH;
        }
        Log.d("JobUploadStrategy", "Illegal parameter", new Object[0]);
        return UploadPriority.UNDEFINED;
    }

    static long getRemainingTime(UploadJobExtras uploadJobExtras, long j, int i) {
        long j2;
        long j3;
        long j4;
        long jUpdateTime = j - uploadJobExtras.updateTime();
        long minTotalLatency = getMinTotalLatency(i);
        long millis = TimeUnit.SECONDS.toMillis(uploadJobExtras.minLatency());
        int i2 = AnonymousClass1.$SwitchMap$com$here$odnp$posclient$upload$JobUploadStrategy$UploadPriority[uploadJobExtras.getPriority().ordinal()];
        if (i2 != 2) {
            if (i2 == 3) {
                j4 = DEADLINE_LOW_PRIORITY;
                j2 = j4 - jUpdateTime;
            } else if (i2 == 4) {
                long j5 = DEADLINE_MEDIUM_PRIORITY;
                j2 = j5 - jUpdateTime;
                j3 = (DEADLINE_LOW_PRIORITY + j5) - minTotalLatency;
            } else if (i2 == 5) {
                long j6 = DEADLINE_HIGH_PRIORITY;
                j2 = j6 - jUpdateTime;
                j4 = j6 + DEADLINE_LOW_PRIORITY + DEADLINE_MEDIUM_PRIORITY;
            } else {
                Log.e(TAG, "Illegal value for priority: %s", uploadJobExtras.getPriority().toString());
                j2 = 0;
                j3 = 0;
            }
            j3 = j4 - minTotalLatency;
        } else {
            long j7 = DEADLINE_LOW_PRIORITY;
            j2 = (j7 + millis) - jUpdateTime;
            j3 = (j7 + millis) - minTotalLatency;
        }
        if (j2 < j3) {
            if (j2 > 0) {
                return j2;
            }
            return 0L;
        }
        if (j3 > 0) {
            return j3;
        }
        return 0L;
    }

    private static long getRemainingWaitTime(long j, UploadJobExtras uploadJobExtras) {
        return TimeUnit.SECONDS.toMillis(uploadJobExtras.minLatency()) - (j - uploadJobExtras.updateTime());
    }

    static long getMinLatency(int i) {
        int i2;
        if (i > 9) {
            i2 = 512;
        } else {
            i2 = i > 0 ? 1 << (i - 1) : 0;
        }
        return INITIAL_BACKOFF_MILLIS * ((long) i2);
    }

    private static long getMinTotalLatency(int i) {
        if (i > 0) {
            return getMinLatency(i + 1) - INITIAL_BACKOFF_MILLIS;
        }
        return 0L;
    }

    private void checkTimestamps(UploadJobExtras uploadJobExtras, long j) {
        if (j < uploadJobExtras.updateTime()) {
            Log.d(TAG, "Device reboot detected", new Object[0]);
            uploadJobExtras.resetCreateTime();
            uploadJobExtras.resetUpdateTime();
        }
    }

    private JobInfo getCurrentJobInfo(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        ComponentName componentName = getComponentName(context);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                return jobInfo;
            }
        }
        return null;
    }

    private boolean callPlatformScheduler(JobScheduler jobScheduler, JobInfo jobInfo) {
        try {
            return jobScheduler.schedule(jobInfo) == 1;
        } catch (Exception e) {
            Log.e(TAG, "Failed to call jobScheduler: %s", e.getMessage());
            return false;
        }
    }
}
