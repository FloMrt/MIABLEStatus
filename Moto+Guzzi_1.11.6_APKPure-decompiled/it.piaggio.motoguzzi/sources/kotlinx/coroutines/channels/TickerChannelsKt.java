package kotlinx.coroutines.channels;

import com.yalantis.ucrop.UCrop;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractTimeSource;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.EventLoop_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TickerChannels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a,\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0082@¢\u0006\u0002\u0010\r\u001a,\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0082@¢\u0006\u0002\u0010\r¨\u0006\u000f"}, d2 = {"ticker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "delayMillis", "", "initialDelayMillis", JexlScriptEngine.CONTEXT_KEY, "Lkotlin/coroutines/CoroutineContext;", "mode", "Lkotlinx/coroutines/channels/TickerMode;", "fixedPeriodTicker", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "(JJLkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fixedDelayTicker", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TickerChannelsKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1, reason: invalid class name */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 1, 1, 2, 2}, l = {102, 104, 105}, m = "fixedDelayTicker", n = {"channel", "delayMillis", "channel", "delayMillis", "channel", "delayMillis"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedDelayTicker(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt", f = "TickerChannels.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {80, 84, 90, 92}, m = "fixedPeriodTicker", n = {"channel", "delayMillis", "deadline", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs", "channel", "deadline", "delayNs"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    static final class C06501 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06501(Continuation<? super C06501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedPeriodTicker(0L, 0L, null, this);
        }
    }

    public static /* synthetic */ ReceiveChannel ticker$default(long j, long j2, CoroutineContext coroutineContext, TickerMode tickerMode, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        if ((i & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 8) != 0) {
            tickerMode = TickerMode.FIXED_PERIOD;
        }
        return ticker(j, j2, coroutineContext, tickerMode);
    }

    public static final ReceiveChannel<Unit> ticker(long j, long j2, CoroutineContext coroutineContext, TickerMode tickerMode) {
        if (j < 0) {
            throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
        }
        return ProduceKt.produce(GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(coroutineContext), 0, new AnonymousClass3(tickerMode, j, j2, null));
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$ticker$3, reason: invalid class name */
    /* JADX INFO: compiled from: TickerChannels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", f = "TickerChannels.kt", i = {}, l = {68, UCrop.REQUEST_CROP}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ long $initialDelayMillis;
        final /* synthetic */ TickerMode $mode;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.channels.TickerChannelsKt$ticker$3$WhenMappings */
        /* JADX INFO: compiled from: TickerChannels.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TickerMode.values().length];
                try {
                    iArr[TickerMode.FIXED_PERIOD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TickerMode.FIXED_DELAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(TickerMode tickerMode, long j, long j2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$mode = tickerMode;
            this.$delayMillis = j;
            this.$initialDelayMillis = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$mode, this.$delayMillis, this.$initialDelayMillis, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Unit> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        
            if (kotlinx.coroutines.channels.TickerChannelsKt.fixedDelayTicker(r10.$delayMillis, r10.$initialDelayMillis, r11.getChannel(), r10) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (kotlinx.coroutines.channels.TickerChannelsKt.fixedPeriodTicker(r10.$delayMillis, r10.$initialDelayMillis, r11.getChannel(), r10) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.L$0;
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.$mode.ordinal()];
                if (i2 == 1) {
                    this.label = 1;
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.label = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x0102  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fb, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r4, r1) == r2) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0114, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r4, r1) == r2) goto L49;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00fe -> B:31:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0114 -> B:15:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fixedPeriodTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        C06501 c06501;
        SendChannel sendChannel2;
        long j3;
        long j4;
        long jDelayToNanos;
        long j5;
        SendChannel sendChannel3;
        long j6;
        AbstractTimeSource abstractTimeSource;
        long jNanoTime;
        long jCoerceAtLeast;
        char c;
        char c2;
        long j7;
        Unit unit;
        if (continuation instanceof C06501) {
            c06501 = (C06501) continuation;
            if ((c06501.label & Integer.MIN_VALUE) != 0) {
                c06501.label -= Integer.MIN_VALUE;
            } else {
                c06501 = new C06501(continuation);
            }
        } else {
            c06501 = new C06501(continuation);
        }
        Object obj = c06501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c06501.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractTimeSource abstractTimeSource2 = AbstractTimeSourceKt.timeSource;
            long jNanoTime2 = (abstractTimeSource2 != null ? abstractTimeSource2.nanoTime() : System.nanoTime()) + EventLoop_commonKt.delayToNanos(j2);
            sendChannel2 = sendChannel;
            c06501.L$0 = sendChannel2;
            j3 = j;
            c06501.J$0 = j3;
            c06501.J$1 = jNanoTime2;
            c06501.label = 1;
            if (DelayKt.delay(j2, c06501) != coroutine_suspended) {
                j4 = jNanoTime2;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j4 = c06501.J$1;
            long j8 = c06501.J$0;
            SendChannel sendChannel4 = (SendChannel) c06501.L$0;
            ResultKt.throwOnFailure(obj);
            sendChannel2 = sendChannel4;
            j3 = j8;
        } else {
            if (i == 2) {
                j5 = c06501.J$1;
                j6 = c06501.J$0;
                sendChannel3 = (SendChannel) c06501.L$0;
                ResultKt.throwOnFailure(obj);
                abstractTimeSource = AbstractTimeSourceKt.timeSource;
                if (abstractTimeSource != null) {
                    jNanoTime = abstractTimeSource.nanoTime();
                } else {
                    jNanoTime = System.nanoTime();
                }
                jCoerceAtLeast = RangesKt.coerceAtLeast(j6 - jNanoTime, 0L);
                if (jCoerceAtLeast != 0) {
                    c = 3;
                    long jDelayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                    c06501.L$0 = sendChannel3;
                    c06501.J$0 = j6;
                    c06501.J$1 = j5;
                    c2 = 4;
                    c06501.label = 4;
                } else {
                    c = 3;
                    long jDelayNanosToMillis2 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                    c06501.L$0 = sendChannel3;
                    c06501.J$0 = j6;
                    c06501.J$1 = j5;
                    c2 = 4;
                    c06501.label = 4;
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                j5 = c06501.J$1;
                long j9 = c06501.J$0;
                sendChannel3 = (SendChannel) c06501.L$0;
                ResultKt.throwOnFailure(obj);
                char c3 = 3;
                long j10 = j9;
                jDelayToNanos = j5;
                j4 = j10;
                sendChannel2 = sendChannel3;
                j7 = j4 + jDelayToNanos;
                unit = Unit.INSTANCE;
                c06501.L$0 = sendChannel2;
                c06501.J$0 = j7;
                c06501.J$1 = jDelayToNanos;
                c06501.label = 2;
                if (sendChannel2.send(unit, c06501) != coroutine_suspended) {
                    long j11 = jDelayToNanos;
                    j6 = j7;
                    j5 = j11;
                    sendChannel3 = sendChannel2;
                    abstractTimeSource = AbstractTimeSourceKt.timeSource;
                    if (abstractTimeSource != null) {
                        jNanoTime = abstractTimeSource.nanoTime();
                    } else {
                        jNanoTime = System.nanoTime();
                    }
                    jCoerceAtLeast = RangesKt.coerceAtLeast(j6 - jNanoTime, 0L);
                    if (jCoerceAtLeast != 0 && j5 != 0) {
                        long j12 = j5 - ((jNanoTime - j6) % j5);
                        j9 = jNanoTime + j12;
                        long jDelayNanosToMillis3 = EventLoop_commonKt.delayNanosToMillis(j12);
                        c06501.L$0 = sendChannel3;
                        c06501.J$0 = j9;
                        c06501.J$1 = j5;
                        c3 = 3;
                        c06501.label = 3;
                    } else {
                        c = 3;
                        long jDelayNanosToMillis4 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                        c06501.L$0 = sendChannel3;
                        c06501.J$0 = j6;
                        c06501.J$1 = j5;
                        c2 = 4;
                        c06501.label = 4;
                    }
                }
                return coroutine_suspended;
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = c06501.J$1;
            j6 = c06501.J$0;
            sendChannel3 = (SendChannel) c06501.L$0;
            ResultKt.throwOnFailure(obj);
            c2 = 4;
            c = 3;
        }
        long j13 = j6;
        jDelayToNanos = j5;
        j4 = j13;
        sendChannel2 = sendChannel3;
        j7 = j4 + jDelayToNanos;
        unit = Unit.INSTANCE;
        c06501.L$0 = sendChannel2;
        c06501.J$0 = j7;
        c06501.J$1 = jDelayToNanos;
        c06501.label = 2;
        if (sendChannel2.send(unit, c06501) != coroutine_suspended) {
            long j14 = jDelayToNanos;
            j6 = j7;
            j5 = j14;
            sendChannel3 = sendChannel2;
            abstractTimeSource = AbstractTimeSourceKt.timeSource;
            if (abstractTimeSource != null) {
                jNanoTime = abstractTimeSource.nanoTime();
            } else {
                jNanoTime = System.nanoTime();
            }
            jCoerceAtLeast = RangesKt.coerceAtLeast(j6 - jNanoTime, 0L);
            if (jCoerceAtLeast != 0) {
                c = 3;
                long jDelayNanosToMillis5 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                c06501.L$0 = sendChannel3;
                c06501.J$0 = j6;
                c06501.J$1 = j5;
                c2 = 4;
                c06501.label = 4;
            } else {
                c = 3;
                long jDelayNanosToMillis6 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                c06501.L$0 = sendChannel3;
                c06501.J$0 = j6;
                c06501.J$1 = j5;
                c2 = 4;
                c06501.label = 4;
            }
        }
        return coroutine_suspended;
        jDelayToNanos = EventLoop_commonKt.delayToNanos(j3);
        j7 = j4 + jDelayToNanos;
        unit = Unit.INSTANCE;
        c06501.L$0 = sendChannel2;
        c06501.J$0 = j7;
        c06501.J$1 = jDelayToNanos;
        c06501.label = 2;
        if (sendChannel2.send(unit, c06501) != coroutine_suspended) {
            long j15 = jDelayToNanos;
            j6 = j7;
            j5 = j15;
            sendChannel3 = sendChannel2;
            abstractTimeSource = AbstractTimeSourceKt.timeSource;
            if (abstractTimeSource != null) {
                jNanoTime = abstractTimeSource.nanoTime();
            } else {
                jNanoTime = System.nanoTime();
            }
            jCoerceAtLeast = RangesKt.coerceAtLeast(j6 - jNanoTime, 0L);
            if (jCoerceAtLeast != 0) {
                c = 3;
                long jDelayNanosToMillis7 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                c06501.L$0 = sendChannel3;
                c06501.J$0 = j6;
                c06501.J$1 = j5;
                c2 = 4;
                c06501.label = 4;
            } else {
                c = 3;
                long jDelayNanosToMillis8 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                c06501.L$0 = sendChannel3;
                c06501.J$0 = j6;
                c06501.J$1 = j5;
                c2 = 4;
                c06501.label = 4;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r6, r0) == r1) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007e -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fixedDelayTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SendChannel<? super Unit> sendChannel2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = sendChannel;
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 1;
            if (DelayKt.delay(j2, anonymousClass1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j = anonymousClass1.J$0;
            sendChannel = (SendChannel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            j = anonymousClass1.J$0;
            sendChannel2 = (SendChannel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = sendChannel2;
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass1.J$0;
            sendChannel2 = (SendChannel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        sendChannel = sendChannel2;
        Unit unit = Unit.INSTANCE;
        anonymousClass1.L$0 = sendChannel;
        anonymousClass1.J$0 = j;
        anonymousClass1.label = 2;
        if (sendChannel.send(unit, anonymousClass1) != coroutine_suspended) {
            sendChannel2 = sendChannel;
            anonymousClass1.L$0 = sendChannel2;
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 3;
        }
        return coroutine_suspended;
    }
}
