package com.piaggio.bike.data.repository;

import com.piaggio.bike.core.extension.MapperKt;
import com.piaggio.bike.data.mapper.CornerByCornerSettingEntityToModelMapper;
import com.piaggio.bike.data.mapper.CornerByCornerSettingToEntityMapper;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.database.dao.CornerByCornerSettingDao;
import com.piaggio.bike.database.entities.CornerByCornerSettingEntity;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.jexl2.parser.ParserConstants;

/* JADX INFO: compiled from: CircuitSettingsRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/repository/CircuitSettingsRepositoryImpl;", "Lcom/piaggio/bike/data/repository/CircuitSettingsRepository;", "cornerByCornerSettingDao", "Lcom/piaggio/bike/database/dao/CornerByCornerSettingDao;", "<init>", "(Lcom/piaggio/bike/database/dao/CornerByCornerSettingDao;)V", "saveCornerByCornerSettings", "", "data", "", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "([Lcom/piaggio/bike/data/model/CornerByCornerSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCornerByCornerSettings", "", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCornerByCornerSettings", "circuitId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCornerByCornerSetting", "id", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitSettingsRepositoryImpl implements CircuitSettingsRepository {
    private final CornerByCornerSettingDao cornerByCornerSettingDao;

    @Inject
    public CircuitSettingsRepositoryImpl(CornerByCornerSettingDao cornerByCornerSettingDao) {
        Intrinsics.checkNotNullParameter(cornerByCornerSettingDao, "cornerByCornerSettingDao");
        this.cornerByCornerSettingDao = cornerByCornerSettingDao;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$saveCornerByCornerSettings$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSettingsRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$saveCornerByCornerSettings$2", f = "CircuitSettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04162 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CornerByCornerSetting[] $data;
        int label;
        final /* synthetic */ CircuitSettingsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04162(CornerByCornerSetting[] cornerByCornerSettingArr, CircuitSettingsRepositoryImpl circuitSettingsRepositoryImpl, Continuation<? super C04162> continuation) {
            super(2, continuation);
            this.$data = cornerByCornerSettingArr;
            this.this$0 = circuitSettingsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04162(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04162) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CornerByCornerSettingToEntityMapper cornerByCornerSettingToEntityMapper = new CornerByCornerSettingToEntityMapper();
            CornerByCornerSetting[] cornerByCornerSettingArr = this.$data;
            CircuitSettingsRepositoryImpl circuitSettingsRepositoryImpl = this.this$0;
            for (CornerByCornerSetting cornerByCornerSetting : cornerByCornerSettingArr) {
                circuitSettingsRepositoryImpl.cornerByCornerSettingDao.insertOrUpdate(MapperKt.mapWith(cornerByCornerSetting, cornerByCornerSettingToEntityMapper));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitSettingsRepository
    public Object saveCornerByCornerSettings(CornerByCornerSetting[] cornerByCornerSettingArr, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C04162(cornerByCornerSettingArr, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$getAllCornerByCornerSettings$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSettingsRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$getAllCornerByCornerSettings$2", f = "CircuitSettingsRepository.kt", i = {0}, l = {43}, m = "invokeSuspend", n = {"mapper"}, nl = {44}, s = {"L$0"}, v = 2)
    static final class C04142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CornerByCornerSetting>>, Object> {
        final /* synthetic */ String $userId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04142(String str, Continuation<? super C04142> continuation) {
            super(2, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitSettingsRepositoryImpl.this.new C04142(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CornerByCornerSetting>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<CornerByCornerSetting>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<CornerByCornerSetting>> continuation) {
            return ((C04142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CornerByCornerSettingEntityToModelMapper cornerByCornerSettingEntityToModelMapper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CornerByCornerSettingEntityToModelMapper cornerByCornerSettingEntityToModelMapper2 = new CornerByCornerSettingEntityToModelMapper();
                this.L$0 = cornerByCornerSettingEntityToModelMapper2;
                this.label = 1;
                Object all = CircuitSettingsRepositoryImpl.this.cornerByCornerSettingDao.getAll(this.$userId, this);
                if (all == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = all;
                cornerByCornerSettingEntityToModelMapper = cornerByCornerSettingEntityToModelMapper2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cornerByCornerSettingEntityToModelMapper = (CornerByCornerSettingEntityToModelMapper) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((CornerByCornerSetting) MapperKt.mapWith((CornerByCornerSettingEntity) it2.next(), cornerByCornerSettingEntityToModelMapper));
            }
            return arrayList;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitSettingsRepository
    public Object getAllCornerByCornerSettings(String str, Continuation<? super List<CornerByCornerSetting>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04142(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$getCornerByCornerSettings$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSettingsRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$getCornerByCornerSettings$2", f = "CircuitSettingsRepository.kt", i = {0}, l = {54}, m = "invokeSuspend", n = {"mapper"}, nl = {55}, s = {"L$0"}, v = 2)
    static final class C04152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CornerByCornerSetting>>, Object> {
        final /* synthetic */ String $circuitId;
        final /* synthetic */ String $userId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04152(String str, String str2, Continuation<? super C04152> continuation) {
            super(2, continuation);
            this.$circuitId = str;
            this.$userId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitSettingsRepositoryImpl.this.new C04152(this.$circuitId, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CornerByCornerSetting>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<CornerByCornerSetting>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<CornerByCornerSetting>> continuation) {
            return ((C04152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CornerByCornerSettingEntityToModelMapper cornerByCornerSettingEntityToModelMapper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CornerByCornerSettingEntityToModelMapper cornerByCornerSettingEntityToModelMapper2 = new CornerByCornerSettingEntityToModelMapper();
                this.L$0 = cornerByCornerSettingEntityToModelMapper2;
                this.label = 1;
                Object byId = CircuitSettingsRepositoryImpl.this.cornerByCornerSettingDao.getById(this.$circuitId, this.$userId, this);
                if (byId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = byId;
                cornerByCornerSettingEntityToModelMapper = cornerByCornerSettingEntityToModelMapper2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cornerByCornerSettingEntityToModelMapper = (CornerByCornerSettingEntityToModelMapper) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((CornerByCornerSetting) MapperKt.mapWith((CornerByCornerSettingEntity) it2.next(), cornerByCornerSettingEntityToModelMapper));
            }
            return arrayList;
        }
    }

    @Override // com.piaggio.bike.data.repository.CircuitSettingsRepository
    public Object getCornerByCornerSettings(String str, String str2, Continuation<? super List<CornerByCornerSetting>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04152(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$deleteCornerByCornerSetting$2, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitSettingsRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl$deleteCornerByCornerSetting$2", f = "CircuitSettingsRepository.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, nl = {ParserConstants.STRING_LITERAL}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitSettingsRepositoryImpl.this.new AnonymousClass2(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CircuitSettingsRepositoryImpl.this.cornerByCornerSettingDao.deleteById(this.$id, this) == coroutine_suspended) {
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

    @Override // com.piaggio.bike.data.repository.CircuitSettingsRepository
    public Object deleteCornerByCornerSetting(String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
