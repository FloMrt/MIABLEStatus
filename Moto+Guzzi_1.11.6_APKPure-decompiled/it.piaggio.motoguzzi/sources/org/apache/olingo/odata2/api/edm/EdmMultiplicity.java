package org.apache.olingo.odata2.api.edm;

import com.facebook.appevents.AppEventsConstants;
import javax.ws.rs.core.MediaType;

/* JADX INFO: loaded from: classes5.dex */
public enum EdmMultiplicity {
    ZERO_TO_ONE("0..1"),
    MANY(MediaType.MEDIA_TYPE_WILDCARD),
    ONE(AppEventsConstants.EVENT_PARAM_VALUE_YES);

    private final String literal;

    EdmMultiplicity(String str) {
        this.literal = str;
    }

    public static EdmMultiplicity fromLiteral(String str) {
        for (EdmMultiplicity edmMultiplicity : values()) {
            if (edmMultiplicity.toString().equals(str)) {
                return edmMultiplicity;
            }
        }
        throw new IllegalArgumentException("Invalid literal " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.literal;
    }
}
