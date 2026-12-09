package com.dquid.sdk.core;

import com.dquid.sdk.utils.DQLog;

/* JADX INFO: loaded from: classes.dex */
class DQV2ProtocolManagerState {
    private static final String TAG = "DQV2ProtocolManagerState";
    DQV2ProtocolManager mProtocolManager;

    DQV2ProtocolManagerState(DQV2ProtocolManager dQV2ProtocolManager) {
        this.mProtocolManager = dQV2ProtocolManager;
    }

    boolean onConnectionEstablished() {
        return thisStateDoesntSupportTheMethod();
    }

    boolean onDisconnectionOccurred() {
        return thisStateDoesntSupportTheMethod();
    }

    boolean onAckReceived(AckMessage ackMessage) {
        return thisStateDoesntHandleTheMessage(ackMessage);
    }

    boolean onNakReceived(NakMessage nakMessage) {
        return thisStateDoesntHandleTheMessage(nakMessage);
    }

    boolean onCloseReceived(CloseMessage closeMessage) {
        this.mProtocolManager.sendMessage(new CloseMessage());
        this.mProtocolManager.setState(new IdleState(this.mProtocolManager));
        return true;
    }

    boolean onCiaoReceived(CiaoMessage ciaoMessage) {
        return thisStateDoesntHandleTheMessage(ciaoMessage);
    }

    boolean onTimeoutWaitingForCiao() {
        return thisStateDoesntSupportTheMethod();
    }

    boolean onAuthCapaRepReceived(AuthCapaRepMessage authCapaRepMessage) {
        return thisStateDoesntHandleTheMessage(authCapaRepMessage);
    }

    boolean onTimeoutWaitingForAuthCapaRep() {
        return thisStateDoesntSupportTheMethod();
    }

    boolean onAuthRepReceived(AuthRepMessage authRepMessage) {
        return thisStateDoesntHandleTheMessage(authRepMessage);
    }

    boolean onAuthExtraReceived(AuthExtraMessage authExtraMessage) {
        return thisStateDoesntHandleTheMessage(authExtraMessage);
    }

    boolean onSupportedChRepReceived(SupportedChRepMessage supportedChRepMessage) {
        return thisStateDoesntHandleTheMessage(supportedChRepMessage);
    }

    boolean onTimeoutWaitingForSupportedChRep() {
        return thisStateDoesntSupportTheMethod();
    }

    boolean sendConfigRequest(ChConfigMessage chConfigMessage) {
        return thisStateDoesntHandleTheMessage(chConfigMessage);
    }

    boolean onChConfigRepReceived(ChConfigMessage chConfigMessage) {
        return thisStateDoesntHandleTheMessage(chConfigMessage);
    }

    boolean onChConfigNakReceived(ChConfigMessage chConfigMessage) {
        return thisStateDoesntHandleTheMessage(chConfigMessage);
    }

    boolean onTimeoutWaitingForChConfigRep(ChConfigMessage chConfigMessage) {
        return thisStateDoesntHandleTheMessage(chConfigMessage);
    }

    boolean onValueUpdated(ValueUpdatedMessage valueUpdatedMessage) {
        return thisStateDoesntHandleTheMessage(valueUpdatedMessage);
    }

    boolean onTimeBufferedValueUpdated(TimeBufferedDataRequestMessage timeBufferedDataRequestMessage) {
        return thisStateDoesntHandleTheMessage(timeBufferedDataRequestMessage);
    }

    boolean onFastStructuredUpdate(FastStructuredDataMessage fastStructuredDataMessage) {
        return thisStateDoesntHandleTheMessage(fastStructuredDataMessage);
    }

    boolean sendDataMessage(DQV2Message dQV2Message) {
        return thisStateDoesntHandleTheMessage(dQV2Message);
    }

    private boolean thisStateDoesntHandleTheMessage(DQV2Message dQV2Message) {
        DQLog.e(2, TAG, "DQV2ProtocolState {} doesn't handle {}", getClass().getSimpleName(), Short.valueOf(dQV2Message.mid));
        return false;
    }

    private boolean thisStateDoesntSupportTheMethod() {
        DQLog.e(2, TAG, "DQV2ProtocolState {} doesn't handle this method", getClass().getSimpleName());
        return false;
    }
}
