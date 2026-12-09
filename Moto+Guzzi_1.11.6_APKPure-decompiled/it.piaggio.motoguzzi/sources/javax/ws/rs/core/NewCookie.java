package javax.ws.rs.core;

import javax.ws.rs.ext.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public class NewCookie extends Cookie {
    public static final int DEFAULT_MAX_AGE = -1;
    private static final RuntimeDelegate.HeaderDelegate<NewCookie> delegate = RuntimeDelegate.getInstance().createHeaderDelegate(NewCookie.class);
    private String comment;
    private int maxAge;
    private boolean secure;

    public NewCookie(String str, String str2) {
        super(str, str2);
        this.comment = null;
        this.maxAge = -1;
        this.secure = false;
    }

    public NewCookie(String str, String str2, String str3, String str4, String str5, int i, boolean z) {
        super(str, str2, str3, str4);
        this.comment = str5;
        this.maxAge = i;
        this.secure = z;
    }

    public NewCookie(String str, String str2, String str3, String str4, int i, String str5, int i2, boolean z) {
        super(str, str2, str3, str4, i);
        this.comment = str5;
        this.maxAge = i2;
        this.secure = z;
    }

    public NewCookie(Cookie cookie) {
        super(cookie == null ? null : cookie.getName(), cookie == null ? null : cookie.getValue(), cookie == null ? null : cookie.getPath(), cookie == null ? null : cookie.getDomain(), cookie == null ? 1 : cookie.getVersion());
        this.comment = null;
        this.maxAge = -1;
        this.secure = false;
    }

    public NewCookie(Cookie cookie, String str, int i, boolean z) {
        this(cookie);
        this.comment = str;
        this.maxAge = i;
        this.secure = z;
    }

    public static NewCookie valueOf(String str) throws IllegalArgumentException {
        return delegate.fromString(str);
    }

    public String getComment() {
        return this.comment;
    }

    public int getMaxAge() {
        return this.maxAge;
    }

    public boolean isSecure() {
        return this.secure;
    }

    public Cookie toCookie() {
        return new Cookie(getName(), getValue(), getPath(), getDomain(), getVersion());
    }

    @Override // javax.ws.rs.core.Cookie
    public String toString() {
        return delegate.toString(this);
    }

    @Override // javax.ws.rs.core.Cookie
    public int hashCode() {
        int iHashCode = super.hashCode() * 59;
        String str = this.comment;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 59) + this.maxAge) * 59) + (this.secure ? 1 : 0);
    }

    @Override // javax.ws.rs.core.Cookie
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NewCookie newCookie = (NewCookie) obj;
        if (getName() != newCookie.getName() && (getName() == null || !getName().equals(newCookie.getName()))) {
            return false;
        }
        if ((getValue() != newCookie.getValue() && (getValue() == null || !getValue().equals(newCookie.getValue()))) || getVersion() != newCookie.getVersion()) {
            return false;
        }
        if (getPath() != newCookie.getPath() && (getPath() == null || !getPath().equals(newCookie.getPath()))) {
            return false;
        }
        if (getDomain() != newCookie.getDomain() && (getDomain() == null || !getDomain().equals(newCookie.getDomain()))) {
            return false;
        }
        String str = this.comment;
        String str2 = newCookie.comment;
        return (str == str2 || (str != null && str.equals(str2))) && this.maxAge == newCookie.maxAge && this.secure == newCookie.secure;
    }
}
