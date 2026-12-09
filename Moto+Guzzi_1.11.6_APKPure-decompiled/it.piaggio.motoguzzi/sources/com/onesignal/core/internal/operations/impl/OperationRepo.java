package com.onesignal.core.internal.operations.impl;

import com.onesignal.common.modeling.IModelStore;
import com.onesignal.common.threading.ThreadUtilsKt;
import com.onesignal.common.threading.WaiterWithValue;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.GroupComparisonType;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.IOperationRepo;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.core.internal.startup.IStartableService;
import com.onesignal.core.internal.time.ITime;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00010B+\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J!\u0010 \u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u00020\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010&\u001a\u00020\u0014H\u0002J\u0015\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0004H\u0000¢\u0006\u0002\b(J \u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0002J\u0011\u0010,\u001a\u00020\u0018H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u0018H\u0016J\u0011\u0010/\u001a\u00020\u0018H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010-R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lcom/onesignal/core/internal/operations/impl/OperationRepo;", "Lcom/onesignal/core/internal/operations/IOperationRepo;", "Lcom/onesignal/core/internal/startup/IStartableService;", "executors", "", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_operationModelStore", "Lcom/onesignal/core/internal/operations/impl/OperationModelStore;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_time", "Lcom/onesignal/core/internal/time/ITime;", "(Ljava/util/List;Lcom/onesignal/core/internal/operations/impl/OperationModelStore;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/core/internal/time/ITime;)V", "executorsMap", "", "", "paused", "", "queue", "", "Lcom/onesignal/core/internal/operations/impl/OperationRepo$OperationQueueItem;", "waiter", "Lcom/onesignal/common/threading/WaiterWithValue;", "delayBeforeRetry", "", "retries", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueue", "operation", "Lcom/onesignal/core/internal/operations/Operation;", "flush", "enqueueAndWait", "(Lcom/onesignal/core/internal/operations/Operation;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeOperations", "ops", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGroupableOperations", "startingOp", "getNextOps", "getNextOps$com_onesignal_core", "internalEnqueue", "queueItem", "addToStore", "processQueueForever", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "waitForNewOperationAndExecutionInterval", "OperationQueueItem", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OperationRepo implements IOperationRepo, IStartableService {
    private final ConfigModelStore _configModelStore;
    private final OperationModelStore _operationModelStore;
    private final ITime _time;
    private final Map<String, IOperationExecutor> executorsMap;
    private boolean paused;
    private final List<OperationQueueItem> queue;
    private final WaiterWithValue<Boolean> waiter;

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExecutionResult.values().length];
            iArr[ExecutionResult.SUCCESS.ordinal()] = 1;
            iArr[ExecutionResult.FAIL_UNAUTHORIZED.ordinal()] = 2;
            iArr[ExecutionResult.FAIL_NORETRY.ordinal()] = 3;
            iArr[ExecutionResult.FAIL_CONFLICT.ordinal()] = 4;
            iArr[ExecutionResult.SUCCESS_STARTING_ONLY.ordinal()] = 5;
            iArr[ExecutionResult.FAIL_RETRY.ordinal()] = 6;
            iArr[ExecutionResult.FAIL_PAUSE_OPREPO.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.operations.impl.OperationRepo$executeOperations$1, reason: invalid class name */
    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {151, 200}, m = "executeOperations", n = {"this", "ops", "startingOp", "operations", "this", "ops", "response"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OperationRepo.this.executeOperations(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.operations.impl.OperationRepo$processQueueForever$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", i = {0, 1, 2, 3}, l = {100, 111, 114, 116}, m = "processQueueForever", n = {"this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0"})
    static final class C02051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02051(Continuation<? super C02051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OperationRepo.this.processQueueForever(this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.operations.impl.OperationRepo$waitForNewOperationAndExecutionInterval$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", i = {0, 0, 1, 1, 1, 1}, l = {127, 135}, m = "waitForNewOperationAndExecutionInterval", n = {"this", "force", "this", "force", "lastTime", "remainingTime"}, s = {"L$0", "L$1", "L$0", "L$1", "J$0", "J$1"})
    static final class C02071 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C02071(Continuation<? super C02071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OperationRepo.this.waitForNewOperationAndExecutionInterval(this);
        }
    }

    public OperationRepo(List<? extends IOperationExecutor> executors, OperationModelStore _operationModelStore, ConfigModelStore _configModelStore, ITime _time) throws Exception {
        Intrinsics.checkNotNullParameter(executors, "executors");
        Intrinsics.checkNotNullParameter(_operationModelStore, "_operationModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this._operationModelStore = _operationModelStore;
        this._configModelStore = _configModelStore;
        this._time = _time;
        this.queue = new ArrayList();
        this.waiter = new WaiterWithValue<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (IOperationExecutor iOperationExecutor : executors) {
            Iterator<String> it2 = iOperationExecutor.getOperations().iterator();
            while (it2.hasNext()) {
                linkedHashMap.put(it2.next(), iOperationExecutor);
            }
        }
        this.executorsMap = linkedHashMap;
        Iterator<Operation> it3 = this._operationModelStore.list().iterator();
        while (it3.hasNext()) {
            internalEnqueue(new OperationQueueItem(it3.next(), null, 0, 6, null), false, false);
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/onesignal/core/internal/operations/impl/OperationRepo$OperationQueueItem;", "", "operation", "Lcom/onesignal/core/internal/operations/Operation;", "waiter", "Lcom/onesignal/common/threading/WaiterWithValue;", "", "retries", "", "(Lcom/onesignal/core/internal/operations/Operation;Lcom/onesignal/common/threading/WaiterWithValue;I)V", "getOperation", "()Lcom/onesignal/core/internal/operations/Operation;", "getRetries", "()I", "setRetries", "(I)V", "getWaiter", "()Lcom/onesignal/common/threading/WaiterWithValue;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class OperationQueueItem {
        private final Operation operation;
        private int retries;
        private final WaiterWithValue<Boolean> waiter;

        public OperationQueueItem(Operation operation, WaiterWithValue<Boolean> waiterWithValue, int i) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
            this.waiter = waiterWithValue;
            this.retries = i;
        }

        public /* synthetic */ OperationQueueItem(Operation operation, WaiterWithValue waiterWithValue, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(operation, (i2 & 2) != 0 ? null : waiterWithValue, (i2 & 4) != 0 ? 0 : i);
        }

        public final Operation getOperation() {
            return this.operation;
        }

        public final WaiterWithValue<Boolean> getWaiter() {
            return this.waiter;
        }

        public final int getRetries() {
            return this.retries;
        }

        public final void setRetries(int i) {
            this.retries = i;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.operations.impl.OperationRepo$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.core.internal.operations.impl.OperationRepo$start$1", f = "OperationRepo.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    static final class C02061 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C02061(Continuation<? super C02061> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OperationRepo.this.new C02061(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C02061) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (OperationRepo.this.processQueueForever(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.onesignal.core.internal.startup.IStartableService
    public void start() {
        this.paused = false;
        ThreadUtilsKt.suspendifyOnThread$default("OpRepo", 0, new C02061(null), 2, null);
    }

    @Override // com.onesignal.core.internal.operations.IOperationRepo
    public void enqueue(Operation operation, boolean flush) throws Exception {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Logging.log(LogLevel.DEBUG, "OperationRepo.enqueue(operation: " + operation + ", flush: " + flush + ')');
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        operation.setId(string);
        internalEnqueue(new OperationQueueItem(operation, null, 0, 6, null), flush, true);
    }

    @Override // com.onesignal.core.internal.operations.IOperationRepo
    public Object enqueueAndWait(Operation operation, boolean z, Continuation<? super Boolean> continuation) throws Exception {
        Logging.log(LogLevel.DEBUG, "OperationRepo.enqueueAndWait(operation: " + operation + ", force: " + z + ')');
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        operation.setId(string);
        WaiterWithValue waiterWithValue = new WaiterWithValue();
        internalEnqueue(new OperationQueueItem(operation, waiterWithValue, 0, 4, null), z, true);
        return waiterWithValue.waitForWake(continuation);
    }

    private final void internalEnqueue(OperationQueueItem queueItem, boolean flush, boolean addToStore) throws Exception {
        synchronized (this.queue) {
            this.queue.add(queueItem);
            if (addToStore) {
                IModelStore.DefaultImpls.add$default(this._operationModelStore, queueItem.getOperation(), null, 2, null);
            }
            Unit unit = Unit.INSTANCE;
        }
        this.waiter.wake(Boolean.valueOf(flush));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[PHI: r9
      0x0085: PHI (r9v4 'this' com.onesignal.core.internal.operations.impl.OperationRepo) = 
      (r9v1 'this' com.onesignal.core.internal.operations.impl.OperationRepo)
      (r9v8 'this' com.onesignal.core.internal.operations.impl.OperationRepo)
     binds: [B:29:0x0082, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[PHI: r9
      PHI (r9v1 'this' com.onesignal.core.internal.operations.impl.OperationRepo) = 
      (r9v0 'this' com.onesignal.core.internal.operations.impl.OperationRepo A[IMMUTABLE_TYPE, THIS])
      (r9v4 'this' com.onesignal.core.internal.operations.impl.OperationRepo)
      (r9v6 'this' com.onesignal.core.internal.operations.impl.OperationRepo)
     binds: [B:20:0x0053, B:32:0x0099, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0099 -> B:22:0x0056). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object processQueueForever(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.onesignal.core.internal.operations.impl.OperationRepo.C02051
            if (r0 == 0) goto L14
            r0 = r10
            com.onesignal.core.internal.operations.impl.OperationRepo$processQueueForever$1 r0 = (com.onesignal.core.internal.operations.impl.OperationRepo.C02051) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.onesignal.core.internal.operations.impl.OperationRepo$processQueueForever$1 r0 = new com.onesignal.core.internal.operations.impl.OperationRepo$processQueueForever$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 1
            r6 = 2
            if (r2 == 0) goto L48
            if (r2 == r5) goto L40
            if (r2 == r6) goto L38
            if (r2 == r4) goto L40
            if (r2 != r3) goto L30
            goto L40
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.L$0
            com.onesignal.core.internal.operations.impl.OperationRepo r9 = (com.onesignal.core.internal.operations.impl.OperationRepo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L85
        L40:
            java.lang.Object r9 = r0.L$0
            com.onesignal.core.internal.operations.impl.OperationRepo r9 = (com.onesignal.core.internal.operations.impl.OperationRepo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L56
        L48:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.L$0 = r9
            r0.label = r5
            java.lang.Object r10 = r9.waitForNewOperationAndExecutionInterval(r0)
            if (r10 != r1) goto L56
            goto La6
        L56:
            boolean r10 = r9.paused
            r2 = 0
            if (r10 == 0) goto L63
            java.lang.String r9 = "OperationRepo is paused"
            com.onesignal.debug.internal.logging.Logging.debug$default(r9, r2, r6, r2)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L63:
            java.util.List r10 = r9.getNextOps$com_onesignal_core()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "processQueueForever:ops:"
            r5.<init>(r7)
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            com.onesignal.debug.internal.logging.Logging.debug$default(r5, r2, r6, r2)
            if (r10 == 0) goto L9c
            r0.L$0 = r9
            r0.label = r6
            java.lang.Object r10 = r9.executeOperations(r10, r0)
            if (r10 != r1) goto L85
            goto La6
        L85:
            com.onesignal.core.internal.config.ConfigModelStore r10 = r9._configModelStore
            com.onesignal.common.modeling.Model r10 = r10.getModel()
            com.onesignal.core.internal.config.ConfigModel r10 = (com.onesignal.core.internal.config.ConfigModel) r10
            long r7 = r10.getOpRepoPostWakeDelay()
            r0.L$0 = r9
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r10 != r1) goto L56
            goto La6
        L9c:
            r0.L$0 = r9
            r0.label = r3
            java.lang.Object r10 = r9.waitForNewOperationAndExecutionInterval(r0)
            if (r10 != r1) goto L56
        La6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.OperationRepo.processQueueForever(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b0, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r4, r13, r0) == r1) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b0 -> B:28:0x00b3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object waitForNewOperationAndExecutionInterval(Continuation<? super Unit> continuation) {
        C02071 c02071;
        OperationRepo operationRepo;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        Ref.BooleanRef booleanRef3;
        OperationRepo operationRepo2;
        long opRepoExecutionInterval;
        long currentTimeMillis;
        if (continuation instanceof C02071) {
            c02071 = (C02071) continuation;
            if ((c02071.label & Integer.MIN_VALUE) != 0) {
                c02071.label -= Integer.MIN_VALUE;
            } else {
                c02071 = new C02071(continuation);
            }
        } else {
            c02071 = new C02071(continuation);
        }
        Object obj = c02071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c02071.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
            WaiterWithValue<Boolean> waiterWithValue = this.waiter;
            c02071.L$0 = this;
            c02071.L$1 = booleanRef4;
            c02071.L$2 = booleanRef4;
            c02071.label = 1;
            Object objWaitForWake = waiterWithValue.waitForWake(c02071);
            if (objWaitForWake != coroutine_suspended) {
                operationRepo = this;
                booleanRef = booleanRef4;
                obj = objWaitForWake;
                booleanRef2 = booleanRef;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            booleanRef = (Ref.BooleanRef) c02071.L$2;
            booleanRef2 = (Ref.BooleanRef) c02071.L$1;
            operationRepo = (OperationRepo) c02071.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opRepoExecutionInterval = c02071.J$1;
            currentTimeMillis = c02071.J$0;
            booleanRef3 = (Ref.BooleanRef) c02071.L$1;
            operationRepo2 = (OperationRepo) c02071.L$0;
            ResultKt.throwOnFailure(obj);
        }
        opRepoExecutionInterval -= operationRepo2._time.getCurrentTimeMillis() - currentTimeMillis;
        currentTimeMillis = operationRepo2._time.getCurrentTimeMillis();
        if (booleanRef3.element && opRepoExecutionInterval > 0) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(booleanRef3, operationRepo2, null);
            c02071.L$0 = operationRepo2;
            c02071.L$1 = booleanRef3;
            c02071.L$2 = null;
            c02071.J$0 = currentTimeMillis;
            c02071.J$1 = opRepoExecutionInterval;
            c02071.label = 2;
        } else {
            return Unit.INSTANCE;
        }
        booleanRef.element = ((Boolean) obj).booleanValue();
        long currentTimeMillis2 = operationRepo._time.getCurrentTimeMillis();
        booleanRef3 = booleanRef2;
        operationRepo2 = operationRepo;
        opRepoExecutionInterval = operationRepo._configModelStore.getModel().getOpRepoExecutionInterval();
        currentTimeMillis = currentTimeMillis2;
        if (booleanRef3.element) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.operations.impl.OperationRepo$waitForNewOperationAndExecutionInterval$2, reason: invalid class name */
    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.core.internal.operations.impl.OperationRepo$waitForNewOperationAndExecutionInterval$2", f = "OperationRepo.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $force;
        Object L$0;
        int label;
        final /* synthetic */ OperationRepo this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.BooleanRef booleanRef, OperationRepo operationRepo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$force = booleanRef;
            this.this$0 = operationRepo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$force, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.BooleanRef booleanRef2 = this.$force;
                this.L$0 = booleanRef2;
                this.label = 1;
                Object objWaitForWake = this.this$0.waiter.waitForWake(this);
                if (objWaitForWake == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWaitForWake;
                booleanRef = booleanRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            booleanRef.element = ((Boolean) obj).booleanValue();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:130:0x0305 A[Catch: all -> 0x0379, TryCatch #5 {all -> 0x0379, blocks: (B:128:0x02ff, B:130:0x0305, B:131:0x0307, B:137:0x035a, B:140:0x035d, B:141:0x035e, B:35:0x00cd, B:37:0x00ed, B:38:0x00f4, B:40:0x00fa, B:41:0x010c, B:42:0x010e, B:48:0x0131, B:51:0x0134, B:52:0x0135, B:53:0x0136, B:54:0x0142, B:56:0x0147, B:57:0x015f, B:63:0x0181, B:66:0x0185, B:67:0x0186, B:68:0x0187, B:69:0x01a2, B:78:0x01da, B:79:0x01db, B:85:0x01f5, B:86:0x01f6, B:87:0x01f7, B:89:0x020c, B:90:0x0213, B:91:0x0215, B:103:0x025d, B:106:0x0261, B:107:0x0262, B:108:0x0263, B:109:0x027e, B:111:0x0284, B:112:0x029a, B:113:0x02a1, B:115:0x02a7, B:117:0x02b3, B:118:0x02bb, B:119:0x02c2, B:121:0x02c8, B:122:0x02de, B:123:0x02e5, B:125:0x02eb, B:127:0x02f7, B:25:0x0073, B:27:0x008b, B:28:0x009f, B:30:0x00a5, B:31:0x00b3, B:142:0x035f, B:143:0x0378, B:92:0x0216, B:93:0x0224, B:95:0x022a, B:97:0x0237, B:98:0x023b, B:99:0x0249, B:101:0x024f, B:102:0x025b, B:43:0x010f, B:44:0x0117, B:46:0x011d, B:47:0x012f, B:70:0x01a3, B:71:0x01b0, B:73:0x01b6, B:75:0x01cc, B:76:0x01d2, B:77:0x01d8, B:58:0x0160, B:59:0x016d, B:61:0x0173, B:62:0x017f, B:132:0x0308, B:133:0x0316, B:135:0x031c, B:136:0x0358), top: B:167:0x0073, inners: #0, #1, #2, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x031c A[Catch: all -> 0x035c, LOOP:0: B:133:0x0316->B:135:0x031c, LOOP_END, TryCatch #7 {, blocks: (B:132:0x0308, B:133:0x0316, B:135:0x031c, B:136:0x0358), top: B:170:0x0308, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0399 A[LOOP:1: B:146:0x0393->B:148:0x0399, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:170:0x0308 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object executeOperations(List<OperationQueueItem> list, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ArrayList arrayList;
        OperationQueueItem operationQueueItem;
        ExecutionResponse executionResponse;
        OperationRepo operationRepo;
        ExecutionResponse executionResponse2;
        Throwable th;
        Iterator<T> it2;
        Iterator<T> it3;
        WaiterWithValue<Boolean> waiter;
        OperationRepo operationRepo2 = this;
        List<OperationQueueItem> list2 = list;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = operationRepo2.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = operationRepo2.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                executionResponse2 = (ExecutionResponse) anonymousClass1.L$2;
                list2 = (List) anonymousClass1.L$1;
                operationRepo = (OperationRepo) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    executionResponse = executionResponse2;
                    operationRepo2 = operationRepo;
                    if (executionResponse.getOperations() != null) {
                        synchronized (operationRepo2.queue) {
                            for (Operation operation : CollectionsKt.reversed(executionResponse.getOperations())) {
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                                operation.setId(string);
                                OperationQueueItem operationQueueItem2 = new OperationQueueItem(operation, null, 0, 6, null);
                                operationRepo2.queue.add(0, operationQueueItem2);
                                IModelStore.DefaultImpls.add$default(operationRepo2._operationModelStore, 0, operationQueueItem2.getOperation(), null, 4, null);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    operationRepo2 = operationRepo;
                    Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
                    List<OperationQueueItem> list3 = list2;
                    it2 = list3.iterator();
                    while (it2.hasNext()) {
                        IModelStore.DefaultImpls.remove$default(operationRepo2._operationModelStore, ((OperationQueueItem) it2.next()).getOperation().getId(), null, 2, null);
                    }
                    it3 = list3.iterator();
                    while (it3.hasNext()) {
                        waiter = ((OperationQueueItem) it3.next()).getWaiter();
                        if (waiter != null) {
                            waiter.wake(Boxing.boxBoolean(false));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            List<? extends Operation> list4 = (List) anonymousClass1.L$3;
            OperationQueueItem operationQueueItem3 = (OperationQueueItem) anonymousClass1.L$2;
            List<OperationQueueItem> list5 = (List) anonymousClass1.L$1;
            OperationRepo operationRepo3 = (OperationRepo) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                arrayList = list4;
                operationRepo2 = operationRepo3;
                operationQueueItem = operationQueueItem3;
                list2 = list5;
            } catch (Throwable th3) {
                th = th3;
                list2 = list5;
                operationRepo2 = operationRepo3;
                Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
                List<OperationQueueItem> list6 = list2;
                it2 = list6.iterator();
                while (it2.hasNext()) {
                    IModelStore.DefaultImpls.remove$default(operationRepo2._operationModelStore, ((OperationQueueItem) it2.next()).getOperation().getId(), null, 2, null);
                }
                it3 = list6.iterator();
                while (it3.hasNext()) {
                    waiter = ((OperationQueueItem) it3.next()).getWaiter();
                    if (waiter != null) {
                        waiter.wake(Boxing.boxBoolean(false));
                    }
                }
            }
            Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
            List<OperationQueueItem> list7 = list2;
            it2 = list7.iterator();
            while (it2.hasNext()) {
                IModelStore.DefaultImpls.remove$default(operationRepo2._operationModelStore, ((OperationQueueItem) it2.next()).getOperation().getId(), null, 2, null);
            }
            it3 = list7.iterator();
            while (it3.hasNext()) {
                waiter = ((OperationQueueItem) it3.next()).getWaiter();
                if (waiter != null) {
                    waiter.wake(Boxing.boxBoolean(false));
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        try {
            OperationQueueItem operationQueueItem4 = (OperationQueueItem) CollectionsKt.first((List) list2);
            IOperationExecutor iOperationExecutor = operationRepo2.executorsMap.get(operationQueueItem4.getOperation().getName());
            if (iOperationExecutor == null) {
                throw new Exception("Could not find executor for operation " + operationQueueItem4.getOperation().getName());
            }
            List<OperationQueueItem> list8 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
            Iterator<T> it4 = list8.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((OperationQueueItem) it4.next()).getOperation());
            }
            arrayList = arrayList2;
            anonymousClass1.L$0 = operationRepo2;
            anonymousClass1.L$1 = list2;
            anonymousClass1.L$2 = operationQueueItem4;
            anonymousClass1.L$3 = arrayList;
            anonymousClass1.label = 1;
            Object objExecute = iOperationExecutor.execute(arrayList, anonymousClass1);
            if (objExecute != coroutine_suspended) {
                operationQueueItem = operationQueueItem4;
                obj = objExecute;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
            Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
            List<OperationQueueItem> list9 = list2;
            it2 = list9.iterator();
            while (it2.hasNext()) {
                IModelStore.DefaultImpls.remove$default(operationRepo2._operationModelStore, ((OperationQueueItem) it2.next()).getOperation().getId(), null, 2, null);
            }
            it3 = list9.iterator();
            while (it3.hasNext()) {
                waiter = ((OperationQueueItem) it3.next()).getWaiter();
                if (waiter != null) {
                    waiter.wake(Boxing.boxBoolean(false));
                }
            }
        }
        executionResponse = (ExecutionResponse) obj;
        Logging.debug$default("OperationRepo: execute response = " + executionResponse.getResult(), null, 2, null);
        if (executionResponse.getIdTranslations() != null) {
            Iterator<T> it5 = list2.iterator();
            while (it5.hasNext()) {
                ((OperationQueueItem) it5.next()).getOperation().translateIds(executionResponse.getIdTranslations());
            }
            synchronized (operationRepo2.queue) {
                Iterator<T> it6 = operationRepo2.queue.iterator();
                while (it6.hasNext()) {
                    ((OperationQueueItem) it6.next()).getOperation().translateIds(executionResponse.getIdTranslations());
                }
                Unit unit2 = Unit.INSTANCE;
            }
        }
        switch (WhenMappings.$EnumSwitchMapping$0[executionResponse.getResult().ordinal()]) {
            case 1:
                Iterator<T> it7 = list2.iterator();
                while (it7.hasNext()) {
                    IModelStore.DefaultImpls.remove$default(operationRepo2._operationModelStore, ((OperationQueueItem) it7.next()).getOperation().getId(), null, 2, null);
                }
                Iterator<T> it8 = list2.iterator();
                while (it8.hasNext()) {
                    WaiterWithValue<Boolean> waiter2 = ((OperationQueueItem) it8.next()).getWaiter();
                    if (waiter2 != null) {
                        waiter2.wake(Boxing.boxBoolean(true));
                    }
                }
                if (executionResponse.getOperations() != null) {
                    synchronized (operationRepo2.queue) {
                        while (r0.hasNext()) {
                            String string2 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "randomUUID().toString()");
                            operation.setId(string2);
                            OperationQueueItem operationQueueItem5 = new OperationQueueItem(operation, null, 0, 6, null);
                            operationRepo2.queue.add(0, operationQueueItem5);
                            IModelStore.DefaultImpls.add$default(operationRepo2._operationModelStore, 0, operationQueueItem5.getOperation(), null, 4, null);
                        }
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            case 2:
            case 3:
            case 4:
                Logging.error$default("Operation execution failed without retry: " + arrayList, null, 2, null);
                Iterator<T> it9 = list2.iterator();
                while (it9.hasNext()) {
                    IModelStore.DefaultImpls.remove$default(operationRepo2._operationModelStore, ((OperationQueueItem) it9.next()).getOperation().getId(), null, 2, null);
                }
                Iterator<T> it10 = list2.iterator();
                while (it10.hasNext()) {
                    WaiterWithValue<Boolean> waiter3 = ((OperationQueueItem) it10.next()).getWaiter();
                    if (waiter3 != null) {
                        waiter3.wake(Boxing.boxBoolean(false));
                    }
                }
                if (executionResponse.getOperations() != null) {
                    synchronized (operationRepo2.queue) {
                        while (r0.hasNext()) {
                            String string3 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
                            operation.setId(string3);
                            OperationQueueItem operationQueueItem6 = new OperationQueueItem(operation, null, 0, 6, null);
                            operationRepo2.queue.add(0, operationQueueItem6);
                            IModelStore.DefaultImpls.add$default(operationRepo2._operationModelStore, 0, operationQueueItem6.getOperation(), null, 4, null);
                        }
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            case 5:
                IModelStore.DefaultImpls.remove$default(operationRepo2._operationModelStore, operationQueueItem.getOperation().getId(), null, 2, null);
                WaiterWithValue<Boolean> waiter4 = operationQueueItem.getWaiter();
                if (waiter4 != null) {
                    waiter4.wake(Boxing.boxBoolean(true));
                }
                synchronized (operationRepo2.queue) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (!Intrinsics.areEqual((OperationQueueItem) obj2, operationQueueItem)) {
                            arrayList3.add(obj2);
                        }
                    }
                    Iterator it11 = CollectionsKt.reversed(arrayList3).iterator();
                    while (it11.hasNext()) {
                        operationRepo2.queue.add(0, (OperationQueueItem) it11.next());
                    }
                    Unit unit5 = Unit.INSTANCE;
                }
                if (executionResponse.getOperations() != null) {
                    synchronized (operationRepo2.queue) {
                        while (r0.hasNext()) {
                            String string4 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string4, "randomUUID().toString()");
                            operation.setId(string4);
                            OperationQueueItem operationQueueItem7 = new OperationQueueItem(operation, null, 0, 6, null);
                            operationRepo2.queue.add(0, operationQueueItem7);
                            IModelStore.DefaultImpls.add$default(operationRepo2._operationModelStore, 0, operationQueueItem7.getOperation(), null, 4, null);
                        }
                        Unit unit6 = Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            case 6:
                Logging.error$default("Operation execution failed, retrying: " + arrayList, null, 2, null);
                Ref.IntRef intRef = new Ref.IntRef();
                synchronized (operationRepo2.queue) {
                    for (OperationQueueItem operationQueueItem8 : CollectionsKt.reversed(list2)) {
                        operationQueueItem8.setRetries(operationQueueItem8.getRetries() + 1);
                        if (operationQueueItem8.getRetries() > intRef.element) {
                            intRef.element = operationQueueItem8.getRetries();
                        }
                        operationRepo2.queue.add(0, operationQueueItem8);
                    }
                    Unit unit7 = Unit.INSTANCE;
                }
                int i2 = intRef.element;
                anonymousClass1.L$0 = operationRepo2;
                anonymousClass1.L$1 = list2;
                anonymousClass1.L$2 = executionResponse;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                if (operationRepo2.delayBeforeRetry(i2, anonymousClass1) != coroutine_suspended) {
                    operationRepo = operationRepo2;
                    executionResponse2 = executionResponse;
                    executionResponse = executionResponse2;
                    operationRepo2 = operationRepo;
                    if (executionResponse.getOperations() != null) {
                        synchronized (operationRepo2.queue) {
                            while (r0.hasNext()) {
                                String string5 = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string5, "randomUUID().toString()");
                                operation.setId(string5);
                                OperationQueueItem operationQueueItem9 = new OperationQueueItem(operation, null, 0, 6, null);
                                operationRepo2.queue.add(0, operationQueueItem9);
                                IModelStore.DefaultImpls.add$default(operationRepo2._operationModelStore, 0, operationQueueItem9.getOperation(), null, 4, null);
                            }
                            Unit unit8 = Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 7:
                Logging.error$default("Operation execution failed with eventual retry, pausing the operation repo: " + arrayList, null, 2, null);
                operationRepo2.paused = true;
                synchronized (operationRepo2.queue) {
                    Iterator it12 = CollectionsKt.reversed(list2).iterator();
                    while (it12.hasNext()) {
                        operationRepo2.queue.add(0, (OperationQueueItem) it12.next());
                    }
                    Unit unit9 = Unit.INSTANCE;
                }
                if (executionResponse.getOperations() != null) {
                    synchronized (operationRepo2.queue) {
                        while (r0.hasNext()) {
                            String string6 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string6, "randomUUID().toString()");
                            operation.setId(string6);
                            OperationQueueItem operationQueueItem10 = new OperationQueueItem(operation, null, 0, 6, null);
                            operationRepo2.queue.add(0, operationQueueItem10);
                            IModelStore.DefaultImpls.add$default(operationRepo2._operationModelStore, 0, operationQueueItem10.getOperation(), null, 4, null);
                        }
                        Unit unit10 = Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            default:
                if (executionResponse.getOperations() != null) {
                    synchronized (operationRepo2.queue) {
                        while (r0.hasNext()) {
                            String string7 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string7, "randomUUID().toString()");
                            operation.setId(string7);
                            OperationQueueItem operationQueueItem11 = new OperationQueueItem(operation, null, 0, 6, null);
                            operationRepo2.queue.add(0, operationQueueItem11);
                            IModelStore.DefaultImpls.add$default(operationRepo2._operationModelStore, 0, operationQueueItem11.getOperation(), null, 4, null);
                        }
                        Unit unit11 = Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
        }
    }

    public final Object delayBeforeRetry(int i, Continuation<? super Unit> continuation) {
        long j = ((long) i) * 15000;
        if (j < 1) {
            return Unit.INSTANCE;
        }
        Logging.error$default("Operations being delay for: " + j + " ms", null, 2, null);
        Object objDelay = DelayKt.delay(j, continuation);
        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
    }

    public final List<OperationQueueItem> getNextOps$com_onesignal_core() {
        List<OperationQueueItem> groupableOperations;
        Object next;
        synchronized (this.queue) {
            Iterator<T> it2 = this.queue.iterator();
            do {
                groupableOperations = null;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((OperationQueueItem) next).getOperation().getCanStartExecute());
            OperationQueueItem operationQueueItem = (OperationQueueItem) next;
            if (operationQueueItem != null) {
                this.queue.remove(operationQueueItem);
                groupableOperations = getGroupableOperations(operationQueueItem);
            }
        }
        return groupableOperations;
    }

    private final List<OperationQueueItem> getGroupableOperations(OperationQueueItem startingOp) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(startingOp);
        if (startingOp.getOperation().getGroupComparisonType() != GroupComparisonType.NONE) {
            String createComparisonKey = startingOp.getOperation().getGroupComparisonType() == GroupComparisonType.CREATE ? startingOp.getOperation().getCreateComparisonKey() : startingOp.getOperation().getModifyComparisonKey();
            if (!this.queue.isEmpty()) {
                for (OperationQueueItem operationQueueItem : CollectionsKt.toList(this.queue)) {
                    if (Intrinsics.areEqual(startingOp.getOperation().getGroupComparisonType() == GroupComparisonType.CREATE ? operationQueueItem.getOperation().getCreateComparisonKey() : operationQueueItem.getOperation().getModifyComparisonKey(), createComparisonKey)) {
                        this.queue.remove(operationQueueItem);
                        arrayList.add(operationQueueItem);
                    }
                }
            }
        }
        return arrayList;
    }
}
