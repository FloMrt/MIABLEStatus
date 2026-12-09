package com.piaggio.bike.ui.user;

import com.piaggio.bike.data.repository.UserRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class UserViewModel_Factory implements Factory<UserViewModel> {
    private final Provider<UserRepository> userRepositoryProvider;

    private UserViewModel_Factory(Provider<UserRepository> userRepositoryProvider) {
        this.userRepositoryProvider = userRepositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UserViewModel get() {
        return newInstance(this.userRepositoryProvider.get());
    }

    public static UserViewModel_Factory create(Provider<UserRepository> userRepositoryProvider) {
        return new UserViewModel_Factory(userRepositoryProvider);
    }

    public static UserViewModel newInstance(UserRepository userRepository) {
        return new UserViewModel(userRepository);
    }
}
