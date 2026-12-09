package com.here.sdk.search;

import com.here.sdk.core.threading.TaskHandle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
interface EVSearchInterface {
    TaskHandle search(List<String> list, EVSearchCallbackInternal eVSearchCallbackInternal);
}
