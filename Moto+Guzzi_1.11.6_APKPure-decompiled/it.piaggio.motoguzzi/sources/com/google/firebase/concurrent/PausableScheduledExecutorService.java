package com.google.firebase.concurrent;

import androidx.activity.OnBackPressedCallback$$ExternalSyntheticThrowIAE2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface PausableScheduledExecutorService extends ScheduledExecutorService, PausableExecutorService, AutoCloseable {
    @Override // com.google.firebase.concurrent.PausableExecutorService, java.lang.AutoCloseable
    /* synthetic */ default void close() {
        OnBackPressedCallback$$ExternalSyntheticThrowIAE2.m((ExecutorService) this);
    }
}
