package com.piaggio.bike.data.sos;

import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.piaggio.bike.data.sos.model.SosSendingEventState;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.model.SosEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SosManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0005\u001a\u00020\u0004H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\b\u001a\u00020\tH&JA\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0012\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\tH&J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0015\u001a\u00020\u0007H&J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0015\u001a\u00020\u0007H&J(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\tH&J\b\u0010\u0019\u001a\u00020\u0004H&J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001c\u001a\u00020\tH&J\b\u0010\u001d\u001a\u00020\u0004H&J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H&J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010#\u001a\u00020\tH&J\u0016\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010%0\u0003H&J\u0016\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010%0\u0003H&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u00032\u0006\u0010\u001c\u001a\u00020\tH&J\u0014\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0%0\u0003H&J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0003H&J\u0014\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0%0\u0003H&J\b\u0010+\u001a\u00020\u0004H&J0\u0010,\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010-\u001a\u0004\u0018\u00010\t2\b\u0010.\u001a\u0004\u0018\u00010\tH&J\u0012\u0010/\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\tH&¨\u00060À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/sos/SosManager;", "", "getConnections", "Lkotlinx/coroutines/flow/Flow;", "", "getConnectionsInternal", "getConnection", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "email", "", PluginAuthEventDef.ADD_CONNECTION, "fullName", "phoneNumber", "relationship", "primaryContact", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/coroutines/flow/Flow;", "deleteConnection", "connectionId", "deleteConnectionLocal", "acceptConnection", "connection", "declineConnection", "togglePrimaryConnection", "deleteRequest", "startTimerSendingEvent", "sendSosEvent", "markSosSafe", "eventId", "cancelSendingEvent", "onReceiveSosEvent", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "onUpdateSosEvent", "ignoreReceivingEvent", "senderEmail", "getConnectionObserver", "", "getRequestObserver", "getSosReceivingEventObserver", "getSosSendingEventObserver", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "getSosPendingSendingEventObserver", "clearSosEventSession", "createSosUserProfile", "playerId", "preferredLanguage", PluginAuthEventDef.LOGOUT, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SosManager {
    Flow<Unit> acceptConnection(SosConnection connection);

    Flow<Unit> addConnection(String fullName, String email, String phoneNumber, String relationship, Boolean primaryContact);

    void cancelSendingEvent();

    void clearSosEventSession();

    void createSosUserProfile(String email, String fullName, String playerId, String preferredLanguage);

    Flow<Unit> declineConnection(SosConnection connection);

    Flow<Boolean> deleteConnection(String connectionId);

    void deleteConnectionLocal(String connectionId);

    Flow<Unit> deleteRequest(String connectionId);

    Flow<SosConnection> getConnection(String email);

    Flow<List<SosConnection>> getConnectionObserver();

    Flow<Unit> getConnections();

    void getConnectionsInternal();

    Flow<List<SosConnection>> getRequestObserver();

    Flow<List<SosEvent>> getSosPendingSendingEventObserver();

    Flow<List<SosEvent>> getSosReceivingEventObserver();

    Flow<SosEvent> getSosReceivingEventObserver(String eventId);

    Flow<SosSendingEventState> getSosSendingEventObserver();

    Flow<Unit> ignoreReceivingEvent(String senderEmail);

    void logout(String playerId);

    Flow<Unit> markSosSafe(String eventId);

    void onReceiveSosEvent(SosEvent sosEvent);

    void onUpdateSosEvent(SosEvent sosEvent);

    Flow<Unit> sendSosEvent();

    void startTimerSendingEvent();

    Flow<Unit> togglePrimaryConnection(String connectionId, boolean primaryContact, String phoneNumber);
}
