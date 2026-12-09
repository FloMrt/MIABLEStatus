package com.here.sdk.core.engine;

import com.here.sdk.core.NetworkEndpoint;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
interface DnsChangedListener {
    void onDnsList(List<NetworkEndpoint> list);
}
