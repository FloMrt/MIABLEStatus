package com.piaggio.bike.data.backupdata.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BackupStrategy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "", "<init>", "()V", "All", "GarageOnly", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy$All;", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy$GarageOnly;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BackupStrategy {
    public /* synthetic */ BackupStrategy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: BackupStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/backupdata/model/BackupStrategy$All;", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class All extends BackupStrategy {
        public static final All INSTANCE = new All();

        private All() {
            super(null);
        }
    }

    private BackupStrategy() {
    }

    /* JADX INFO: compiled from: BackupStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/backupdata/model/BackupStrategy$GarageOnly;", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GarageOnly extends BackupStrategy {
        public static final GarageOnly INSTANCE = new GarageOnly();

        private GarageOnly() {
            super(null);
        }
    }
}
