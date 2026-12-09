package com.piaggio.bike.database.dao;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.exifinterface.media.ExifInterface;
import com.onesignal.notifications.internal.bundle.impl.NotificationBundleProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseDao.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H'¢\u0006\u0002\u0010\bJ'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H'¢\u0006\u0002\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H'¢\u0006\u0002\u0010\bJ\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H§@¢\u0006\u0002\u0010\u000eJ'\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H'¢\u0006\u0002\u0010\u000bJ(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H§@¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00028\u0000H\u0017¢\u0006\u0002\u0010\u0012J!\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H\u0017¢\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u00020\u00112\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H\u0097@¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00028\u0000H'¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00028\u0000H§@¢\u0006\u0002\u0010\u000eJ!\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H'¢\u0006\u0002\u0010\u0019J\"\u0010\u0018\u001a\u00020\u00162\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H§@¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00028\u0000H'¢\u0006\u0002\u0010\u0017J!\u0010\u001a\u001a\u00020\u00162\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H'¢\u0006\u0002\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/database/dao/BaseDao;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "insert", "", "obj", "(Ljava/lang/Object;)J", "", "", "([Ljava/lang/Object;)Ljava/util/List;", "insertOrIgnore", "insertOrIgnoreAsync", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "([Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertOrUpdate", "", "(Ljava/lang/Object;)V", "([Ljava/lang/Object;)V", "insertOrUpdateAsync", "update", "", "(Ljava/lang/Object;)I", "updateAsync", "([Ljava/lang/Object;)I", "delete", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseDao<T> {

    /* JADX INFO: renamed from: com.piaggio.bike.database.dao.BaseDao$insertOrUpdateAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseDao.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.database.dao.BaseDao", f = "BaseDao.kt", i = {0, 0, 0, 1, 1, 1}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "insertOrUpdateAsync$suspendImpl", n = {"$this", "obj", NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST, "$this", "obj", NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST}, nl = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 107}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseDao<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseDao<T> baseDao, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = baseDao;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseDao.insertOrUpdateAsync$suspendImpl(this.this$0, null, this);
        }
    }

    public abstract int delete(T obj);

    public abstract int delete(T... obj);

    public abstract long insert(T obj);

    public abstract List<Long> insert(T... obj);

    public abstract long insertOrIgnore(T obj);

    public abstract List<Long> insertOrIgnore(T... obj);

    public abstract Object insertOrIgnoreAsync(T t, Continuation<? super Long> continuation);

    public abstract Object insertOrIgnoreAsync(T[] tArr, Continuation<? super List<Long>> continuation);

    public Object insertOrUpdateAsync(T[] tArr, Continuation<? super Unit> continuation) {
        return insertOrUpdateAsync$suspendImpl(this, tArr, continuation);
    }

    public abstract int update(T obj);

    public abstract int update(T... obj);

    public abstract Object updateAsync(T t, Continuation<? super Integer> continuation);

    public abstract Object updateAsync(T[] tArr, Continuation<? super Integer> continuation);

    public void insertOrUpdate(T obj) {
        if (insertOrIgnore(obj) < 0) {
            update(obj);
        }
    }

    public void insertOrUpdate(T... obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        for (T t : obj) {
            if (insertOrIgnore(t) < 0) {
                update(t);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.piaggio.bike.database.dao.BaseDao, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.piaggio.bike.database.dao.BaseDao, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x009f -> B:28:0x00a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00a3 -> B:30:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    static /* synthetic */ <T> java.lang.Object insertOrUpdateAsync$suspendImpl(com.piaggio.bike.database.dao.BaseDao<T> r12, T[] r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            boolean r0 = r14 instanceof com.piaggio.bike.database.dao.BaseDao.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r14
            com.piaggio.bike.database.dao.BaseDao$insertOrUpdateAsync$1 r0 = (com.piaggio.bike.database.dao.BaseDao.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.piaggio.bike.database.dao.BaseDao$insertOrUpdateAsync$1 r0 = new com.piaggio.bike.database.dao.BaseDao$insertOrUpdateAsync$1
            r0.<init>(r12, r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L59
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            int r12 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$2
            java.lang.Object r2 = r0.L$1
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object r5 = r0.L$0
            com.piaggio.bike.database.dao.BaseDao r5 = (com.piaggio.bike.database.dao.BaseDao) r5
            kotlin.ResultKt.throwOnFailure(r14)
            goto La0
        L3c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L44:
            int r12 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$2
            java.lang.Object r5 = r0.L$1
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.Object r6 = r0.L$0
            com.piaggio.bike.database.dao.BaseDao r6 = (com.piaggio.bike.database.dao.BaseDao) r6
            kotlin.ResultKt.throwOnFailure(r14)
            r11 = r5
            r5 = r2
            r2 = r11
            goto L7c
        L59:
            kotlin.ResultKt.throwOnFailure(r14)
            int r14 = r13.length
            r2 = 0
        L5e:
            if (r2 >= r14) goto Laa
            r5 = r13[r2]
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r5
            r0.I$0 = r2
            r0.I$1 = r14
            r0.label = r4
            java.lang.Object r6 = r12.insertOrIgnoreAsync(r5, r0)
            if (r6 != r1) goto L75
            goto L9e
        L75:
            r11 = r6
            r6 = r12
            r12 = r14
            r14 = r11
            r11 = r2
            r2 = r13
            r13 = r11
        L7c:
            java.lang.Number r14 = (java.lang.Number) r14
            long r7 = r14.longValue()
            r9 = 0
            int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r14 >= 0) goto La3
            r0.L$0 = r6
            r0.L$1 = r2
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r14
            r0.I$0 = r13
            r0.I$1 = r12
            r0.label = r3
            java.lang.Object r14 = r6.updateAsync(r5, r0)
            if (r14 != r1) goto L9f
        L9e:
            return r1
        L9f:
            r5 = r6
        La0:
            r14 = r12
            r12 = r5
            goto La5
        La3:
            r14 = r12
            r12 = r6
        La5:
            int r13 = r13 + r4
            r11 = r2
            r2 = r13
            r13 = r11
            goto L5e
        Laa:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.database.dao.BaseDao.insertOrUpdateAsync$suspendImpl(com.piaggio.bike.database.dao.BaseDao, java.lang.Object[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
