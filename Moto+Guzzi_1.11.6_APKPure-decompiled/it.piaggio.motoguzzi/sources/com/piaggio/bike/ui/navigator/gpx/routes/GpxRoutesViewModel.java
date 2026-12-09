package com.piaggio.bike.ui.navigator.gpx.routes;

import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.gpx.model.Route;
import com.yalantis.ucrop.UCrop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: GpxRoutesViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "routeManager", "Lcom/piaggio/bike/data/gpx/RouteManager;", "<init>", "(Lcom/piaggio/bike/data/gpx/RouteManager;)V", "_command", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command;", "sendCommand", "", BLE.MusicManagement.NAME, "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "handleCommand", "(Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRoutes", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateIndex", "", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command$UpdateIndex;", "(Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command$UpdateIndex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GpxRoutesViewModel extends BaseViewModel {
    private final MutableSharedFlow<GpxRoutesContract.Command> _command;
    private final MutableStateFlow<GpxRoutesContract.State> _uiState;
    private final RouteManager routeManager;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$loadRoutes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxRoutesViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel", f = "GpxRoutesViewModel.kt", i = {1}, l = {68, UCrop.REQUEST_CROP}, m = "loadRoutes", n = {"routes"}, nl = {UCrop.REQUEST_CROP, 70}, s = {"L$0"}, v = 2)
    static final class C04931 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04931(Continuation<? super C04931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GpxRoutesViewModel.this.loadRoutes(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$updateIndex$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxRoutesViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel", f = "GpxRoutesViewModel.kt", i = {0, 0, 0, 0, 0}, l = {91}, m = "updateIndex", n = {BLE.MusicManagement.NAME, ServerProtocol.DIALOG_PARAM_STATE, "newRoutes", "fromPosition", "toPosition"}, nl = {92}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
    static final class C04951 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C04951(Continuation<? super C04951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GpxRoutesViewModel.this.updateIndex(null, this);
        }
    }

    @Inject
    public GpxRoutesViewModel(RouteManager routeManager) {
        Intrinsics.checkNotNullParameter(routeManager, "routeManager");
        this.routeManager = routeManager;
        MutableSharedFlow<GpxRoutesContract.Command> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._command = mutableSharedFlowMutableSharedFlow$default;
        this._uiState = StateFlowKt.MutableStateFlow(GpxRoutesContract.State.Idle.INSTANCE);
        GpxRoutesViewModel gpxRoutesViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(gpxRoutesViewModel), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
        final MutableSharedFlow<GpxRoutesContract.Command> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default;
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.debounce(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$special$$inlined$filterIsInstance$1$2", f = "GpxRoutesViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (obj instanceof GpxRoutesContract.Command.UpdateIndex) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, 50L), new AnonymousClass2(null)), Dispatchers.getIO()), ViewModelKt.getViewModelScope(gpxRoutesViewModel));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$sendCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxRoutesViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$sendCommand$1", f = "GpxRoutesViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C04941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GpxRoutesContract.Command $command;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04941(GpxRoutesContract.Command command, Continuation<? super C04941> continuation) {
            super(2, continuation);
            this.$command = command;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GpxRoutesViewModel.this.new C04941(this.$command, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (GpxRoutesViewModel.this._command.emit(this.$command, this) == coroutine_suspended) {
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

    public final void sendCommand(GpxRoutesContract.Command command) {
        Intrinsics.checkNotNullParameter(command, "command");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C04941(command, null), 2, null);
    }

    public final StateFlow<GpxRoutesContract.State> getUiState() {
        return FlowKt.asStateFlow(this._uiState);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: GpxRoutesViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$1", f = "GpxRoutesViewModel.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GpxRoutesViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = GpxRoutesViewModel.this._command;
                final GpxRoutesViewModel gpxRoutesViewModel = GpxRoutesViewModel.this;
                this.label = 1;
                if (mutableSharedFlow.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel.1.1
                    public final Object emit(GpxRoutesContract.Command command, Continuation<? super Unit> continuation) {
                        Object objHandleCommand = gpxRoutesViewModel.handleCommand(command, continuation);
                        return objHandleCommand == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleCommand : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((GpxRoutesContract.Command) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: GpxRoutesViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command$UpdateIndex;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel$2", f = "GpxRoutesViewModel.kt", i = {0, 1, 1}, l = {47, 49}, m = "invokeSuspend", n = {"it", "it", "result"}, nl = {48, 51}, s = {"L$0", "L$0", "Z$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<GpxRoutesContract.Command.UpdateIndex, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        boolean Z$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = GpxRoutesViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GpxRoutesContract.Command.UpdateIndex updateIndex, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(updateIndex, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        
            if (r6.this$0.loadRoutes(r6) == r1) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            GpxRoutesContract.Command.UpdateIndex updateIndex = (GpxRoutesContract.Command.UpdateIndex) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(updateIndex);
                this.label = 1;
                obj = GpxRoutesViewModel.this.updateIndex(updateIndex, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(updateIndex);
                this.Z$0 = zBooleanValue;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleCommand(GpxRoutesContract.Command command, Continuation<? super Unit> continuation) {
        if (command instanceof GpxRoutesContract.Command.LoadRoutes) {
            Object objLoadRoutes = loadRoutes(continuation);
            return objLoadRoutes == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadRoutes : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r5.emit(r2, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadRoutes(Continuation<? super Unit> continuation) {
        C04931 c04931;
        if (continuation instanceof C04931) {
            c04931 = (C04931) continuation;
            if ((c04931.label & Integer.MIN_VALUE) != 0) {
                c04931.label -= Integer.MIN_VALUE;
            } else {
                c04931 = new C04931(continuation);
            }
        } else {
            c04931 = new C04931(continuation);
        }
        Object routes = c04931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04931.label;
        if (i == 0) {
            ResultKt.throwOnFailure(routes);
            RouteManager routeManager = this.routeManager;
            c04931.label = 1;
            routes = routeManager.getRoutes(c04931);
            if (routes != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(routes);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(routes);
        }
        return Unit.INSTANCE;
        List list = (List) routes;
        MutableStateFlow<GpxRoutesContract.State> mutableStateFlow = this._uiState;
        GpxRoutesContract.State.RoutesState routesState = new GpxRoutesContract.State.RoutesState(list);
        c04931.L$0 = SpillingKt.nullOutSpilledVariable(list);
        c04931.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object updateIndex(GpxRoutesContract.Command.UpdateIndex updateIndex, Continuation<? super Boolean> continuation) {
        C04951 c04951;
        if (continuation instanceof C04951) {
            c04951 = (C04951) continuation;
            if ((c04951.label & Integer.MIN_VALUE) != 0) {
                c04951.label -= Integer.MIN_VALUE;
            } else {
                c04951 = new C04951(continuation);
            }
        } else {
            c04951 = new C04951(continuation);
        }
        Object obj = c04951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04951.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            GpxRoutesContract.State value = this._uiState.getValue();
            GpxRoutesContract.State.RoutesState routesState = value instanceof GpxRoutesContract.State.RoutesState ? (GpxRoutesContract.State.RoutesState) value : null;
            if (routesState == null) {
                return Boxing.boxBoolean(false);
            }
            int fromPosition = updateIndex.getFromPosition();
            int toPosition = updateIndex.getToPosition();
            ArrayList arrayList = new ArrayList(routesState.getData());
            if (fromPosition >= toPosition) {
                int i2 = toPosition + 1;
                if (i2 <= fromPosition) {
                    int i3 = fromPosition;
                    while (true) {
                        Collections.swap(arrayList, i3, i3 - 1);
                        if (i3 == i2) {
                            break;
                        }
                        i3--;
                    }
                }
            } else {
                int i4 = fromPosition;
                while (i4 < toPosition) {
                    int i5 = i4 + 1;
                    Collections.swap(arrayList, i4, i5);
                    i4 = i5;
                }
            }
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((Route) arrayList.get(i6)).setDisplayOrderIndex(i6);
            }
            c04951.L$0 = SpillingKt.nullOutSpilledVariable(updateIndex);
            c04951.L$1 = SpillingKt.nullOutSpilledVariable(routesState);
            c04951.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
            c04951.I$0 = fromPosition;
            c04951.I$1 = toPosition;
            c04951.label = 1;
            if (this.routeManager.updateRoutes(arrayList, c04951) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i7 = c04951.I$1;
            int i8 = c04951.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }
}
