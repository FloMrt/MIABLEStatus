package com.facebook.gamingservices.internal;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: TournamentScoreType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/gamingservices/internal/TournamentScoreType;", "", "(Ljava/lang/String;I)V", "NUMERIC", "TIME", "facebook-gamingservices_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum TournamentScoreType {
    NUMERIC,
    TIME;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static TournamentScoreType[] valuesCustom() {
        TournamentScoreType[] tournamentScoreTypeArrValuesCustom = values();
        return (TournamentScoreType[]) Arrays.copyOf(tournamentScoreTypeArrValuesCustom, tournamentScoreTypeArrValuesCustom.length);
    }
}
