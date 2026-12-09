package com.here.sdk.search;

import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCoordinates;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class W3WSquare {
    public GeoCoordinates coordinates;
    public String countryCode = null;
    public String languageCode;
    public GeoBox square;
    public String words;

    public W3WSquare(GeoBox geoBox, GeoCoordinates geoCoordinates, String str, String str2) {
        this.square = geoBox;
        this.coordinates = geoCoordinates;
        this.words = str;
        this.languageCode = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof W3WSquare)) {
            return false;
        }
        W3WSquare w3WSquare = (W3WSquare) obj;
        return Objects.equals(this.square, w3WSquare.square) && Objects.equals(this.coordinates, w3WSquare.coordinates) && Objects.equals(this.words, w3WSquare.words) && Objects.equals(this.languageCode, w3WSquare.languageCode) && Objects.equals(this.countryCode, w3WSquare.countryCode);
    }

    public int hashCode() {
        GeoBox geoBox = this.square;
        int iHashCode = (217 + (geoBox != null ? geoBox.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates = this.coordinates;
        int iHashCode2 = (iHashCode + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        String str = this.words;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.languageCode;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.countryCode;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }
}
