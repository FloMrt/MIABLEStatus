package com.here.odnp.posclient.upload;

import android.app.job.JobInfo;
import android.os.PersistableBundle;

/* JADX INFO: loaded from: classes4.dex */
public class UploadJobExtras {
    private static final String JOB_EXTRA_CREATE_TIME = "createTime";
    private static final String JOB_EXTRA_FLAGS = "flags";
    private static final String JOB_EXTRA_MIN_LATENCY = "minLatency";
    private static final String JOB_EXTRA_PRIORITY = "priority";
    private static final String JOB_EXTRA_UPDATE_TIME = "updateTime";
    private long mCreateTime;
    private int mMinLatencySecs;
    private JobUploadStrategy.UploadPriority mPriority;
    private long mUpdateTime;
    private long mUploadFlags;

    private UploadJobExtras() {
    }

    public UploadJobExtras(JobUploadStrategy.UploadPriority uploadPriority, long j, long j2, long j3, int i) {
        this.mPriority = uploadPriority;
        this.mUploadFlags = j;
        this.mCreateTime = j2;
        this.mUpdateTime = j3;
        this.mMinLatencySecs = i;
    }

    UploadJobExtras(JobUploadStrategy.UploadPriority uploadPriority, UploadJobExtras uploadJobExtras, long j, int i) {
        this.mPriority = uploadPriority;
        this.mUploadFlags = uploadJobExtras.mUploadFlags;
        this.mCreateTime = uploadJobExtras.mCreateTime;
        this.mUpdateTime = j;
        this.mMinLatencySecs = i;
    }

    public static UploadJobExtras parseJobExtras(JobInfo jobInfo) {
        if (jobInfo != null) {
            return parseJobExtras(jobInfo.getExtras());
        }
        UploadJobExtras uploadJobExtras = new UploadJobExtras();
        uploadJobExtras.mPriority = JobUploadStrategy.UploadPriority.UNDEFINED;
        return uploadJobExtras;
    }

    public static UploadJobExtras parseJobExtras(PersistableBundle persistableBundle) {
        UploadJobExtras uploadJobExtras = new UploadJobExtras();
        uploadJobExtras.mPriority = JobUploadStrategy.UploadPriority.getPriorityByInt(persistableBundle.getInt("priority"));
        uploadJobExtras.mUploadFlags = persistableBundle.getLong(JOB_EXTRA_FLAGS);
        uploadJobExtras.mCreateTime = persistableBundle.getLong(JOB_EXTRA_CREATE_TIME);
        uploadJobExtras.mUpdateTime = persistableBundle.getLong(JOB_EXTRA_UPDATE_TIME);
        uploadJobExtras.mMinLatencySecs = persistableBundle.getInt(JOB_EXTRA_MIN_LATENCY);
        return uploadJobExtras;
    }

    public JobUploadStrategy.UploadPriority getPriority() {
        return this.mPriority;
    }

    public long createTime() {
        return this.mCreateTime;
    }

    void resetCreateTime() {
        this.mCreateTime = 0L;
    }

    public long updateTime() {
        return this.mUpdateTime;
    }

    void resetUpdateTime() {
        this.mUpdateTime = 0L;
    }

    public int minLatency() {
        return this.mMinLatencySecs;
    }

    public long getUploadFlags() {
        return this.mUploadFlags;
    }

    PersistableBundle getBundle() {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("priority", this.mPriority.getValue());
        persistableBundle.putLong(JOB_EXTRA_FLAGS, this.mUploadFlags);
        persistableBundle.putLong(JOB_EXTRA_CREATE_TIME, this.mCreateTime);
        persistableBundle.putLong(JOB_EXTRA_UPDATE_TIME, this.mUpdateTime);
        persistableBundle.putInt(JOB_EXTRA_MIN_LATENCY, this.mMinLatencySecs);
        return persistableBundle;
    }
}
