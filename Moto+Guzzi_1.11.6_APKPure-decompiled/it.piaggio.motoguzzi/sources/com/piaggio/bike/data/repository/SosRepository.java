package com.piaggio.bike.data.repository;

import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.ui.sos.model.SosUserProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SosRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&JI\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H&J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H&J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H&J0\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u0007H&J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J:\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H&J>\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H&J \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H&J.\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H&J\u0016\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\u0010\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0005H&J\u0010\u0010,\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u0007H&J\u0010\u0010-\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0005H&J\u0010\u0010.\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0005H&J\u0010\u0010/\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0005H&¨\u00060À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/repository/SosRepository;", "", "getConnectionsRemote", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "brand", "", "observeConnectionsLocal", "getConnectionRemote", "email", PluginAuthEventDef.ADD_CONNECTION, "fullName", "phoneNumber", "relationship", "primaryContact", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/coroutines/flow/Flow;", "deleteConnection", "id", "acceptConnection", "connectionId", "declineConnection", "togglePrimaryConnection", "getSosUserProfile", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;", "createSosUserProfile", "playerId", "preferredLanguage", "updateSosUserProfile", "logoutSosUserProfile", "reportFall", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "lat", "", "lng", "(Ljava/lang/String;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markSafe", "fallId", "insertConnectionsLocal", "", "sosConnections", "insertConnectionLocal", "connection", "deleteConnectionLocal", "acceptConnectionLocal", "declineConnectionLocal", "togglePrimaryConnectionLocal", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SosRepository {
    Flow<Boolean> acceptConnection(String brand, String connectionId);

    void acceptConnectionLocal(SosConnection connection);

    Flow<SosConnection> addConnection(String brand, String fullName, String email, String phoneNumber, String relationship, Boolean primaryContact);

    Flow<SosUserProfile> createSosUserProfile(String brand, String email, String fullName, String playerId, String preferredLanguage);

    Flow<Boolean> declineConnection(String brand, String connectionId);

    void declineConnectionLocal(SosConnection connection);

    Flow<Boolean> deleteConnection(String brand, String id);

    void deleteConnectionLocal(String connectionId);

    Flow<SosConnection> getConnectionRemote(String brand, String email);

    Flow<List<SosConnection>> getConnectionsRemote(String brand);

    Flow<SosUserProfile> getSosUserProfile(String brand);

    void insertConnectionLocal(SosConnection connection);

    void insertConnectionsLocal(List<SosConnection> sosConnections);

    Flow<SosUserProfile> logoutSosUserProfile(String brand, String playerId);

    Flow<Boolean> markSafe(String brand, String fallId);

    Flow<List<SosConnection>> observeConnectionsLocal();

    Object reportFall(String str, double d, double d2, String str2, Continuation<? super SosEvent> continuation);

    Flow<SosConnection> togglePrimaryConnection(String brand, String connectionId, boolean primaryContact, String phoneNumber);

    void togglePrimaryConnectionLocal(SosConnection connection);

    Flow<SosUserProfile> updateSosUserProfile(String brand, String email, String fullName, String playerId, String preferredLanguage);
}
