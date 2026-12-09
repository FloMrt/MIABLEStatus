package com.piaggio.bike.data.local;

import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.database.dao.NavigatorLicenseDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.entities.NavigatorLicenseEntity;
import com.piaggio.bike.database.entities.Reminder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: NavigatorLicenseLocalDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/data/local/NavigatorLicenseLocalDataSource;", "Lcom/piaggio/bike/data/local/BaseLocalDataSource;", "navigatorLicenseDao", "Lcom/piaggio/bike/database/dao/NavigatorLicenseDao;", "reminderDao", "Lcom/piaggio/bike/database/dao/ReminderDao;", "<init>", "(Lcom/piaggio/bike/database/dao/NavigatorLicenseDao;Lcom/piaggio/bike/database/dao/ReminderDao;)V", "getNavigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "vid", "", "userId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeNavigatorLicense", "Lkotlinx/coroutines/flow/Flow;", "updateNavigatorLicense", "", "navigatorLicense", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseLocalDataSource extends BaseLocalDataSource {
    private final NavigatorLicenseDao navigatorLicenseDao;
    private final ReminderDao reminderDao;

    /* JADX INFO: renamed from: com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$getNavigatorLicense$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource", f = "NavigatorLicenseLocalDataSource.kt", i = {0, 0}, l = {22}, m = "getNavigatorLicense", n = {"vid", "userId"}, nl = {23}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NavigatorLicenseLocalDataSource.this.getNavigatorLicense(null, null, this);
        }
    }

    @Inject
    public NavigatorLicenseLocalDataSource(NavigatorLicenseDao navigatorLicenseDao, ReminderDao reminderDao) {
        Intrinsics.checkNotNullParameter(navigatorLicenseDao, "navigatorLicenseDao");
        Intrinsics.checkNotNullParameter(reminderDao, "reminderDao");
        this.navigatorLicenseDao = navigatorLicenseDao;
        this.reminderDao = reminderDao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getNavigatorLicense(String str, String str2, Continuation<? super NavigatorLicense> continuation) {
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
        Object objQuery = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQuery);
            NavigatorLicenseDao navigatorLicenseDao = this.navigatorLicenseDao;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.label = 1;
            objQuery = navigatorLicenseDao.query(str, str2, anonymousClass1);
            if (objQuery == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQuery);
        }
        NavigatorLicenseEntity navigatorLicenseEntity = (NavigatorLicenseEntity) CollectionsKt.firstOrNull((List) objQuery);
        if (navigatorLicenseEntity != null) {
            return NavigatorLicenseLocalDataSourceKt.toDomain(navigatorLicenseEntity);
        }
        return null;
    }

    public final Flow<NavigatorLicense> observeNavigatorLicense(String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        final Flow<List<NavigatorLicenseEntity>> flowObserve = this.navigatorLicenseDao.observe(vid);
        final Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<NavigatorLicenseEntity>() { // from class: com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$mapNotNull$1$2", f = "NavigatorLicenseLocalDataSource.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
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
                /* JADX WARN: Multi-variable type inference failed */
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
                        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) obj);
                        if (objFirstOrNull != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(objFirstOrNull);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(objFirstOrNull, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$4;
                        Object obj4 = anonymousClass1.L$2;
                        Object obj5 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicenseEntity> flowCollector, Continuation continuation) {
                Object objCollect = flowObserve.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        return new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource$observeNavigatorLicense$$inlined$map$1$2", f = "NavigatorLicenseLocalDataSource.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        NavigatorLicense domain = NavigatorLicenseLocalDataSourceKt.toDomain((NavigatorLicenseEntity) obj);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(domain, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
            public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                Object objCollect = flowDistinctUntilChanged.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final void updateNavigatorLicense(NavigatorLicense navigatorLicense, String userId) {
        Intrinsics.checkNotNullParameter(navigatorLicense, "navigatorLicense");
        Intrinsics.checkNotNullParameter(userId, "userId");
        try {
            this.navigatorLicenseDao.insertOrUpdate(NavigatorLicenseLocalDataSourceKt.toLocalEntity(navigatorLicense, userId));
            List<Reminder> all = this.reminderDao.getAll(userId);
            ArrayList arrayList = new ArrayList();
            for (Object obj : all) {
                if (((Reminder) obj).getType() == Reminder.Type.NAVIGATOR_LICENSE) {
                    arrayList.add(obj);
                }
            }
            ReminderDao reminderDao = this.reminderDao;
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((Reminder) it2.next()).getId());
            }
            reminderDao.deleteByIds(userId, arrayList3);
            this.reminderDao.insertOrUpdate(NavigatorLicenseLocalDataSourceKt.toReminderEntity(navigatorLicense, userId));
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
    }
}
