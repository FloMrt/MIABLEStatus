package com.piaggio.bike.ui.settings.backup.backup;

import androidx.lifecycle.ViewModelKt;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.backupdata.BackupDataManager;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.jexl2.parser.ParserConstants;

/* JADX INFO: compiled from: BackupDataViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001b\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "backupDataManager", "Lcom/piaggio/bike/data/backupdata/BackupDataManager;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/piaggio/bike/data/backupdata/BackupDataManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction;", "handleClickBackupAction", "Lkotlinx/coroutines/flow/Flow;", "Ljava/io/File;", "action", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction$ClickBackup;", "", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BackupDataViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final BackupDataManager backupDataManager;
    private final CoroutineDispatcher ioDispatcher;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    @Inject
    public BackupDataViewModel(BackupDataManager backupDataManager, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(backupDataManager, "backupDataManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.backupDataManager = backupDataManager;
        this.ioDispatcher = ioDispatcher;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(0, 1, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._action = mutableSharedFlowMutableSharedFlow$default2;
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        BackupDataViewModel backupDataViewModel = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$1$2", f = "BackupDataViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof BackupDataViewModel.UiAction.ClickBackup) {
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
        }, new BackupDataViewModel$special$$inlined$flatMapLatest$1(null, this)), new AnonymousClass2(null)), ViewModelKt.getViewModelScope(backupDataViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$special$$inlined$filterIsInstance$2$2", f = "BackupDataViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof BackupDataViewModel.UiAction.BackupComplete) {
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
                Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass3(null)), ViewModelKt.getViewModelScope(backupDataViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDataViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$2", f = "BackupDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<File, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BackupDataViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(File file, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(file, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File file = (File) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BackupDataViewModel.this._uiDestination.tryEmit(new UiDestination.Sharing(file));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDataViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction$BackupComplete;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$3", f = "BackupDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<UiAction.BackupComplete, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackupDataViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiAction.BackupComplete backupComplete, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(backupComplete, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BackupDataViewModel.this._uiDestination.tryEmit(UiDestination.BackupSuccessfullyDialog.INSTANCE);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$handleClickBackupAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupDataViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Ljava/io/File;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel$handleClickBackupAction$2", f = "BackupDataViewModel.kt", i = {0, 1, 1, 2, 2}, l = {ParserConstants.DIGIT, ParserConstants.REGISTER, 60}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "backupDataFile", "$this$flow", "backupDataFile"}, nl = {ParserConstants.REGISTER, 60, 61}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C05142 extends SuspendLambda implements Function2<FlowCollector<? super File>, Continuation<? super Unit>, Object> {
        final /* synthetic */ UiAction.ClickBackup $action;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05142(UiAction.ClickBackup clickBackup, Continuation<? super C05142> continuation) {
            super(2, continuation);
            this.$action = clickBackup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05142 c05142 = BackupDataViewModel.this.new C05142(this.$action, continuation);
            c05142.L$0 = obj;
            return c05142;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super File> flowCollector, Continuation<? super Unit> continuation) {
            return ((C05142) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0081, code lost:
        
            if (r0.emit(r2, r8) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            File file;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = BackupDataViewModel.this.backupDataManager.backupData(this.$action.getEncryptionEnabled(), this.$action.getBackupStrategy(), this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                file = (File) this.L$1;
                ResultKt.throwOnFailure(obj);
                Intrinsics.checkNotNull(file);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(file);
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            file = (File) obj;
            this.L$0 = flowCollector;
            this.L$1 = file;
            this.label = 2;
            if (DelayKt.delay(500L, this) != coroutine_suspended) {
                Intrinsics.checkNotNull(file);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(file);
                this.label = 3;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<File> handleClickBackupAction(UiAction.ClickBackup action) {
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(FlowKt.flow(new C05142(action, null)), this.ioDispatcher), null, 1, null);
    }

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this._action.tryEmit(action);
    }

    /* JADX INFO: compiled from: BackupDataViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiState;", "", "a", "", "<init>", "(I)V", "getA", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final int a;

        public UiState() {
            this(0, 1, null);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = uiState.a;
            }
            return uiState.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getA() {
            return this.a;
        }

        public final UiState copy(int a) {
            return new UiState(a);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UiState) && this.a == ((UiState) other).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }

        public String toString() {
            return "UiState(a=" + this.a + Constants.CLOSER;
        }

        public UiState(int i) {
            this.a = i;
        }

        public /* synthetic */ UiState(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i);
        }

        public final int getA() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: BackupDataViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction;", "", "<init>", "()V", "ClickBackup", "BackupComplete", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction$BackupComplete;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction$ClickBackup;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: BackupDataViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction$ClickBackup;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction;", "encryptionEnabled", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "<init>", "(ZLcom/piaggio/bike/data/backupdata/model/BackupStrategy;)V", "getEncryptionEnabled", "()Z", "getBackupStrategy", "()Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ClickBackup extends UiAction {
            private final BackupStrategy backupStrategy;
            private final boolean encryptionEnabled;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ClickBackup(boolean z, BackupStrategy backupStrategy) {
                super(null);
                Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
                this.encryptionEnabled = z;
                this.backupStrategy = backupStrategy;
            }

            public final boolean getEncryptionEnabled() {
                return this.encryptionEnabled;
            }

            public final BackupStrategy getBackupStrategy() {
                return this.backupStrategy;
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: BackupDataViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction$BackupComplete;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class BackupComplete extends UiAction {
            public static final BackupComplete INSTANCE = new BackupComplete();

            private BackupComplete() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: BackupDataViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination;", "", "<init>", "()V", "BackupSuccessfullyDialog", "Sharing", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$BackupSuccessfullyDialog;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$Sharing;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: BackupDataViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$BackupSuccessfullyDialog;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class BackupSuccessfullyDialog extends UiDestination {
            public static final BackupSuccessfullyDialog INSTANCE = new BackupSuccessfullyDialog();

            private BackupSuccessfullyDialog() {
                super(null);
            }
        }

        private UiDestination() {
        }

        /* JADX INFO: compiled from: BackupDataViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$Sharing;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination;", "backupDataFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getBackupDataFile", "()Ljava/io/File;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Sharing extends UiDestination {
            private final File backupDataFile;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Sharing(File backupDataFile) {
                super(null);
                Intrinsics.checkNotNullParameter(backupDataFile, "backupDataFile");
                this.backupDataFile = backupDataFile;
            }

            public final File getBackupDataFile() {
                return this.backupDataFile;
            }
        }
    }
}
