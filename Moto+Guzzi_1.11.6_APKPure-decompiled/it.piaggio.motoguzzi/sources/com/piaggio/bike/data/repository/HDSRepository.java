package com.piaggio.bike.data.repository;

import com.facebook.appevents.UserDataStore;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: HDSRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001Jn\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006H&JJ\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H&JJ\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/repository/HDSRepository;", "", "createContact", "Lkotlinx/coroutines/flow/Flow;", "", "contactID", "", "contactOrigin", "originDataLastChgUTCDateTime", "", "language", "firstName", UserDataStore.COUNTRY, "lastName", "emailAddress", "mobileNumber", "createAppInstalledInteraction", "communicationMedium", "deviceType", "interactionContactOrigin", "interactionTimeStampUTC", "interactionContactId", "interactionType", "itemOfInterest", "createNotificationViewedInteraction", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HDSRepository {
    Flow<Boolean> createAppInstalledInteraction(String communicationMedium, String deviceType, String interactionContactOrigin, long interactionTimeStampUTC, String interactionContactId, String interactionType, String itemOfInterest);

    Flow<Boolean> createContact(String contactID, String contactOrigin, long originDataLastChgUTCDateTime, String language, String firstName, String country, String lastName, String emailAddress, String mobileNumber);

    Flow<Boolean> createNotificationViewedInteraction(String communicationMedium, String deviceType, String interactionContactOrigin, long interactionTimeStampUTC, String interactionContactId, String interactionType, String itemOfInterest);

    /* JADX INFO: compiled from: HDSRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Flow createContact$default(HDSRepository hDSRepository, String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createContact");
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        if ((i & 128) != 0) {
            str7 = null;
        }
        if ((i & 256) != 0) {
            str8 = null;
        }
        return hDSRepository.createContact(str, str2, j, str3, str4, str5, str6, str7, str8);
    }

    static /* synthetic */ Flow createAppInstalledInteraction$default(HDSRepository hDSRepository, String str, String str2, String str3, long j, String str4, String str5, String str6, int i, Object obj) {
        if (obj == null) {
            return hDSRepository.createAppInstalledInteraction(str, str2, str3, j, str4, str5, (i & 64) != 0 ? null : str6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAppInstalledInteraction");
    }

    static /* synthetic */ Flow createNotificationViewedInteraction$default(HDSRepository hDSRepository, String str, String str2, String str3, long j, String str4, String str5, String str6, int i, Object obj) {
        if (obj == null) {
            return hDSRepository.createNotificationViewedInteraction(str, str2, str3, j, str4, str5, (i & 64) != 0 ? null : str6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createNotificationViewedInteraction");
    }
}
