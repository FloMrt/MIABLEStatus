package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.SubscriberMethod;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleSubscriberInfo extends AbstractSubscriberInfo {
    private final SubscriberMethodInfo[] methodInfos;

    public SimpleSubscriberInfo(Class cls, boolean z, SubscriberMethodInfo[] subscriberMethodInfoArr) {
        super(cls, null, z);
        this.methodInfos = subscriberMethodInfoArr;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:? -> B:17:0x002a). Please report as a decompilation issue!!! */
    @Override // org.greenrobot.eventbus.meta.SubscriberInfo
    public synchronized SubscriberMethod[] getSubscriberMethods() throws Throwable {
        SimpleSubscriberInfo simpleSubscriberInfo;
        try {
            int length = this.methodInfos.length;
            SubscriberMethod[] subscriberMethodArr = new SubscriberMethod[length];
            int i = 0;
            while (i < length) {
                SubscriberMethodInfo subscriberMethodInfo = this.methodInfos[i];
                simpleSubscriberInfo = this;
                try {
                    subscriberMethodArr[i] = simpleSubscriberInfo.createSubscriberMethod(subscriberMethodInfo.methodName, subscriberMethodInfo.eventType, subscriberMethodInfo.threadMode, subscriberMethodInfo.priority, subscriberMethodInfo.sticky);
                    i++;
                    this = simpleSubscriberInfo;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            }
            return subscriberMethodArr;
        } catch (Throwable th3) {
            th = th3;
            simpleSubscriberInfo = this;
            Throwable th4 = th;
            throw th4;
        }
    }
}
