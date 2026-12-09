package com.google.firebase.concurrent;

import androidx.activity.OnBackPressedCallback$$ExternalSyntheticThrowIAE2;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface PausableExecutorService extends ExecutorService, PausableExecutor, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        OnBackPressedCallback$$ExternalSyntheticThrowIAE2.m((ExecutorService) this);
    }
}
