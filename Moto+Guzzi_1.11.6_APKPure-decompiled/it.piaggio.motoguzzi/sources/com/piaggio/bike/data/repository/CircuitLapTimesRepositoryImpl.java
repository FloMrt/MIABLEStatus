package com.piaggio.bike.data.repository;

import androidx.core.text.HtmlCompat;
import com.piaggio.bike.core.extension.MapperKt;
import com.piaggio.bike.data.mapper.VehicleLapTimesEntityToModelMapper;
import com.piaggio.bike.data.mapper.VehicleLapTimesToEntityMapper;
import com.piaggio.bike.data.model.LapTime;
import com.piaggio.bike.database.dao.VehicleLapTimesDao;
import com.piaggio.bike.database.entities.VehicleLapTimeEntity;
import com.yalantis.ucrop.UCrop;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.jexl2.parser.ParserConstants;

/* JADX INFO: compiled from: CircuitLapTimesRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/data/repository/CircuitLapTimesRepositoryImpl;", "Lcom/piaggio/bike/data/repository/CircuitLapTimesRepository;", "vehicleLapTimesDao", "Lcom/piaggio/bike/database/dao/VehicleLapTimesDao;", "<init>", "(Lcom/piaggio/bike/database/dao/VehicleLapTimesDao;)V", "saveLapTimes", "", "lapTimes", "", "Lcom/piaggio/bike/data/model/LapTime;", "([Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLapTime", "lapTime", "(Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLapTimes", "", "vin", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLapTimes", "circuitName", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAlreadySaved", "", "name", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitLapTimesRepositoryImpl implements CircuitLapTimesRepository {
    private final VehicleLapTimesDao vehicleLapTimesDao;

    @Inject
    public CircuitLapTimesRepositoryImpl(VehicleLapTimesDao vehicleLapTimesDao) {
        Intrinsics.checkNotNullParameter(vehicleLapTimesDao, "vehicleLapTimesDao");
        this.vehicleLapTimesDao = vehicleLapTimesDao;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$saveLapTimes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitLapTimesRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$saveLapTimes$2", f = "CircuitLapTimesRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04132 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LapTime[] $lapTimes;
        int label;
        final /* synthetic */ CircuitLapTimesRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04132(LapTime[] lapTimeArr, CircuitLapTimesRepositoryImpl circuitLapTimesRepositoryImpl, Continuation<? super C04132> continuation) {
            super(2, continuation);
            this.$lapTimes = lapTimeArr;
            this.this$0 = circuitLapTimesRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04132(this.$lapTimes, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VehicleLapTimesToEntityMapper vehicleLapTimesToEntityMapper = new VehicleLapTimesToEntityMapper();
            LapTime[] lapTimeArr = this.$lapTimes;
            CircuitLapTimesRepositoryImpl circuitLapTimesRepositoryImpl = this.this$0;
            for (LapTime lapTime : lapTimeArr) {
                circuitLapTimesRepositoryImpl.vehicleLapTimesDao.insertOrUpdate((VehicleLapTimeEntity) MapperKt.mapWith(lapTime, vehicleLapTimesToEntityMapper));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitLapTimesRepository
    public Object saveLapTimes(LapTime[] lapTimeArr, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C04132(lapTimeArr, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$saveLapTime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitLapTimesRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$saveLapTime$2", f = "CircuitLapTimesRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LapTime $lapTime;
        int label;
        final /* synthetic */ CircuitLapTimesRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04122(LapTime lapTime, CircuitLapTimesRepositoryImpl circuitLapTimesRepositoryImpl, Continuation<? super C04122> continuation) {
            super(2, continuation);
            this.$lapTime = lapTime;
            this.this$0 = circuitLapTimesRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04122(this.$lapTime, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04122) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object objMapWith = MapperKt.mapWith(this.$lapTime, new VehicleLapTimesToEntityMapper());
            this.this$0.vehicleLapTimesDao.insertOrUpdate((VehicleLapTimeEntity) objMapWith);
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitLapTimesRepository
    public Object saveLapTime(LapTime lapTime, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C04122(lapTime, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$getAllLapTimes$2, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitLapTimesRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/piaggio/bike/data/model/LapTime;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$getAllLapTimes$2", f = "CircuitLapTimesRepository.kt", i = {0}, l = {54}, m = "invokeSuspend", n = {"mapper"}, nl = {55}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LapTime>>, Object> {
        final /* synthetic */ String $vin;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$vin = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitLapTimesRepositoryImpl.this.new AnonymousClass2(this.$vin, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LapTime>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<LapTime>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<LapTime>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VehicleLapTimesEntityToModelMapper vehicleLapTimesEntityToModelMapper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VehicleLapTimesEntityToModelMapper vehicleLapTimesEntityToModelMapper2 = new VehicleLapTimesEntityToModelMapper();
                this.L$0 = vehicleLapTimesEntityToModelMapper2;
                this.label = 1;
                Object allLapTimes = CircuitLapTimesRepositoryImpl.this.vehicleLapTimesDao.getAllLapTimes(this.$vin, this);
                if (allLapTimes == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = allLapTimes;
                vehicleLapTimesEntityToModelMapper = vehicleLapTimesEntityToModelMapper2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vehicleLapTimesEntityToModelMapper = (VehicleLapTimesEntityToModelMapper) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((LapTime) MapperKt.mapWith((VehicleLapTimeEntity) it2.next(), vehicleLapTimesEntityToModelMapper));
            }
            return arrayList;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitLapTimesRepository
    public Object getAllLapTimes(String str, Continuation<? super List<LapTime>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$getLapTimes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitLapTimesRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/piaggio/bike/data/model/LapTime;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$getLapTimes$2", f = "CircuitLapTimesRepository.kt", i = {0}, l = {ParserConstants.STRING_LITERAL}, m = "invokeSuspend", n = {"mapper"}, nl = {HtmlCompat.FROM_HTML_MODE_COMPACT}, s = {"L$0"}, v = 2)
    static final class C04102 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LapTime>>, Object> {
        final /* synthetic */ List<String> $circuitName;
        final /* synthetic */ String $vin;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04102(String str, List<String> list, Continuation<? super C04102> continuation) {
            super(2, continuation);
            this.$vin = str;
            this.$circuitName = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitLapTimesRepositoryImpl.this.new C04102(this.$vin, this.$circuitName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LapTime>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<LapTime>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<LapTime>> continuation) {
            return ((C04102) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VehicleLapTimesEntityToModelMapper vehicleLapTimesEntityToModelMapper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VehicleLapTimesEntityToModelMapper vehicleLapTimesEntityToModelMapper2 = new VehicleLapTimesEntityToModelMapper();
                this.L$0 = vehicleLapTimesEntityToModelMapper2;
                this.label = 1;
                Object lapTimes = CircuitLapTimesRepositoryImpl.this.vehicleLapTimesDao.getLapTimes(this.$vin, this.$circuitName, this);
                if (lapTimes == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = lapTimes;
                vehicleLapTimesEntityToModelMapper = vehicleLapTimesEntityToModelMapper2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vehicleLapTimesEntityToModelMapper = (VehicleLapTimesEntityToModelMapper) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((LapTime) MapperKt.mapWith((VehicleLapTimeEntity) it2.next(), vehicleLapTimesEntityToModelMapper));
            }
            return arrayList;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitLapTimesRepository
    public Object getLapTimes(String str, List<String> list, Continuation<? super List<LapTime>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04102(str, list, null), continuation);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$isAlreadySaved$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitLapTimesRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl$isAlreadySaved$2", f = "CircuitLapTimesRepository.kt", i = {}, l = {UCrop.REQUEST_CROP}, m = "invokeSuspend", n = {}, nl = {70}, s = {}, v = 2)
    static final class C04112 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04112(String str, Continuation<? super C04112> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitLapTimesRepositoryImpl.this.new C04112(this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C04112) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CircuitLapTimesRepositoryImpl.this.vehicleLapTimesDao.getLapTimeById(this.$name, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(((VehicleLapTimeEntity) obj) != null);
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitLapTimesRepository
    public Object isAlreadySaved(String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04112(str, null), continuation);
    }
}
