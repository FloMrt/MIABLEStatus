package com.piaggio.bike.core.di.module;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.GsonBuilder;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.core.di.qualifier.CornerByCorner;
import com.piaggio.bike.core.di.qualifier.Dealer;
import com.piaggio.bike.core.di.qualifier.HDS;
import com.piaggio.bike.core.di.qualifier.NavigatorLicense;
import com.piaggio.bike.core.di.qualifier.Sos;
import com.piaggio.bike.core.di.qualifier.UnlockAdvancedFeature;
import com.piaggio.bike.data.remote.api.CornerByCornerApi;
import com.piaggio.bike.data.remote.api.DealerApi;
import com.piaggio.bike.data.remote.api.HDSApi;
import com.piaggio.bike.data.remote.api.NavigatorApi;
import com.piaggio.bike.data.remote.api.UnlockApi;
import com.piaggio.bike.data.remote.api.UserApi;
import com.piaggio.bike.data.remote.api.authenticator.CornerByCornerAuthenticator;
import com.piaggio.bike.data.remote.api.authenticator.SosAuthenticator;
import com.piaggio.bike.data.remote.api.authenticator.UnlockFeatureAuthenticator;
import com.piaggio.bike.data.remote.api.interceptor.AppDefaultInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.CornerByCornerInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.HDSInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.NavigatorLicenseInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.SosInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.UnlockFeatureInterceptor;
import com.piaggio.bike.data.remote.api.service.SosApi;
import dagger.Module;
import dagger.Provides;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: NetworkModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u001a\u0010\u0013\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0012\u0010\u0017\u001a\u00020\u00182\b\b\u0001\u0010\u0012\u001a\u00020\rH\u0007J\b\u0010\u0019\u001a\u00020\u0007H\u0007J\u001c\u0010\u001a\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u0007H\u0007J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u001cH\u0007J\u0012\u0010\u001d\u001a\u00020\u001e2\b\b\u0001\u0010\u0012\u001a\u00020\rH\u0007J\u001a\u0010\u001f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0007J\u0012\u0010!\u001a\u00020\"2\b\b\u0001\u0010\u0012\u001a\u00020\rH\u0007J\u0018\u0010#\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u001a\u0010'\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J\u0012\u0010(\u001a\u00020)2\b\b\u0001\u0010\u0012\u001a\u00020\rH\u0007J\u0018\u0010*\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020+2\u0006\u0010%\u001a\u00020,H\u0007J\u001a\u0010-\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J\u0012\u0010.\u001a\u00020/2\b\b\u0001\u0010\u0012\u001a\u00020\rH\u0007J\u0018\u00100\u001a\u00020\t2\u0006\u0010\u0015\u001a\u0002012\u0006\u0010%\u001a\u000202H\u0007J\u0012\u00103\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\tH\u0007J\u0012\u00104\u001a\u0002052\b\b\u0001\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u00106\u001a\u00020\t2\u0006\u0010\u0015\u001a\u000207H\u0002J\f\u00108\u001a\u000209*\u000209H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/piaggio/bike/core/di/module/NetworkModule;", "", "<init>", "()V", "CONNECT_TIMEOUT", "", "provideGsonFactory", "Lretrofit2/converter/gson/GsonConverterFactory;", "provideAuthInterceptorOkHttpClient", "Lokhttp3/OkHttpClient;", "appDefaultInterceptor", "Lcom/piaggio/bike/data/remote/api/interceptor/AppDefaultInterceptor;", "provideRetrofit", "Lretrofit2/Retrofit;", "client", "gsonConverterFactory", "provideUserApi", "Lcom/piaggio/bike/data/remote/api/UserApi;", "retrofit", "provideNavigatorRetrofit", "provideNavigatorLicenseOkHttpClient", "interceptor", "Lcom/piaggio/bike/data/remote/api/interceptor/NavigatorLicenseInterceptor;", "provideNavigatorApi", "Lcom/piaggio/bike/data/remote/api/NavigatorApi;", "provideHDSGsonFactory", "provideHDSRetrofit", "provideHDSOkHttpClient", "Lcom/piaggio/bike/data/remote/api/interceptor/HDSInterceptor;", "provideHDSApi", "Lcom/piaggio/bike/data/remote/api/HDSApi;", "provideDealerRetrofit", "provideDealerOkHttpClient", "provideDealerApi", "Lcom/piaggio/bike/data/remote/api/DealerApi;", "provideSosHttpClient", "Lcom/piaggio/bike/data/remote/api/interceptor/SosInterceptor;", "authenticator", "Lcom/piaggio/bike/data/remote/api/authenticator/SosAuthenticator;", "provideSosRetrofit", "provideSosApi", "Lcom/piaggio/bike/data/remote/api/service/SosApi;", "provideUnlockAdvancedFeatureOkHttpClient", "Lcom/piaggio/bike/data/remote/api/interceptor/UnlockFeatureInterceptor;", "Lcom/piaggio/bike/data/remote/api/authenticator/UnlockFeatureAuthenticator;", "provideUnlockAdvancedFeatureRetrofit", "provideUnlockAdvancedFeatureApi", "Lcom/piaggio/bike/data/remote/api/UnlockApi;", "provideCornerByCornerOkHttpClient", "Lcom/piaggio/bike/data/remote/api/interceptor/CornerByCornerInterceptor;", "Lcom/piaggio/bike/data/remote/api/authenticator/CornerByCornerAuthenticator;", "provideCornerByCornerRetrofit", "provideCornerByCornerApi", "Lcom/piaggio/bike/data/remote/api/CornerByCornerApi;", "provideHttpClient", "Lokhttp3/Interceptor;", "addLoggingInterceptor", "Lokhttp3/OkHttpClient$Builder;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public final class NetworkModule {
    private static final int CONNECT_TIMEOUT = 30;
    public static final NetworkModule INSTANCE = new NetworkModule();

    private final OkHttpClient.Builder addLoggingInterceptor(OkHttpClient.Builder builder) {
        return builder;
    }

    private NetworkModule() {
    }

    @Provides
    public final GsonConverterFactory provideGsonFactory() {
        GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create(new GsonBuilder().enableComplexMapKeySerialization().serializeNulls().setDateFormat(1).setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).setPrettyPrinting().create());
        Intrinsics.checkNotNullExpressionValue(gsonConverterFactoryCreate, "create(...)");
        return gsonConverterFactoryCreate;
    }

    @Provides
    public final OkHttpClient provideAuthInterceptorOkHttpClient(AppDefaultInterceptor appDefaultInterceptor) {
        Intrinsics.checkNotNullParameter(appDefaultInterceptor, "appDefaultInterceptor");
        return provideHttpClient(appDefaultInterceptor);
    }

    @Provides
    @Singleton
    public final Retrofit provideRetrofit(OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.BASE_API_URL).client(client).addConverterFactory(gsonConverterFactory).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @Provides
    @Singleton
    public final UserApi provideUserApi(Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(UserApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (UserApi) objCreate;
    }

    @Provides
    @Singleton
    @NavigatorLicense
    public final Retrofit provideNavigatorRetrofit(@NavigatorLicense OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.BASE_API_URL).client(client).addConverterFactory(gsonConverterFactory).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @Provides
    @NavigatorLicense
    public final OkHttpClient provideNavigatorLicenseOkHttpClient(NavigatorLicenseInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return provideHttpClient(interceptor);
    }

    @Provides
    @Singleton
    public final NavigatorApi provideNavigatorApi(@NavigatorLicense Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(NavigatorApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (NavigatorApi) objCreate;
    }

    @Provides
    @HDS
    public final GsonConverterFactory provideHDSGsonFactory() {
        GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create(new GsonBuilder().enableComplexMapKeySerialization().create());
        Intrinsics.checkNotNullExpressionValue(gsonConverterFactoryCreate, "create(...)");
        return gsonConverterFactoryCreate;
    }

    @Provides
    @Singleton
    @HDS
    public final Retrofit provideHDSRetrofit(@HDS OkHttpClient client, @HDS GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.BASE_HDS_API_URL).client(client).addConverterFactory(gsonConverterFactory).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @Provides
    @HDS
    public final OkHttpClient provideHDSOkHttpClient(HDSInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return provideHttpClient(interceptor);
    }

    @Provides
    @Singleton
    public final HDSApi provideHDSApi(@HDS Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(HDSApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (HDSApi) objCreate;
    }

    @Provides
    @Singleton
    @Dealer
    public final Retrofit provideDealerRetrofit(@Dealer OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.BASE_DEALER_API_URL).client(client).addConverterFactory(gsonConverterFactory).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @Provides
    @Dealer
    public final OkHttpClient provideDealerOkHttpClient(AppDefaultInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return provideHttpClient(interceptor);
    }

    @Provides
    @Singleton
    public final DealerApi provideDealerApi(@Dealer Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(DealerApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DealerApi) objCreate;
    }

    @Provides
    @Singleton
    @Sos
    public final OkHttpClient provideSosHttpClient(SosInterceptor interceptor, SosAuthenticator authenticator) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(authenticator, "authenticator");
        return addLoggingInterceptor(new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS)).addInterceptor(interceptor).authenticator(authenticator).build();
    }

    @Provides
    @Singleton
    @Sos
    public final Retrofit provideSosRetrofit(@Sos OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.BASE_SOS_API_URL).client(client).addConverterFactory(gsonConverterFactory).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @Provides
    @Singleton
    public final SosApi provideSosApi(@Sos Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(SosApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SosApi) objCreate;
    }

    @UnlockAdvancedFeature
    @Provides
    public final OkHttpClient provideUnlockAdvancedFeatureOkHttpClient(UnlockFeatureInterceptor interceptor, UnlockFeatureAuthenticator authenticator) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(authenticator, "authenticator");
        return addLoggingInterceptor(new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS)).addInterceptor(interceptor).authenticator(authenticator).build();
    }

    @UnlockAdvancedFeature
    @Provides
    @Singleton
    public final Retrofit provideUnlockAdvancedFeatureRetrofit(@UnlockAdvancedFeature OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(gsonConverterFactory, "gsonConverterFactory");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.BASE_UNLOCK_API_URL).client(client).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().enableComplexMapKeySerialization().serializeNulls().setDateFormat(1).setPrettyPrinting().create())).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @Provides
    @Singleton
    public final UnlockApi provideUnlockAdvancedFeatureApi(@UnlockAdvancedFeature Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(UnlockApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (UnlockApi) objCreate;
    }

    @Provides
    @CornerByCorner
    public final OkHttpClient provideCornerByCornerOkHttpClient(CornerByCornerInterceptor interceptor, CornerByCornerAuthenticator authenticator) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(authenticator, "authenticator");
        return addLoggingInterceptor(new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS)).addInterceptor(interceptor).authenticator(authenticator).build();
    }

    @Provides
    @CornerByCorner
    public final Retrofit provideCornerByCornerRetrofit(@CornerByCorner OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(BuildConfig.BASE_CORNER_API_URL).client(client).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().setDateFormat(1).create())).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    @Provides
    public final CornerByCornerApi provideCornerByCornerApi(@CornerByCorner Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(CornerByCornerApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CornerByCornerApi) objCreate;
    }

    private final OkHttpClient provideHttpClient(Interceptor interceptor) {
        return addLoggingInterceptor(new OkHttpClient().newBuilder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS)).addInterceptor(interceptor).build();
    }
}
