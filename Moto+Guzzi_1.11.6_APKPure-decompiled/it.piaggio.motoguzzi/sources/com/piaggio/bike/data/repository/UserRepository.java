package com.piaggio.bike.data.repository;

import com.piaggio.bike.data.Result;
import com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource;
import com.piaggio.bike.data.remote.entity.response.DeleteAccountResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/data/repository/UserRepository;", "", "remoteDataSource", "Lcom/piaggio/bike/data/remote/DeleteAccountRemoteDataSource;", "<init>", "(Lcom/piaggio/bike/data/remote/DeleteAccountRemoteDataSource;)V", "deleteAccountRepo", "Lcom/piaggio/bike/data/Result;", "Lcom/piaggio/bike/data/remote/entity/response/DeleteAccountResponse;", "brand", "", "email", "user_id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserRepository {
    private final DeleteAccountRemoteDataSource remoteDataSource;

    @Inject
    public UserRepository(DeleteAccountRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        this.remoteDataSource = remoteDataSource;
    }

    public final Object deleteAccountRepo(String str, String str2, String str3, Continuation<? super Result<DeleteAccountResponse>> continuation) {
        return this.remoteDataSource.deleteUserAccount(str, str2, str3, continuation);
    }
}
