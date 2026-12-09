package com.here.sdk.trafficbroadcast;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface TMCServiceInterface {
    List<RDSEncryptionKey> getRDSEncryptionKeys(RDSEncryptionKeysRequest rDSEncryptionKeysRequest);

    List<Short> getTMCPreferredSids(TMCPreferredSidsRequest tMCPreferredSidsRequest);

    void requestTMCService(TMCServiceRequest tMCServiceRequest);
}
