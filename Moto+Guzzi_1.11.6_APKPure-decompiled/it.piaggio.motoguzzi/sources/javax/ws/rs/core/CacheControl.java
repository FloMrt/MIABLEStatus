package javax.ws.rs.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ws.rs.ext.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public class CacheControl {
    private static final RuntimeDelegate.HeaderDelegate<CacheControl> HEADER_DELEGATE = RuntimeDelegate.getInstance().createHeaderDelegate(CacheControl.class);
    private Map<String, String> cacheExtension;
    private List<String> noCacheFields;
    private List<String> privateFields;
    private int maxAge = -1;
    private int sMaxAge = -1;
    private boolean privateFlag = false;
    private boolean noCache = false;
    private boolean noStore = false;
    private boolean noTransform = true;
    private boolean mustRevalidate = false;
    private boolean proxyRevalidate = false;

    public static CacheControl valueOf(String str) throws IllegalArgumentException {
        return HEADER_DELEGATE.fromString(str);
    }

    public boolean isMustRevalidate() {
        return this.mustRevalidate;
    }

    public void setMustRevalidate(boolean z) {
        this.mustRevalidate = z;
    }

    public boolean isProxyRevalidate() {
        return this.proxyRevalidate;
    }

    public void setProxyRevalidate(boolean z) {
        this.proxyRevalidate = z;
    }

    public int getMaxAge() {
        return this.maxAge;
    }

    public void setMaxAge(int i) {
        this.maxAge = i;
    }

    public int getSMaxAge() {
        return this.sMaxAge;
    }

    public void setSMaxAge(int i) {
        this.sMaxAge = i;
    }

    public List<String> getNoCacheFields() {
        if (this.noCacheFields == null) {
            this.noCacheFields = new ArrayList();
        }
        return this.noCacheFields;
    }

    public void setNoCache(boolean z) {
        this.noCache = z;
    }

    public boolean isNoCache() {
        return this.noCache;
    }

    public boolean isPrivate() {
        return this.privateFlag;
    }

    public List<String> getPrivateFields() {
        if (this.privateFields == null) {
            this.privateFields = new ArrayList();
        }
        return this.privateFields;
    }

    public void setPrivate(boolean z) {
        this.privateFlag = z;
    }

    public boolean isNoTransform() {
        return this.noTransform;
    }

    public void setNoTransform(boolean z) {
        this.noTransform = z;
    }

    public boolean isNoStore() {
        return this.noStore;
    }

    public void setNoStore(boolean z) {
        this.noStore = z;
    }

    public Map<String, String> getCacheExtension() {
        if (this.cacheExtension == null) {
            this.cacheExtension = new HashMap();
        }
        return this.cacheExtension;
    }

    public String toString() {
        return HEADER_DELEGATE.toString(this);
    }

    public int hashCode() {
        int i = (287 + (this.privateFlag ? 1 : 0)) * 41;
        List<String> list = this.privateFields;
        int iHashCode = (((i + (list != null ? list.hashCode() : 0)) * 41) + (this.noCache ? 1 : 0)) * 41;
        List<String> list2 = this.noCacheFields;
        int iHashCode2 = (((((((((((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 41) + (this.noStore ? 1 : 0)) * 41) + (this.noTransform ? 1 : 0)) * 41) + (this.mustRevalidate ? 1 : 0)) * 41) + (this.proxyRevalidate ? 1 : 0)) * 41) + this.maxAge) * 41) + this.sMaxAge) * 41;
        Map<String, String> map = this.cacheExtension;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CacheControl cacheControl = (CacheControl) obj;
        if (this.privateFlag != cacheControl.privateFlag) {
            return false;
        }
        List<String> list = this.privateFields;
        List<String> list2 = cacheControl.privateFields;
        if ((list != list2 && (list == null || !list.equals(list2))) || this.noCache != cacheControl.noCache) {
            return false;
        }
        List<String> list3 = this.noCacheFields;
        List<String> list4 = cacheControl.noCacheFields;
        if ((list3 != list4 && (list3 == null || !list3.equals(list4))) || this.noStore != cacheControl.noStore || this.noTransform != cacheControl.noTransform || this.mustRevalidate != cacheControl.mustRevalidate || this.proxyRevalidate != cacheControl.proxyRevalidate || this.maxAge != cacheControl.maxAge || this.sMaxAge != cacheControl.sMaxAge) {
            return false;
        }
        Map<String, String> map = this.cacheExtension;
        Map<String, String> map2 = cacheControl.cacheExtension;
        if (map != map2) {
            return map != null && map.equals(map2);
        }
        return true;
    }
}
