package com.piaggio.bike;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.gson.Gson;
import com.piaggio.bike.core.di.module.AppModule_ProvideGsonFactory;
import com.piaggio.bike.core.di.module.AppModule_ProvideInAppConsumerFactory;
import com.piaggio.bike.core.di.module.ConstantModule_ProvideBrandFactory;
import com.piaggio.bike.core.di.module.DispatcherModule_ProvidesIODispatcherFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideActivityDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideCircuitDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideCornerByCornerSettingDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideDatabaseFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideNavigatorLicenseDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideReminderDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideRouteDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideSosConnectionDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideVehicleDaoFactory;
import com.piaggio.bike.core.di.module.LocalDataModule_ProvideVehicleLapTimesDaoFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideAuthInterceptorOkHttpClientFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideCornerByCornerApiFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideCornerByCornerOkHttpClientFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideCornerByCornerRetrofitFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideDealerApiFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideDealerOkHttpClientFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideDealerRetrofitFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideGsonFactoryFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideHDSApiFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideHDSGsonFactoryFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideHDSOkHttpClientFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideHDSRetrofitFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideNavigatorApiFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideNavigatorLicenseOkHttpClientFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideNavigatorRetrofitFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideRetrofitFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideSosApiFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideSosHttpClientFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideSosRetrofitFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideUnlockAdvancedFeatureApiFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideUnlockAdvancedFeatureOkHttpClientFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideUnlockAdvancedFeatureRetrofitFactory;
import com.piaggio.bike.core.di.module.NetworkModule_ProvideUserApiFactory;
import com.piaggio.bike.core.di.module.RepositoryModule_ProvideCircuitLapTimesRepositoryFactory;
import com.piaggio.bike.core.di.module.RepositoryModule_ProvideCircuitSettingsRepositoryFactory;
import com.piaggio.bike.core.di.module.RepositoryModule_ProvideCircuitsRepositoryFactory;
import com.piaggio.bike.core.di.module.RepositoryModule_ProvideHDSRepositoryFactory;
import com.piaggio.bike.core.di.module.RepositoryModule_ProvideSosRepositoryFactory;
import com.piaggio.bike.core.di.module.RepositoryModule_ProvideUnlockFeatureRepositoryFactory;
import com.piaggio.bike.core.di.module.RepositoryModule_ProvideUserRepositoryFactory;
import com.piaggio.bike.data.backupdata.BackupDataManager;
import com.piaggio.bike.data.backupdata.BackupDataManagerImpl;
import com.piaggio.bike.data.backupdata.BluetoothConnectionRestorer;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.gpx.RouteManagerImpl;
import com.piaggio.bike.data.hds.HDSManager;
import com.piaggio.bike.data.hds.HDSManagerImpl;
import com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource;
import com.piaggio.bike.data.local.RouteLocalDataSource;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.manager.CornerByCornerManagerImpl;
import com.piaggio.bike.data.manager.DealerManager;
import com.piaggio.bike.data.manager.DealerManagerImpl;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl;
import com.piaggio.bike.data.manager.UnlockFeatureManager;
import com.piaggio.bike.data.manager.UnlockFeatureManagerImpl;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.permissions.AppPermissionManagerImpl;
import com.piaggio.bike.data.remote.DealerRemoteDataSource;
import com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource;
import com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource;
import com.piaggio.bike.data.remote.api.CornerByCornerApi;
import com.piaggio.bike.data.remote.api.DealerApi;
import com.piaggio.bike.data.remote.api.HDSApi;
import com.piaggio.bike.data.remote.api.NavigatorApi;
import com.piaggio.bike.data.remote.api.UnlockApi;
import com.piaggio.bike.data.remote.api.UserApi;
import com.piaggio.bike.data.remote.api.authenticator.CornerByCornerAuthenticator;
import com.piaggio.bike.data.remote.api.authenticator.HDSTokenProvider;
import com.piaggio.bike.data.remote.api.authenticator.SosAuthenticator;
import com.piaggio.bike.data.remote.api.authenticator.UnlockFeatureAuthenticator;
import com.piaggio.bike.data.remote.api.interceptor.AppDefaultInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.CornerByCornerInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.HDSInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.NavigatorLicenseInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.SosInterceptor;
import com.piaggio.bike.data.remote.api.interceptor.UnlockFeatureInterceptor;
import com.piaggio.bike.data.remote.api.service.SosApi;
import com.piaggio.bike.data.repository.CircuitLapTimesRepository;
import com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl;
import com.piaggio.bike.data.repository.CircuitSettingsRepository;
import com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl;
import com.piaggio.bike.data.repository.CircuitsRepository;
import com.piaggio.bike.data.repository.CircuitsRepositoryImpl;
import com.piaggio.bike.data.repository.HDSRepository;
import com.piaggio.bike.data.repository.HDSRepositoryImpl;
import com.piaggio.bike.data.repository.SosRepository;
import com.piaggio.bike.data.repository.SosRepositoryImpl;
import com.piaggio.bike.data.repository.UnlockFeatureRepository;
import com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl;
import com.piaggio.bike.data.repository.UserRepository;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.service.VehicleService_MembersInjector;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.sos.SosManagerImpl;
import com.piaggio.bike.data.sos.SosNotificationManager;
import com.piaggio.bike.data.sos.SosNotificationManagerImpl;
import com.piaggio.bike.data.sos.SosObserverManager;
import com.piaggio.bike.data.sos.SosSoundAlertManager;
import com.piaggio.bike.data.sos.SosSoundAlertManagerImpl;
import com.piaggio.bike.data.worker.SOSFallReportWorker;
import com.piaggio.bike.data.worker.SOSFallReportWorker_AssistedFactory;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.CircuitDao;
import com.piaggio.bike.database.dao.CornerByCornerSettingDao;
import com.piaggio.bike.database.dao.NavigatorLicenseDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.RouteDao;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.dao.VehicleLapTimesDao;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.ui.authentication.fragment.AuthenticationFragment;
import com.piaggio.bike.ui.authentication.fragment.SignInFragment;
import com.piaggio.bike.ui.authentication.fragment.SignInFragment_MembersInjector;
import com.piaggio.bike.ui.community.CommunityFragment;
import com.piaggio.bike.ui.community.CommunityFragment_MembersInjector;
import com.piaggio.bike.ui.community.photo.PhotoActivity;
import com.piaggio.bike.ui.community.photo.camera.CameraFragment;
import com.piaggio.bike.ui.community.photo.camera.CameraFragment_MembersInjector;
import com.piaggio.bike.ui.community.photo.viewer.PhotoViewerFragment;
import com.piaggio.bike.ui.home.HomeActivity;
import com.piaggio.bike.ui.home.HomeActivity_MembersInjector;
import com.piaggio.bike.ui.home.HomeFragment;
import com.piaggio.bike.ui.home.HomeFragment_MembersInjector;
import com.piaggio.bike.ui.home.HomeMenuFragment;
import com.piaggio.bike.ui.home.HomeReminderFragment;
import com.piaggio.bike.ui.home.viewmodel.SosHomeViewModel;
import com.piaggio.bike.ui.home.viewmodel.SosHomeViewModel_HiltModules;
import com.piaggio.bike.ui.home.viewmodel.SosHomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.home.viewmodel.SosHomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel_HiltModules;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.maps.detail.MapDetailFragment;
import com.piaggio.bike.ui.maps.detail.MapDetailViewModel;
import com.piaggio.bike.ui.maps.detail.MapDetailViewModel_HiltModules;
import com.piaggio.bike.ui.maps.detail.MapDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.maps.detail.MapDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment;
import com.piaggio.bike.ui.navigator.gpx.GpxActivity;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel;
import com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity_MembersInjector;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseActivity;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity;
import com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloadActivity;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment_MembersInjector;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment_MembersInjector;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetViewModel;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.settings.SettingsActivity;
import com.piaggio.bike.ui.settings.SettingsFragment;
import com.piaggio.bike.ui.settings.VehicleInfoFragment;
import com.piaggio.bike.ui.settings.VehicleInfoFragment_MembersInjector;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel_HiltModules;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataActivity;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataFragment;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataViewModel;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataViewModel_HiltModules;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.settings.backup.tutorial.TutorialBackupActivity;
import com.piaggio.bike.ui.settings.backup.tutorial.dialog.TutorialBackupBottomSheetDialogFragment;
import com.piaggio.bike.ui.settings.backup.tutorial.screen.TutorialBackupFragment;
import com.piaggio.bike.ui.sos.SosContactActivity;
import com.piaggio.bike.ui.sos.SosEventActivity;
import com.piaggio.bike.ui.sos.contact.SosContactFragment;
import com.piaggio.bike.ui.sos.contact.SosContactViewModel;
import com.piaggio.bike.ui.sos.contact.SosContactViewModel_HiltModules;
import com.piaggio.bike.ui.sos.contact.SosContactViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.sos.contact.SosContactViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment_MembersInjector;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel_HiltModules;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.sos.main.SosFragment;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel_HiltModules;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.sos.request.SosRequestFragment;
import com.piaggio.bike.ui.sos.request.SosRequestViewModel;
import com.piaggio.bike.ui.sos.request.SosRequestViewModel_HiltModules;
import com.piaggio.bike.ui.sos.request.SosRequestViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.sos.request.SosRequestViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventViewModel;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventViewModel_HiltModules;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactViewModel;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactViewModel_HiltModules;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity;
import com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity_MembersInjector;
import com.piaggio.bike.ui.sos.tutorial.SosTutorialFragment;
import com.piaggio.bike.ui.sos.widget.SosWidgetFragment;
import com.piaggio.bike.ui.sos.widget.SosWidgetViewModel;
import com.piaggio.bike.ui.sos.widget.SosWidgetViewModel_HiltModules;
import com.piaggio.bike.ui.sos.widget.SosWidgetViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.sos.widget.SosWidgetViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.splash.SplashActivity;
import com.piaggio.bike.ui.splash.SplashActivity_MembersInjector;
import com.piaggio.bike.ui.user.DeleteAccountFragment;
import com.piaggio.bike.ui.user.DeleteAccountFragment_MembersInjector;
import com.piaggio.bike.ui.user.UserViewModel;
import com.piaggio.bike.ui.user.UserViewModel_HiltModules;
import com.piaggio.bike.ui.user.UserViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.user.UserViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.configuration.VehicleDetailActivity;
import com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment;
import com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment_MembersInjector;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesViewModel;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.widget.LockUnlockWidgetFragment;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetFragment;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetViewModel;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.piaggio.bike.ui.vehicle.pairing.PairingActivity;
import com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment;
import com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment_MembersInjector;
import com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment;
import com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment_MembersInjector;
import com.piaggio.bike.utils.InAppConsumer;
import com.piaggio.bike.utils.LocationHelper;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DelegateFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import it.dtales.aprilia.navigator.OfflineMapManager;
import it.dtales.aprilia.navigator.gpx.GpxRouteParser;
import it.dtales.aprilia.navigator.gpx.GpxRouteParserImpl;
import java.util.Map;
import java.util.Set;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class DaggerPiaggioApplication_HiltComponents_SingletonC {
    private DaggerPiaggioApplication_HiltComponents_SingletonC() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ApplicationContextModule applicationContextModule;

        private Builder() {
        }

        public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
            this.applicationContextModule = (ApplicationContextModule) Preconditions.checkNotNull(applicationContextModule);
            return this;
        }

        public PiaggioApplication_HiltComponents.SingletonC build() {
            Preconditions.checkBuilderRequirement(this.applicationContextModule, ApplicationContextModule.class);
            return new SingletonCImpl(this.applicationContextModule);
        }
    }

    private static final class ActivityRetainedCBuilder implements PiaggioApplication_HiltComponents.ActivityRetainedC.Builder {
        private SavedStateHandleHolder savedStateHandleHolder;
        private final SingletonCImpl singletonCImpl;

        private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public ActivityRetainedCBuilder savedStateHandleHolder(SavedStateHandleHolder savedStateHandleHolder) {
            this.savedStateHandleHolder = (SavedStateHandleHolder) Preconditions.checkNotNull(savedStateHandleHolder);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public PiaggioApplication_HiltComponents.ActivityRetainedC build() {
            Preconditions.checkBuilderRequirement(this.savedStateHandleHolder, SavedStateHandleHolder.class);
            return new ActivityRetainedCImpl(this.singletonCImpl, this.savedStateHandleHolder);
        }
    }

    private static final class ActivityCBuilder implements PiaggioApplication_HiltComponents.ActivityC.Builder {
        private Activity activity;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;

        private ActivityCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public ActivityCBuilder activity(Activity activity) {
            this.activity = (Activity) Preconditions.checkNotNull(activity);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public PiaggioApplication_HiltComponents.ActivityC build() {
            Preconditions.checkBuilderRequirement(this.activity, Activity.class);
            return new ActivityCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activity);
        }
    }

    private static final class FragmentCBuilder implements PiaggioApplication_HiltComponents.FragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private Fragment fragment;
        private final SingletonCImpl singletonCImpl;

        private FragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public FragmentCBuilder fragment(Fragment fragment) {
            this.fragment = (Fragment) Preconditions.checkNotNull(fragment);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public PiaggioApplication_HiltComponents.FragmentC build() {
            Preconditions.checkBuilderRequirement(this.fragment, Fragment.class);
            return new FragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragment);
        }
    }

    private static final class ViewWithFragmentCBuilder implements PiaggioApplication_HiltComponents.ViewWithFragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public ViewWithFragmentCBuilder view(View view) {
            this.view = (View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public PiaggioApplication_HiltComponents.ViewWithFragmentC build() {
            Preconditions.checkBuilderRequirement(this.view, View.class);
            return new ViewWithFragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl, this.view);
        }
    }

    private static final class ViewCBuilder implements PiaggioApplication_HiltComponents.ViewC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public ViewCBuilder view(View view) {
            this.view = (View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public PiaggioApplication_HiltComponents.ViewC build() {
            Preconditions.checkBuilderRequirement(this.view, View.class);
            return new ViewCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.view);
        }
    }

    private static final class ViewModelCBuilder implements PiaggioApplication_HiltComponents.ViewModelC.Builder {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private SavedStateHandle savedStateHandle;
        private final SingletonCImpl singletonCImpl;
        private ViewModelLifecycle viewModelLifecycle;

        private ViewModelCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
            this.savedStateHandle = (SavedStateHandle) Preconditions.checkNotNull(handle);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
            this.viewModelLifecycle = (ViewModelLifecycle) Preconditions.checkNotNull(viewModelLifecycle);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public PiaggioApplication_HiltComponents.ViewModelC build() {
            Preconditions.checkBuilderRequirement(this.savedStateHandle, SavedStateHandle.class);
            Preconditions.checkBuilderRequirement(this.viewModelLifecycle, ViewModelLifecycle.class);
            return new ViewModelCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.savedStateHandle, this.viewModelLifecycle);
        }
    }

    private static final class ServiceCBuilder implements PiaggioApplication_HiltComponents.ServiceC.Builder {
        private Service service;
        private final SingletonCImpl singletonCImpl;

        private ServiceCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public ServiceCBuilder service(Service service) {
            this.service = (Service) Preconditions.checkNotNull(service);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public PiaggioApplication_HiltComponents.ServiceC build() {
            Preconditions.checkBuilderRequirement(this.service, Service.class);
            return new ServiceCImpl(this.singletonCImpl, this.service);
        }
    }

    private static final class ViewWithFragmentCImpl extends PiaggioApplication_HiltComponents.ViewWithFragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

        ViewWithFragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, View viewParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }
    }

    private static final class FragmentCImpl extends PiaggioApplication_HiltComponents.FragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl = this;
        private final SingletonCImpl singletonCImpl;

        @Override // com.piaggio.bike.ui.authentication.fragment.AuthenticationFragment_GeneratedInjector
        public void injectAuthenticationFragment(AuthenticationFragment authenticationFragment) {
        }

        @Override // com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment_GeneratedInjector
        public void injectBackupDataFragment(BackupDataFragment backupDataFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment_GeneratedInjector
        public void injectCXCFileUploadFragment(CXCFileUploadFragment cXCFileUploadFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment_GeneratedInjector
        public void injectCircuitAllRideDataFragment(CircuitAllRideDataFragment circuitAllRideDataFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment_GeneratedInjector
        public void injectCircuitDetailFragment(CircuitDetailFragment circuitDetailFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment_GeneratedInjector
        public void injectCircuitSectionSettingFragment(CircuitSectionSettingFragment circuitSectionSettingFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment_GeneratedInjector
        public void injectCircuitSettingFragment(CircuitSettingFragment circuitSettingFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment_GeneratedInjector
        public void injectCircuitsFragment(CircuitsFragment circuitsFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetFragment_GeneratedInjector
        public void injectCornerByCornerWidgetFragment(CornerByCornerWidgetFragment cornerByCornerWidgetFragment) {
        }

        @Override // com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment_GeneratedInjector
        public void injectDealerLocatorFragment(DealerLocatorFragment dealerLocatorFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment_GeneratedInjector
        public void injectEditRouteFragment(EditRouteFragment editRouteFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment_GeneratedInjector
        public void injectFeatureCatalogFragment(FeatureCatalogFragment featureCatalogFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment_GeneratedInjector
        public void injectFeaturePurchaseDetailFragment(FeaturePurchaseDetailFragment featurePurchaseDetailFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment_GeneratedInjector
        public void injectFeaturePurchaseProcessFragment(FeaturePurchaseProcessFragment featurePurchaseProcessFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment_GeneratedInjector
        public void injectGpxRoutesFragment(GpxRoutesFragment gpxRoutesFragment) {
        }

        @Override // com.piaggio.bike.ui.home.HomeMenuFragment_GeneratedInjector
        public void injectHomeMenuFragment(HomeMenuFragment homeMenuFragment) {
        }

        @Override // com.piaggio.bike.ui.home.HomeReminderFragment_GeneratedInjector
        public void injectHomeReminderFragment(HomeReminderFragment homeReminderFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment_GeneratedInjector
        public void injectImportRouteFragment(ImportRouteFragment importRouteFragment) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.widget.LockUnlockWidgetFragment_GeneratedInjector
        public void injectLockUnlockWidgetFragment(LockUnlockWidgetFragment lockUnlockWidgetFragment) {
        }

        @Override // com.piaggio.bike.ui.maps.detail.MapDetailFragment_GeneratedInjector
        public void injectMapDetailFragment(MapDetailFragment mapDetailFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment_GeneratedInjector
        public void injectNavigatorLicenseDetailFragment(NavigatorLicenseDetailFragment navigatorLicenseDetailFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment_GeneratedInjector
        public void injectNavigatorPurchaseFragment(NavigatorPurchaseFragment navigatorPurchaseFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity_NavigatorSettingFragment_GeneratedInjector
        public void injectNavigatorSettingsActivity_NavigatorSettingFragment(NavigatorSettingsActivity.NavigatorSettingFragment navigatorSettingFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity_LanguagesFragment_GeneratedInjector
        public void injectNavigatorSettingsLanguageActivity_LanguagesFragment(NavigatorSettingsLanguageActivity.LanguagesFragment languagesFragment) {
        }

        @Override // com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment_GeneratedInjector
        public void injectNavigatorWidgetFragment(NavigatorWidgetFragment navigatorWidgetFragment) {
        }

        @Override // com.piaggio.bike.ui.community.photo.viewer.PhotoViewerFragment_GeneratedInjector
        public void injectPhotoViewerFragment(PhotoViewerFragment photoViewerFragment) {
        }

        @Override // com.piaggio.bike.ui.settings.backup.restore.RestoreDataFragment_GeneratedInjector
        public void injectRestoreDataFragment(RestoreDataFragment restoreDataFragment) {
        }

        @Override // com.piaggio.bike.ui.settings.SettingsFragment_GeneratedInjector
        public void injectSettingsFragment(SettingsFragment settingsFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.contact.SosContactFragment_GeneratedInjector
        public void injectSosContactFragment(SosContactFragment sosContactFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.main.SosFragment_GeneratedInjector
        public void injectSosFragment(SosFragment sosFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment_GeneratedInjector
        public void injectSosReceivedEventFragment(SosReceivedEventFragment sosReceivedEventFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.request.SosRequestFragment_GeneratedInjector
        public void injectSosRequestFragment(SosRequestFragment sosRequestFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment_GeneratedInjector
        public void injectSosSentEventFragment(SosSentEventFragment sosSentEventFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment_GeneratedInjector
        public void injectSosSetAsPrimaryContactFragment(SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.tutorial.SosTutorialFragment_GeneratedInjector
        public void injectSosTutorialFragment(SosTutorialFragment sosTutorialFragment) {
        }

        @Override // com.piaggio.bike.ui.sos.widget.SosWidgetFragment_GeneratedInjector
        public void injectSosWidgetFragment(SosWidgetFragment sosWidgetFragment) {
        }

        @Override // com.piaggio.bike.ui.settings.backup.tutorial.dialog.TutorialBackupBottomSheetDialogFragment_GeneratedInjector
        public void injectTutorialBackupBottomSheetDialogFragment(TutorialBackupBottomSheetDialogFragment tutorialBackupBottomSheetDialogFragment) {
        }

        @Override // com.piaggio.bike.ui.settings.backup.tutorial.screen.TutorialBackupFragment_GeneratedInjector
        public void injectTutorialBackupFragment(TutorialBackupFragment tutorialBackupFragment) {
        }

        FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, Fragment fragmentParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // com.piaggio.bike.ui.authentication.fragment.SignInFragment_GeneratedInjector
        public void injectSignInFragment(SignInFragment signInFragment) {
            injectSignInFragment2(signInFragment);
        }

        @Override // com.piaggio.bike.ui.community.CommunityFragment_GeneratedInjector
        public void injectCommunityFragment(CommunityFragment communityFragment) {
            injectCommunityFragment2(communityFragment);
        }

        @Override // com.piaggio.bike.ui.community.photo.camera.CameraFragment_GeneratedInjector
        public void injectCameraFragment(CameraFragment cameraFragment) {
            injectCameraFragment2(cameraFragment);
        }

        @Override // com.piaggio.bike.ui.home.HomeFragment_GeneratedInjector
        public void injectHomeFragment(HomeFragment homeFragment) {
            injectHomeFragment2(homeFragment);
        }

        @Override // com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment_GeneratedInjector
        public void injectNavigatorMapDownloaderFragment(NavigatorMapDownloaderFragment navigatorMapDownloaderFragment) {
            injectNavigatorMapDownloaderFragment2(navigatorMapDownloaderFragment);
        }

        @Override // com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment_GeneratedInjector
        public void injectNavigatorMapDownloaderListFragment(NavigatorMapDownloaderListFragment navigatorMapDownloaderListFragment) {
            injectNavigatorMapDownloaderListFragment2(navigatorMapDownloaderListFragment);
        }

        @Override // com.piaggio.bike.ui.settings.VehicleInfoFragment_GeneratedInjector
        public void injectVehicleInfoFragment(VehicleInfoFragment vehicleInfoFragment) {
            injectVehicleInfoFragment2(vehicleInfoFragment);
        }

        @Override // com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment_GeneratedInjector
        public void injectSosFallEventFragment(SosFallEventFragment sosFallEventFragment) {
            injectSosFallEventFragment2(sosFallEventFragment);
        }

        @Override // com.piaggio.bike.ui.user.DeleteAccountFragment_GeneratedInjector
        public void injectDeleteAccountFragment(DeleteAccountFragment deleteAccountFragment) {
            injectDeleteAccountFragment2(deleteAccountFragment);
        }

        @Override // com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment_GeneratedInjector
        public void injectVehicleListFragment(VehicleListFragment vehicleListFragment) {
            injectVehicleListFragment2(vehicleListFragment);
        }

        @Override // com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment_GeneratedInjector
        public void injectConnectionVehicleSaveFragment(ConnectionVehicleSaveFragment connectionVehicleSaveFragment) {
            injectConnectionVehicleSaveFragment2(connectionVehicleSaveFragment);
        }

        @Override // com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment_GeneratedInjector
        public void injectStatisticsFragment(StatisticsFragment statisticsFragment) {
            injectStatisticsFragment2(statisticsFragment);
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.FragmentEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return this.activityCImpl.getHiltInternalFactoryFactory();
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint
        public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
            return new ViewWithFragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl);
        }

        private SignInFragment injectSignInFragment2(SignInFragment instance) {
            SignInFragment_MembersInjector.injectSosManager(instance, this.singletonCImpl.provideSosManagerProvider.get());
            SignInFragment_MembersInjector.injectHdsManager(instance, this.singletonCImpl.provideHdsManagerProvider.get());
            return instance;
        }

        private CommunityFragment injectCommunityFragment2(CommunityFragment instance2) {
            CommunityFragment_MembersInjector.injectAppPermissionManager(instance2, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance2;
        }

        private CameraFragment injectCameraFragment2(CameraFragment instance3) {
            CameraFragment_MembersInjector.injectAppPermissionManager(instance3, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance3;
        }

        private HomeFragment injectHomeFragment2(HomeFragment instance4) {
            HomeFragment_MembersInjector.injectAppPermissionManager(instance4, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            HomeFragment_MembersInjector.injectSosManager(instance4, this.singletonCImpl.provideSosManagerProvider.get());
            return instance4;
        }

        private NavigatorMapDownloaderFragment injectNavigatorMapDownloaderFragment2(NavigatorMapDownloaderFragment instance5) {
            NavigatorMapDownloaderFragment_MembersInjector.injectOfflineMapManager(instance5, this.singletonCImpl.offlineMapManagerProvider.get());
            return instance5;
        }

        private NavigatorMapDownloaderListFragment injectNavigatorMapDownloaderListFragment2(NavigatorMapDownloaderListFragment instance6) {
            NavigatorMapDownloaderListFragment_MembersInjector.injectOfflineMapManager(instance6, this.singletonCImpl.offlineMapManagerProvider.get());
            return instance6;
        }

        private VehicleInfoFragment injectVehicleInfoFragment2(VehicleInfoFragment instance7) {
            VehicleInfoFragment_MembersInjector.injectAppPermissionManager(instance7, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance7;
        }

        private SosFallEventFragment injectSosFallEventFragment2(SosFallEventFragment instance8) {
            SosFallEventFragment_MembersInjector.injectSosObserverManager(instance8, this.singletonCImpl.sosObserverManagerProvider.get());
            return instance8;
        }

        private DeleteAccountFragment injectDeleteAccountFragment2(DeleteAccountFragment instance9) {
            DeleteAccountFragment_MembersInjector.injectSosManager(instance9, this.singletonCImpl.provideSosManagerProvider.get());
            return instance9;
        }

        private VehicleListFragment injectVehicleListFragment2(VehicleListFragment instance10) {
            VehicleListFragment_MembersInjector.injectAppPermissionManager(instance10, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance10;
        }

        private ConnectionVehicleSaveFragment injectConnectionVehicleSaveFragment2(ConnectionVehicleSaveFragment instance11) {
            ConnectionVehicleSaveFragment_MembersInjector.injectAppPermissionManager(instance11, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance11;
        }

        private StatisticsFragment injectStatisticsFragment2(StatisticsFragment instance12) {
            StatisticsFragment_MembersInjector.injectAppPermissionManager(instance12, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance12;
        }
    }

    private static final class ViewCImpl extends PiaggioApplication_HiltComponents.ViewC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewCImpl viewCImpl = this;

        ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, View viewParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }
    }

    private static final class ActivityCImpl extends PiaggioApplication_HiltComponents.ActivityC {
        private final ActivityCImpl activityCImpl = this;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;

        @Override // com.piaggio.bike.ui.authentication.activity.AuthenticationActivity_GeneratedInjector
        public void injectAuthenticationActivity(AuthenticationActivity authenticationActivity) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity_GeneratedInjector
        public void injectCornerByCornerActivity(CornerByCornerActivity cornerByCornerActivity) {
        }

        @Override // com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity_GeneratedInjector
        public void injectDealerLocatorActivity(DealerLocatorActivity dealerLocatorActivity) {
        }

        @Override // com.piaggio.bike.ui.navigator.gpx.GpxActivity_GeneratedInjector
        public void injectGpxActivity(GpxActivity gpxActivity) {
        }

        @Override // com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity_GeneratedInjector
        public void injectNavigatorLicenseDetailActivity(NavigatorLicenseDetailActivity navigatorLicenseDetailActivity) {
        }

        @Override // com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloadActivity_GeneratedInjector
        public void injectNavigatorMapDownloadActivity(NavigatorMapDownloadActivity navigatorMapDownloadActivity) {
        }

        @Override // com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseActivity_GeneratedInjector
        public void injectNavigatorPurchaseActivity(NavigatorPurchaseActivity navigatorPurchaseActivity) {
        }

        @Override // com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity_GeneratedInjector
        public void injectNavigatorSettingsActivity(NavigatorSettingsActivity navigatorSettingsActivity) {
        }

        @Override // com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity_GeneratedInjector
        public void injectNavigatorSettingsLanguageActivity(NavigatorSettingsLanguageActivity navigatorSettingsLanguageActivity) {
        }

        @Override // com.piaggio.bike.ui.vehicle.pairing.PairingActivity_GeneratedInjector
        public void injectPairingActivity(PairingActivity pairingActivity) {
        }

        @Override // com.piaggio.bike.ui.community.photo.PhotoActivity_GeneratedInjector
        public void injectPhotoActivity(PhotoActivity photoActivity) {
        }

        @Override // com.piaggio.bike.ui.settings.backup.restore.RestoreDataActivity_GeneratedInjector
        public void injectRestoreDataActivity(RestoreDataActivity restoreDataActivity) {
        }

        @Override // com.piaggio.bike.ui.settings.SettingsActivity_GeneratedInjector
        public void injectSettingsActivity(SettingsActivity settingsActivity) {
        }

        @Override // com.piaggio.bike.ui.sos.SosContactActivity_GeneratedInjector
        public void injectSosContactActivity(SosContactActivity sosContactActivity) {
        }

        @Override // com.piaggio.bike.ui.sos.SosEventActivity_GeneratedInjector
        public void injectSosEventActivity(SosEventActivity sosEventActivity) {
        }

        @Override // com.piaggio.bike.ui.settings.backup.tutorial.TutorialBackupActivity_GeneratedInjector
        public void injectTutorialBackupActivity(TutorialBackupActivity tutorialBackupActivity) {
        }

        @Override // com.piaggio.bike.ui.vehicle.configuration.VehicleDetailActivity_GeneratedInjector
        public void injectVehicleDetailActivity(VehicleDetailActivity vehicleDetailActivity) {
        }

        @Override // com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity_GeneratedInjector
        public void injectVehicleFeaturesActivity(VehicleFeaturesActivity vehicleFeaturesActivity) {
        }

        ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // com.piaggio.bike.ui.home.HomeActivity_GeneratedInjector
        public void injectHomeActivity(HomeActivity homeActivity) {
            injectHomeActivity2(homeActivity);
        }

        @Override // com.piaggio.bike.ui.navigator.main.NavigatorActivity_GeneratedInjector
        public void injectNavigatorActivity(NavigatorActivity navigatorActivity) {
            injectNavigatorActivity2(navigatorActivity);
        }

        @Override // com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity_GeneratedInjector
        public void injectSosTutorialActivity(SosTutorialActivity sosTutorialActivity) {
            injectSosTutorialActivity2(sosTutorialActivity);
        }

        @Override // com.piaggio.bike.ui.splash.SplashActivity_GeneratedInjector
        public void injectSplashActivity(SplashActivity splashActivity) {
            injectSplashActivity2(splashActivity);
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.ActivityEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl));
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public Map<Class<?>, Boolean> getViewModelKeys() {
            return LazyClassKeyMap.of(ImmutableMap.builderWithExpectedSize(32).put(BackupDataViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(BackupDataViewModel_HiltModules.KeyModule.provide())).put(CircuitAllRideDataViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CircuitAllRideDataViewModel_HiltModules.KeyModule.provide())).put(CircuitDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CircuitDetailViewModel_HiltModules.KeyModule.provide())).put(CircuitSectionSettingViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CircuitSectionSettingViewModel_HiltModules.KeyModule.provide())).put(CircuitSettingViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CircuitSettingViewModel_HiltModules.KeyModule.provide())).put(CircuitsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CircuitsViewModel_HiltModules.KeyModule.provide())).put(CornerByCornerViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CornerByCornerViewModel_HiltModules.KeyModule.provide())).put(CornerByCornerWidgetViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(CornerByCornerWidgetViewModel_HiltModules.KeyModule.provide())).put(DealerLocatorViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(DealerLocatorViewModel_HiltModules.KeyModule.provide())).put(EditRouteViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(EditRouteViewModel_HiltModules.KeyModule.provide())).put(FeatureCatalogViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(FeatureCatalogViewModel_HiltModules.KeyModule.provide())).put(FeaturePurchaseDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(FeaturePurchaseDetailViewModel_HiltModules.KeyModule.provide())).put(FeaturePurchaseProcessViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(FeaturePurchaseProcessViewModel_HiltModules.KeyModule.provide())).put(GpxNavigatorViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(GpxNavigatorViewModel_HiltModules.KeyModule.provide())).put(GpxRoutesViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(GpxRoutesViewModel_HiltModules.KeyModule.provide())).put(ImportRouteViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(ImportRouteViewModel_HiltModules.KeyModule.provide())).put(MapDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(MapDetailViewModel_HiltModules.KeyModule.provide())).put(NavigatorLicenseRedirectViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(NavigatorLicenseRedirectViewModel_HiltModules.KeyModule.provide())).put(NavigatorLicenseViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(NavigatorLicenseViewModel_HiltModules.KeyModule.provide())).put(NavigatorPurchaseViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(NavigatorPurchaseViewModel_HiltModules.KeyModule.provide())).put(NavigatorWidgetViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(NavigatorWidgetViewModel_HiltModules.KeyModule.provide())).put(RestoreDataViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(RestoreDataViewModel_HiltModules.KeyModule.provide())).put(SosContactViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosContactViewModel_HiltModules.KeyModule.provide())).put(SosFallEventViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosFallEventViewModel_HiltModules.KeyModule.provide())).put(SosHomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosHomeViewModel_HiltModules.KeyModule.provide())).put(SosReceivedEventViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosReceivedEventViewModel_HiltModules.KeyModule.provide())).put(SosRequestViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosRequestViewModel_HiltModules.KeyModule.provide())).put(SosSentEventViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosSentEventViewModel_HiltModules.KeyModule.provide())).put(SosSetAsPrimaryContactViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosSetAsPrimaryContactViewModel_HiltModules.KeyModule.provide())).put(SosWidgetViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(SosWidgetViewModel_HiltModules.KeyModule.provide())).put(UserViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(UserViewModel_HiltModules.KeyModule.provide())).put(VehicleFeaturesViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, Boolean.valueOf(VehicleFeaturesViewModel_HiltModules.KeyModule.provide())).build());
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public ViewModelComponentBuilder getViewModelComponentBuilder() {
            return new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.FragmentComponentManager.FragmentComponentBuilderEntryPoint
        public FragmentComponentBuilder fragmentComponentBuilder() {
            return new FragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewComponentBuilderEntryPoint
        public ViewComponentBuilder viewComponentBuilder() {
            return new ViewCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl);
        }

        private HomeActivity injectHomeActivity2(HomeActivity instance) {
            HomeActivity_MembersInjector.injectAppPermissionManager(instance, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            HomeActivity_MembersInjector.injectSosManager(instance, this.singletonCImpl.provideSosManagerProvider.get());
            HomeActivity_MembersInjector.injectHdsManager(instance, this.singletonCImpl.provideHdsManagerProvider.get());
            return instance;
        }

        private NavigatorActivity injectNavigatorActivity2(NavigatorActivity instance2) {
            NavigatorActivity_MembersInjector.injectRouteManager(instance2, this.singletonCImpl.bindRouteManagerProvider.get());
            NavigatorActivity_MembersInjector.injectAppPermissionManager(instance2, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance2;
        }

        private SosTutorialActivity injectSosTutorialActivity2(SosTutorialActivity instance3) {
            SosTutorialActivity_MembersInjector.injectAppPermissionManager(instance3, this.singletonCImpl.bindAppPermissionManagerProvider.get());
            return instance3;
        }

        private SplashActivity injectSplashActivity2(SplashActivity instance4) {
            SplashActivity_MembersInjector.injectHdsManager(instance4, this.singletonCImpl.provideHdsManagerProvider.get());
            return instance4;
        }
    }

    private static final class ViewModelCImpl extends PiaggioApplication_HiltComponents.ViewModelC {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        Provider<BackupDataViewModel> backupDataViewModelProvider;
        Provider<CircuitAllRideDataViewModel> circuitAllRideDataViewModelProvider;
        Provider<CircuitDetailViewModel> circuitDetailViewModelProvider;
        Provider<CircuitSectionSettingViewModel> circuitSectionSettingViewModelProvider;
        Provider<CircuitSettingViewModel> circuitSettingViewModelProvider;
        Provider<CircuitsViewModel> circuitsViewModelProvider;
        Provider<CornerByCornerViewModel> cornerByCornerViewModelProvider;
        Provider<CornerByCornerWidgetViewModel> cornerByCornerWidgetViewModelProvider;
        Provider<DealerLocatorViewModel> dealerLocatorViewModelProvider;
        Provider<EditRouteViewModel> editRouteViewModelProvider;
        Provider<FeatureCatalogViewModel> featureCatalogViewModelProvider;
        Provider<FeaturePurchaseDetailViewModel> featurePurchaseDetailViewModelProvider;
        Provider<FeaturePurchaseProcessViewModel> featurePurchaseProcessViewModelProvider;
        Provider<GpxNavigatorViewModel> gpxNavigatorViewModelProvider;
        Provider<GpxRoutesViewModel> gpxRoutesViewModelProvider;
        Provider<ImportRouteViewModel> importRouteViewModelProvider;
        Provider<MapDetailViewModel> mapDetailViewModelProvider;
        Provider<NavigatorLicenseRedirectViewModel> navigatorLicenseRedirectViewModelProvider;
        Provider<NavigatorLicenseViewModel> navigatorLicenseViewModelProvider;
        Provider<NavigatorPurchaseViewModel> navigatorPurchaseViewModelProvider;
        Provider<NavigatorWidgetViewModel> navigatorWidgetViewModelProvider;
        Provider<RestoreDataViewModel> restoreDataViewModelProvider;
        private final SingletonCImpl singletonCImpl;
        Provider<SosContactViewModel> sosContactViewModelProvider;
        Provider<SosFallEventViewModel> sosFallEventViewModelProvider;
        Provider<SosHomeViewModel> sosHomeViewModelProvider;
        Provider<SosReceivedEventViewModel> sosReceivedEventViewModelProvider;
        Provider<SosRequestViewModel> sosRequestViewModelProvider;
        Provider<SosSentEventViewModel> sosSentEventViewModelProvider;
        Provider<SosSetAsPrimaryContactViewModel> sosSetAsPrimaryContactViewModelProvider;
        Provider<SosWidgetViewModel> sosWidgetViewModelProvider;
        Provider<UserViewModel> userViewModelProvider;
        Provider<VehicleFeaturesViewModel> vehicleFeaturesViewModelProvider;
        private final ViewModelCImpl viewModelCImpl = this;

        ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            initialize(savedStateHandleParam, viewModelLifecycleParam);
            initialize2(savedStateHandleParam, viewModelLifecycleParam);
        }

        BluetoothConnectionRestorer bluetoothConnectionRestorer() {
            return new BluetoothConnectionRestorer(this.singletonCImpl.vehicleDao());
        }

        private void initialize(final SavedStateHandle savedStateHandleParam, final ViewModelLifecycle viewModelLifecycleParam) {
            this.backupDataViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 0);
            this.circuitAllRideDataViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 1);
            this.circuitDetailViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 2);
            this.circuitSectionSettingViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 3);
            this.circuitSettingViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 4);
            this.circuitsViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 5);
            this.cornerByCornerViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 6);
            this.cornerByCornerWidgetViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 7);
            this.dealerLocatorViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 8);
            this.editRouteViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 9);
            this.featureCatalogViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 10);
            this.featurePurchaseDetailViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 11);
            this.featurePurchaseProcessViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 12);
            this.gpxNavigatorViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 13);
            this.gpxRoutesViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 14);
            this.importRouteViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 15);
            this.mapDetailViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 16);
            this.navigatorLicenseRedirectViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 17);
            this.navigatorLicenseViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 18);
            this.navigatorPurchaseViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 19);
            this.navigatorWidgetViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 20);
            this.restoreDataViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 21);
            this.sosContactViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 22);
            this.sosFallEventViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 23);
            this.sosHomeViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 24);
        }

        private void initialize2(final SavedStateHandle savedStateHandleParam, final ViewModelLifecycle viewModelLifecycleParam) {
            this.sosReceivedEventViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 25);
            this.sosRequestViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 26);
            this.sosSentEventViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 27);
            this.sosSetAsPrimaryContactViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 28);
            this.sosWidgetViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 29);
            this.userViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 30);
            this.vehicleFeaturesViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 31);
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
            return LazyClassKeyMap.of(ImmutableMap.builderWithExpectedSize(32).put(BackupDataViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.backupDataViewModelProvider).put(CircuitAllRideDataViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.circuitAllRideDataViewModelProvider).put(CircuitDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.circuitDetailViewModelProvider).put(CircuitSectionSettingViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.circuitSectionSettingViewModelProvider).put(CircuitSettingViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.circuitSettingViewModelProvider).put(CircuitsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.circuitsViewModelProvider).put(CornerByCornerViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.cornerByCornerViewModelProvider).put(CornerByCornerWidgetViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.cornerByCornerWidgetViewModelProvider).put(DealerLocatorViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.dealerLocatorViewModelProvider).put(EditRouteViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.editRouteViewModelProvider).put(FeatureCatalogViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.featureCatalogViewModelProvider).put(FeaturePurchaseDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.featurePurchaseDetailViewModelProvider).put(FeaturePurchaseProcessViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.featurePurchaseProcessViewModelProvider).put(GpxNavigatorViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.gpxNavigatorViewModelProvider).put(GpxRoutesViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.gpxRoutesViewModelProvider).put(ImportRouteViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.importRouteViewModelProvider).put(MapDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.mapDetailViewModelProvider).put(NavigatorLicenseRedirectViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.navigatorLicenseRedirectViewModelProvider).put(NavigatorLicenseViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.navigatorLicenseViewModelProvider).put(NavigatorPurchaseViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.navigatorPurchaseViewModelProvider).put(NavigatorWidgetViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.navigatorWidgetViewModelProvider).put(RestoreDataViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.restoreDataViewModelProvider).put(SosContactViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosContactViewModelProvider).put(SosFallEventViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosFallEventViewModelProvider).put(SosHomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosHomeViewModelProvider).put(SosReceivedEventViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosReceivedEventViewModelProvider).put(SosRequestViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosRequestViewModelProvider).put(SosSentEventViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosSentEventViewModelProvider).put(SosSetAsPrimaryContactViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosSetAsPrimaryContactViewModelProvider).put(SosWidgetViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.sosWidgetViewModelProvider).put(UserViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.userViewModelProvider).put(VehicleFeaturesViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, this.vehicleFeaturesViewModelProvider).build());
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
            return ImmutableMap.of();
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final ActivityRetainedCImpl activityRetainedCImpl;
            private final int id;
            private final SingletonCImpl singletonCImpl;
            private final ViewModelCImpl viewModelCImpl;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ViewModelCImpl viewModelCImpl, int id) {
                this.singletonCImpl = singletonCImpl;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.viewModelCImpl = viewModelCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider, jakarta.inject.Provider
            public T get() {
                switch (this.id) {
                    case 0:
                        return (T) new BackupDataViewModel(this.singletonCImpl.bindBackupDataManagerProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
                    case 1:
                        return (T) new CircuitAllRideDataViewModel(this.singletonCImpl.bindCornerByCornerManagerProvider.get());
                    case 2:
                        return (T) new CircuitDetailViewModel(this.singletonCImpl.bindCornerByCornerManagerProvider.get());
                    case 3:
                        return (T) new CircuitSectionSettingViewModel(this.singletonCImpl.bindCornerByCornerManagerProvider.get());
                    case 4:
                        return (T) new CircuitSettingViewModel(this.singletonCImpl.bindCornerByCornerManagerProvider.get());
                    case 5:
                        return (T) new CircuitsViewModel(this.singletonCImpl.bindCornerByCornerManagerProvider.get());
                    case 6:
                        return (T) new CornerByCornerViewModel();
                    case 7:
                        return (T) new CornerByCornerWidgetViewModel();
                    case 8:
                        return (T) new DealerLocatorViewModel(this.singletonCImpl.bindDealerManagerProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher(), this.singletonCImpl.locationHelper());
                    case 9:
                        return (T) new EditRouteViewModel(this.singletonCImpl.bindRouteManagerProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
                    case 10:
                        return (T) new FeatureCatalogViewModel(this.singletonCImpl.bindUnlockFeatureManagerProvider.get());
                    case 11:
                        return (T) new FeaturePurchaseDetailViewModel();
                    case 12:
                        return (T) new FeaturePurchaseProcessViewModel(this.singletonCImpl.bindUnlockFeatureManagerProvider.get(), this.singletonCImpl.provideBrandProvider.get());
                    case 13:
                        return (T) new GpxNavigatorViewModel(this.singletonCImpl.bindRouteManagerProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
                    case 14:
                        return (T) new GpxRoutesViewModel(this.singletonCImpl.bindRouteManagerProvider.get());
                    case 15:
                        return (T) new ImportRouteViewModel(this.singletonCImpl.bindRouteManagerProvider.get());
                    case 16:
                        return (T) new MapDetailViewModel();
                    case 17:
                        return (T) new NavigatorLicenseRedirectViewModel(this.singletonCImpl.bindNavigatorLicenseManagerProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
                    case 18:
                        return (T) new NavigatorLicenseViewModel(this.singletonCImpl.bindNavigatorLicenseManagerProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
                    case 19:
                        return (T) new NavigatorPurchaseViewModel(this.singletonCImpl.bindNavigatorLicenseManagerProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
                    case 20:
                        return (T) new NavigatorWidgetViewModel(this.singletonCImpl.bindNavigatorLicenseManagerProvider.get());
                    case 21:
                        return (T) new RestoreDataViewModel(this.singletonCImpl.bindBackupDataManagerProvider.get(), this.viewModelCImpl.bluetoothConnectionRestorer(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
                    case 22:
                        return (T) new SosContactViewModel(this.singletonCImpl.provideSosManagerProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 23:
                        return (T) new SosFallEventViewModel(this.singletonCImpl.provideSosManagerProvider.get(), this.singletonCImpl.provideSosNotificationManagerProvider.get());
                    case 24:
                        return (T) new SosHomeViewModel(this.singletonCImpl.provideSosManagerProvider.get());
                    case 25:
                        return (T) new SosReceivedEventViewModel(this.singletonCImpl.provideSosManagerProvider.get(), this.singletonCImpl.bindNavigatorLicenseManagerProvider.get());
                    case 26:
                        return (T) new SosRequestViewModel(this.singletonCImpl.provideSosManagerProvider.get());
                    case 27:
                        return (T) new SosSentEventViewModel(this.singletonCImpl.provideSosManagerProvider.get(), this.singletonCImpl.bindNavigatorLicenseManagerProvider.get());
                    case 28:
                        return (T) new SosSetAsPrimaryContactViewModel(this.singletonCImpl.provideSosManagerProvider.get());
                    case 29:
                        return (T) new SosWidgetViewModel(this.singletonCImpl.provideSosManagerProvider.get());
                    case 30:
                        return (T) new UserViewModel(this.singletonCImpl.provideUserRepositoryProvider.get());
                    case 31:
                        return (T) new VehicleFeaturesViewModel();
                    default:
                        throw new AssertionError(this.id);
                }
            }
        }
    }

    private static final class ActivityRetainedCImpl extends PiaggioApplication_HiltComponents.ActivityRetainedC {
        private final ActivityRetainedCImpl activityRetainedCImpl = this;
        Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;
        private final SingletonCImpl singletonCImpl;

        ActivityRetainedCImpl(SingletonCImpl singletonCImpl, SavedStateHandleHolder savedStateHandleHolderParam) {
            this.singletonCImpl = singletonCImpl;
            initialize(savedStateHandleHolderParam);
        }

        private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
            this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, 0));
        }

        @Override // dagger.hilt.android.internal.managers.ActivityComponentManager.ActivityComponentBuilderEntryPoint
        public ActivityComponentBuilder activityComponentBuilder() {
            return new ActivityCBuilder(this.singletonCImpl, this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedLifecycleEntryPoint
        public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
            return this.provideActivityRetainedLifecycleProvider.get();
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final ActivityRetainedCImpl activityRetainedCImpl;
            private final int id;
            private final SingletonCImpl singletonCImpl;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, int id) {
                this.singletonCImpl = singletonCImpl;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider, jakarta.inject.Provider
            public T get() {
                if (this.id == 0) {
                    return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();
                }
                throw new AssertionError(this.id);
            }
        }
    }

    private static final class ServiceCImpl extends PiaggioApplication_HiltComponents.ServiceC {
        private final ServiceCImpl serviceCImpl = this;
        private final SingletonCImpl singletonCImpl;

        ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // com.piaggio.bike.data.service.VehicleService_GeneratedInjector
        public void injectVehicleService(VehicleService vehicleService) {
            injectVehicleService2(vehicleService);
        }

        private VehicleService injectVehicleService2(VehicleService instance) {
            VehicleService_MembersInjector.injectSosObserverManager(instance, this.singletonCImpl.sosObserverManagerProvider.get());
            return instance;
        }
    }

    private static final class SingletonCImpl extends PiaggioApplication_HiltComponents.SingletonC {
        Provider<AppPermissionManagerImpl> appPermissionManagerImplProvider;
        private final ApplicationContextModule applicationContextModule;
        Provider<BackupDataManagerImpl> backupDataManagerImplProvider;
        Provider<AppPermissionManager> bindAppPermissionManagerProvider;
        Provider<BackupDataManager> bindBackupDataManagerProvider;
        Provider<CornerByCornerManager> bindCornerByCornerManagerProvider;
        Provider<DealerManager> bindDealerManagerProvider;
        Provider<GpxRouteParser> bindGPXRouteParserProvider;
        Provider<NavigatorLicenseManager> bindNavigatorLicenseManagerProvider;
        Provider<RouteManager> bindRouteManagerProvider;
        Provider<UnlockFeatureManager> bindUnlockFeatureManagerProvider;
        Provider<CornerByCornerManagerImpl> cornerByCornerManagerImplProvider;
        Provider<DealerManagerImpl> dealerManagerImplProvider;
        Provider<GpxRouteParserImpl> gpxRouteParserImplProvider;
        Provider<HDSManagerImpl> hDSManagerImplProvider;
        Provider<HDSTokenProvider> hDSTokenProvider;
        Provider<NavigatorLicenseManagerImpl> navigatorLicenseManagerImplProvider;
        Provider<OfflineMapManager> offlineMapManagerProvider;
        Provider<String> provideBrandProvider;
        Provider<CircuitLapTimesRepository> provideCircuitLapTimesRepositoryProvider;
        Provider<CircuitSettingsRepository> provideCircuitSettingsRepositoryProvider;
        Provider<CircuitsRepository> provideCircuitsRepositoryProvider;
        Provider<AppDatabase> provideDatabaseProvider;
        Provider<DealerApi> provideDealerApiProvider;
        Provider<Retrofit> provideDealerRetrofitProvider;
        Provider<Gson> provideGsonProvider;
        Provider<HDSApi> provideHDSApiProvider;
        Provider<HDSRepository> provideHDSRepositoryProvider;
        Provider<Retrofit> provideHDSRetrofitProvider;
        Provider<HDSManager> provideHdsManagerProvider;
        Provider<InAppConsumer> provideInAppConsumerProvider;
        Provider<NavigatorApi> provideNavigatorApiProvider;
        Provider<Retrofit> provideNavigatorRetrofitProvider;
        Provider<Retrofit> provideRetrofitProvider;
        Provider<SosApi> provideSosApiProvider;
        Provider<OkHttpClient> provideSosHttpClientProvider;
        Provider<SosManager> provideSosManagerProvider;
        Provider<SosNotificationManager> provideSosNotificationManagerProvider;
        Provider<SosRepository> provideSosRepositoryProvider;
        Provider<Retrofit> provideSosRetrofitProvider;
        Provider<SosSoundAlertManager> provideSosSoundAlertManagerProvider;
        Provider<UnlockApi> provideUnlockAdvancedFeatureApiProvider;
        Provider<Retrofit> provideUnlockAdvancedFeatureRetrofitProvider;
        Provider<UnlockFeatureRepository> provideUnlockFeatureRepositoryProvider;
        Provider<UserApi> provideUserApiProvider;
        Provider<UserRepository> provideUserRepositoryProvider;
        Provider<RouteManagerImpl> routeManagerImplProvider;
        Provider<SOSFallReportWorker_AssistedFactory> sOSFallReportWorker_AssistedFactoryProvider;
        private final SingletonCImpl singletonCImpl = this;
        Provider<SosAuthenticator> sosAuthenticatorProvider;
        Provider<SosInterceptor> sosInterceptorProvider;
        Provider<SosManagerImpl> sosManagerImplProvider;
        Provider<SosNotificationManagerImpl> sosNotificationManagerImplProvider;
        Provider<SosObserverManager> sosObserverManagerProvider;
        Provider<SosSoundAlertManagerImpl> sosSoundAlertManagerImplProvider;
        Provider<UnlockFeatureAuthenticator> unlockFeatureAuthenticatorProvider;
        Provider<UnlockFeatureManagerImpl> unlockFeatureManagerImplProvider;

        SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
            this.applicationContextModule = applicationContextModuleParam;
            initialize(applicationContextModuleParam);
            initialize2(applicationContextModuleParam);
            initialize3(applicationContextModuleParam);
        }

        SosConnectionDao sosConnectionDao() {
            return LocalDataModule_ProvideSosConnectionDaoFactory.provideSosConnectionDao(this.provideDatabaseProvider.get());
        }

        SosRepositoryImpl sosRepositoryImpl() {
            return new SosRepositoryImpl(this.provideSosApiProvider.get(), sosConnectionDao(), this.provideGsonProvider.get());
        }

        LocationHelper locationHelper() {
            return new LocationHelper(ApplicationContextModule_ProvideContextFactory.provideContext(this.applicationContextModule), this.sosObserverManagerProvider.get());
        }

        Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf() {
            return ImmutableMap.of("com.piaggio.bike.data.worker.SOSFallReportWorker", this.sOSFallReportWorker_AssistedFactoryProvider);
        }

        HiltWorkerFactory hiltWorkerFactory() {
            return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
        }

        UnlockFeatureInterceptor unlockFeatureInterceptor() {
            return new UnlockFeatureInterceptor(this.provideBrandProvider.get());
        }

        OkHttpClient unlockAdvancedFeatureOkHttpClient() {
            return NetworkModule_ProvideUnlockAdvancedFeatureOkHttpClientFactory.provideUnlockAdvancedFeatureOkHttpClient(unlockFeatureInterceptor(), this.unlockFeatureAuthenticatorProvider.get());
        }

        UnlockFeatureRepositoryImpl unlockFeatureRepositoryImpl() {
            return new UnlockFeatureRepositoryImpl(this.provideBrandProvider.get(), this.provideUnlockAdvancedFeatureApiProvider.get());
        }

        OkHttpClient navigatorLicenseOkHttpClient() {
            return NetworkModule_ProvideNavigatorLicenseOkHttpClientFactory.provideNavigatorLicenseOkHttpClient(new NavigatorLicenseInterceptor());
        }

        NavigatorLicenseRemoteDataSource navigatorLicenseRemoteDataSource() {
            return new NavigatorLicenseRemoteDataSource(this.provideNavigatorApiProvider.get());
        }

        NavigatorLicenseDao navigatorLicenseDao() {
            return LocalDataModule_ProvideNavigatorLicenseDaoFactory.provideNavigatorLicenseDao(this.provideDatabaseProvider.get());
        }

        ReminderDao reminderDao() {
            return LocalDataModule_ProvideReminderDaoFactory.provideReminderDao(this.provideDatabaseProvider.get());
        }

        NavigatorLicenseLocalDataSource navigatorLicenseLocalDataSource() {
            return new NavigatorLicenseLocalDataSource(navigatorLicenseDao(), reminderDao());
        }

        HDSInterceptor hDSInterceptor() {
            return new HDSInterceptor(this.hDSTokenProvider.get());
        }

        OkHttpClient hDSOkHttpClient() {
            return NetworkModule_ProvideHDSOkHttpClientFactory.provideHDSOkHttpClient(hDSInterceptor());
        }

        HDSRepositoryImpl hDSRepositoryImpl() {
            return new HDSRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(this.applicationContextModule), this.provideHDSApiProvider.get());
        }

        RouteDao routeDao() {
            return LocalDataModule_ProvideRouteDaoFactory.provideRouteDao(this.provideDatabaseProvider.get());
        }

        RouteLocalDataSource routeLocalDataSource() {
            return new RouteLocalDataSource(routeDao());
        }

        VehicleDao vehicleDao() {
            return LocalDataModule_ProvideVehicleDaoFactory.provideVehicleDao(this.provideDatabaseProvider.get());
        }

        ActivityDao activityDao() {
            return LocalDataModule_ProvideActivityDaoFactory.provideActivityDao(this.provideDatabaseProvider.get());
        }

        CornerByCornerInterceptor cornerByCornerInterceptor() {
            return new CornerByCornerInterceptor(this.provideBrandProvider.get());
        }

        CornerByCornerAuthenticator cornerByCornerAuthenticator() {
            return new CornerByCornerAuthenticator(this.provideBrandProvider.get());
        }

        OkHttpClient cornerByCornerOkHttpClient() {
            return NetworkModule_ProvideCornerByCornerOkHttpClientFactory.provideCornerByCornerOkHttpClient(cornerByCornerInterceptor(), cornerByCornerAuthenticator());
        }

        Retrofit cornerByCornerRetrofit() {
            return NetworkModule_ProvideCornerByCornerRetrofitFactory.provideCornerByCornerRetrofit(cornerByCornerOkHttpClient());
        }

        CornerByCornerApi cornerByCornerApi() {
            return NetworkModule_ProvideCornerByCornerApiFactory.provideCornerByCornerApi(cornerByCornerRetrofit());
        }

        CircuitDao circuitDao() {
            return LocalDataModule_ProvideCircuitDaoFactory.provideCircuitDao(this.provideDatabaseProvider.get());
        }

        CircuitsRepositoryImpl circuitsRepositoryImpl() {
            return new CircuitsRepositoryImpl(cornerByCornerApi(), circuitDao(), ApplicationContextModule_ProvideContextFactory.provideContext(this.applicationContextModule));
        }

        CornerByCornerSettingDao cornerByCornerSettingDao() {
            return LocalDataModule_ProvideCornerByCornerSettingDaoFactory.provideCornerByCornerSettingDao(this.provideDatabaseProvider.get());
        }

        CircuitSettingsRepositoryImpl circuitSettingsRepositoryImpl() {
            return new CircuitSettingsRepositoryImpl(cornerByCornerSettingDao());
        }

        VehicleLapTimesDao vehicleLapTimesDao() {
            return LocalDataModule_ProvideVehicleLapTimesDaoFactory.provideVehicleLapTimesDao(this.provideDatabaseProvider.get());
        }

        CircuitLapTimesRepositoryImpl circuitLapTimesRepositoryImpl() {
            return new CircuitLapTimesRepositoryImpl(vehicleLapTimesDao());
        }

        OkHttpClient dealerOkHttpClient() {
            return NetworkModule_ProvideDealerOkHttpClientFactory.provideDealerOkHttpClient(new AppDefaultInterceptor());
        }

        DealerRemoteDataSource dealerRemoteDataSource() {
            return new DealerRemoteDataSource(this.provideDealerApiProvider.get());
        }

        OkHttpClient authInterceptorOkHttpClientOkHttpClient() {
            return NetworkModule_ProvideAuthInterceptorOkHttpClientFactory.provideAuthInterceptorOkHttpClient(new AppDefaultInterceptor());
        }

        DeleteAccountRemoteDataSource deleteAccountRemoteDataSource() {
            return new DeleteAccountRemoteDataSource(this.provideUserApiProvider.get(), DispatcherModule_ProvidesIODispatcherFactory.providesIODispatcher());
        }

        private void initialize(final ApplicationContextModule applicationContextModuleParam) {
            this.provideBrandProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 7));
            this.sosInterceptorProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 6));
            this.sosAuthenticatorProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 8));
            this.provideSosHttpClientProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 5));
            this.provideSosRetrofitProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 4));
            this.provideSosApiProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 3));
            this.provideDatabaseProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 9));
            this.provideGsonProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 10));
            this.provideSosRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 2));
            this.sosObserverManagerProvider = new DelegateFactory();
            SwitchingProvider switchingProvider = new SwitchingProvider(this.singletonCImpl, 1);
            this.sosManagerImplProvider = switchingProvider;
            this.provideSosManagerProvider = DoubleCheck.provider((Provider) switchingProvider);
            SwitchingProvider switchingProvider2 = new SwitchingProvider(this.singletonCImpl, 11);
            this.sosSoundAlertManagerImplProvider = switchingProvider2;
            this.provideSosSoundAlertManagerProvider = DoubleCheck.provider((Provider) switchingProvider2);
            SwitchingProvider switchingProvider3 = new SwitchingProvider(this.singletonCImpl, 12);
            this.sosNotificationManagerImplProvider = switchingProvider3;
            this.provideSosNotificationManagerProvider = DoubleCheck.provider((Provider) switchingProvider3);
            DelegateFactory.setDelegate((Provider) this.sosObserverManagerProvider, DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 0)));
            this.sOSFallReportWorker_AssistedFactoryProvider = SingleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 13));
            this.unlockFeatureAuthenticatorProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 18));
            this.provideUnlockAdvancedFeatureRetrofitProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 17));
            this.provideUnlockAdvancedFeatureApiProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 16));
            this.provideUnlockFeatureRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 15));
            SwitchingProvider switchingProvider4 = new SwitchingProvider(this.singletonCImpl, 14);
            this.unlockFeatureManagerImplProvider = switchingProvider4;
            this.bindUnlockFeatureManagerProvider = DoubleCheck.provider((Provider) switchingProvider4);
            this.provideNavigatorRetrofitProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 21));
        }

        private void initialize2(final ApplicationContextModule applicationContextModuleParam) {
            this.provideNavigatorApiProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 20));
            this.provideInAppConsumerProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 22));
            SwitchingProvider switchingProvider = new SwitchingProvider(this.singletonCImpl, 19);
            this.navigatorLicenseManagerImplProvider = switchingProvider;
            this.bindNavigatorLicenseManagerProvider = DoubleCheck.provider((Provider) switchingProvider);
            SwitchingProvider switchingProvider2 = new SwitchingProvider(this.singletonCImpl, 23);
            this.appPermissionManagerImplProvider = switchingProvider2;
            this.bindAppPermissionManagerProvider = DoubleCheck.provider((Provider) switchingProvider2);
            this.hDSTokenProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 28));
            this.provideHDSRetrofitProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 27));
            this.provideHDSApiProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 26));
            this.provideHDSRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 25));
            SwitchingProvider switchingProvider3 = new SwitchingProvider(this.singletonCImpl, 24);
            this.hDSManagerImplProvider = switchingProvider3;
            this.provideHdsManagerProvider = DoubleCheck.provider((Provider) switchingProvider3);
            SwitchingProvider switchingProvider4 = new SwitchingProvider(this.singletonCImpl, 30);
            this.gpxRouteParserImplProvider = switchingProvider4;
            this.bindGPXRouteParserProvider = DoubleCheck.provider((Provider) switchingProvider4);
            SwitchingProvider switchingProvider5 = new SwitchingProvider(this.singletonCImpl, 29);
            this.routeManagerImplProvider = switchingProvider5;
            this.bindRouteManagerProvider = DoubleCheck.provider((Provider) switchingProvider5);
            this.offlineMapManagerProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 31));
            this.provideCircuitsRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 34));
            this.provideCircuitSettingsRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 35));
            this.provideCircuitLapTimesRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 36));
            SwitchingProvider switchingProvider6 = new SwitchingProvider(this.singletonCImpl, 33);
            this.cornerByCornerManagerImplProvider = switchingProvider6;
            this.bindCornerByCornerManagerProvider = DoubleCheck.provider((Provider) switchingProvider6);
            SwitchingProvider switchingProvider7 = new SwitchingProvider(this.singletonCImpl, 32);
            this.backupDataManagerImplProvider = switchingProvider7;
            this.bindBackupDataManagerProvider = DoubleCheck.provider((Provider) switchingProvider7);
            this.provideDealerRetrofitProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 39));
        }

        private void initialize3(final ApplicationContextModule applicationContextModuleParam) {
            this.provideDealerApiProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 38));
            SwitchingProvider switchingProvider = new SwitchingProvider(this.singletonCImpl, 37);
            this.dealerManagerImplProvider = switchingProvider;
            this.bindDealerManagerProvider = DoubleCheck.provider((Provider) switchingProvider);
            this.provideRetrofitProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 42));
            this.provideUserApiProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 41));
            this.provideUserRepositoryProvider = DoubleCheck.provider((Provider) new SwitchingProvider(this.singletonCImpl, 40));
        }

        @Override // com.piaggio.bike.PiaggioApplication_GeneratedInjector
        public void injectPiaggioApplication(PiaggioApplication piaggioApplication) {
            injectPiaggioApplication2(piaggioApplication);
        }

        @Override // com.piaggio.bike.core.di.module.ManagerModule.UnlockFeatureManagerEntryPoint
        public UnlockFeatureManager unlockFeatureManager() {
            return this.bindUnlockFeatureManagerProvider.get();
        }

        @Override // com.piaggio.bike.data.DataManager.DataManagerDependencyInterface
        public NavigatorLicenseManager getNavigatorLicenseManager() {
            return this.bindNavigatorLicenseManagerProvider.get();
        }

        @Override // com.piaggio.bike.data.DataManager.DataManagerDependencyInterface
        public UnlockFeatureManager getUnlockFeatureManager() {
            return this.bindUnlockFeatureManagerProvider.get();
        }

        @Override // dagger.hilt.android.flags.FragmentGetContextFix.FragmentGetContextFixEntryPoint
        public Set<Boolean> getDisableFragmentGetContextFix() {
            return ImmutableSet.of();
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedComponentBuilderEntryPoint
        public ActivityRetainedComponentBuilder retainedComponentBuilder() {
            return new ActivityRetainedCBuilder(this.singletonCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ServiceComponentManager.ServiceComponentBuilderEntryPoint
        public ServiceComponentBuilder serviceComponentBuilder() {
            return new ServiceCBuilder(this.singletonCImpl);
        }

        private PiaggioApplication injectPiaggioApplication2(PiaggioApplication instance) {
            PiaggioApplication_MembersInjector.injectSosObserverManager(instance, this.sosObserverManagerProvider.get());
            PiaggioApplication_MembersInjector.injectHiltWorkerFactory(instance, hiltWorkerFactory());
            return instance;
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final int id;
            private final SingletonCImpl singletonCImpl;

            SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
                this.singletonCImpl = singletonCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider, jakarta.inject.Provider
            public T get() {
                switch (this.id) {
                    case 0:
                        return (T) new SosObserverManager(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), DoubleCheck.lazy((Provider) this.singletonCImpl.provideSosManagerProvider), DoubleCheck.lazy((Provider) this.singletonCImpl.provideSosSoundAlertManagerProvider), DoubleCheck.lazy((Provider) this.singletonCImpl.provideSosNotificationManagerProvider));
                    case 1:
                        return (T) new SosManagerImpl(this.singletonCImpl.provideSosRepositoryProvider.get(), this.singletonCImpl.locationHelper(), this.singletonCImpl.provideBrandProvider.get());
                    case 2:
                        return (T) RepositoryModule_ProvideSosRepositoryFactory.provideSosRepository(this.singletonCImpl.sosRepositoryImpl());
                    case 3:
                        return (T) NetworkModule_ProvideSosApiFactory.provideSosApi(this.singletonCImpl.provideSosRetrofitProvider.get());
                    case 4:
                        return (T) NetworkModule_ProvideSosRetrofitFactory.provideSosRetrofit(this.singletonCImpl.provideSosHttpClientProvider.get(), NetworkModule_ProvideGsonFactoryFactory.provideGsonFactory());
                    case 5:
                        return (T) NetworkModule_ProvideSosHttpClientFactory.provideSosHttpClient(this.singletonCImpl.sosInterceptorProvider.get(), this.singletonCImpl.sosAuthenticatorProvider.get());
                    case 6:
                        return (T) new SosInterceptor(this.singletonCImpl.provideBrandProvider.get());
                    case 7:
                        return (T) ConstantModule_ProvideBrandFactory.provideBrand(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 8:
                        return (T) new SosAuthenticator(this.singletonCImpl.provideBrandProvider.get());
                    case 9:
                        return (T) LocalDataModule_ProvideDatabaseFactory.provideDatabase();
                    case 10:
                        return (T) AppModule_ProvideGsonFactory.provideGson();
                    case 11:
                        return (T) new SosSoundAlertManagerImpl(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), this.singletonCImpl.provideSosManagerProvider.get());
                    case 12:
                        return (T) new SosNotificationManagerImpl(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), this.singletonCImpl.provideSosManagerProvider.get());
                    case 13:
                        return (T) new SOSFallReportWorker_AssistedFactory() { // from class: com.piaggio.bike.DaggerPiaggioApplication_HiltComponents_SingletonC.SingletonCImpl.SwitchingProvider.1
                            @Override // androidx.hilt.work.WorkerAssistedFactory
                            public SOSFallReportWorker create(Context appContext, WorkerParameters workerParams) {
                                return new SOSFallReportWorker(appContext, workerParams, SwitchingProvider.this.singletonCImpl.provideSosRepositoryProvider.get(), SwitchingProvider.this.singletonCImpl.locationHelper(), SwitchingProvider.this.singletonCImpl.provideBrandProvider.get(), SwitchingProvider.this.singletonCImpl.provideSosManagerProvider.get(), SwitchingProvider.this.singletonCImpl.provideSosNotificationManagerProvider.get());
                            }
                        };
                    case 14:
                        return (T) new UnlockFeatureManagerImpl(this.singletonCImpl.provideUnlockFeatureRepositoryProvider.get());
                    case 15:
                        return (T) RepositoryModule_ProvideUnlockFeatureRepositoryFactory.provideUnlockFeatureRepository(this.singletonCImpl.unlockFeatureRepositoryImpl());
                    case 16:
                        return (T) NetworkModule_ProvideUnlockAdvancedFeatureApiFactory.provideUnlockAdvancedFeatureApi(this.singletonCImpl.provideUnlockAdvancedFeatureRetrofitProvider.get());
                    case 17:
                        return (T) NetworkModule_ProvideUnlockAdvancedFeatureRetrofitFactory.provideUnlockAdvancedFeatureRetrofit(this.singletonCImpl.unlockAdvancedFeatureOkHttpClient(), NetworkModule_ProvideGsonFactoryFactory.provideGsonFactory());
                    case 18:
                        return (T) new UnlockFeatureAuthenticator(this.singletonCImpl.provideBrandProvider.get());
                    case 19:
                        return (T) new NavigatorLicenseManagerImpl(this.singletonCImpl.navigatorLicenseRemoteDataSource(), this.singletonCImpl.navigatorLicenseLocalDataSource(), this.singletonCImpl.provideInAppConsumerProvider.get());
                    case 20:
                        return (T) NetworkModule_ProvideNavigatorApiFactory.provideNavigatorApi(this.singletonCImpl.provideNavigatorRetrofitProvider.get());
                    case 21:
                        return (T) NetworkModule_ProvideNavigatorRetrofitFactory.provideNavigatorRetrofit(this.singletonCImpl.navigatorLicenseOkHttpClient(), NetworkModule_ProvideGsonFactoryFactory.provideGsonFactory());
                    case 22:
                        return (T) AppModule_ProvideInAppConsumerFactory.provideInAppConsumer(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 23:
                        return (T) new AppPermissionManagerImpl(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 24:
                        return (T) new HDSManagerImpl(this.singletonCImpl.provideHDSRepositoryProvider.get(), this.singletonCImpl.provideBrandProvider.get());
                    case 25:
                        return (T) RepositoryModule_ProvideHDSRepositoryFactory.provideHDSRepository(this.singletonCImpl.hDSRepositoryImpl());
                    case 26:
                        return (T) NetworkModule_ProvideHDSApiFactory.provideHDSApi(this.singletonCImpl.provideHDSRetrofitProvider.get());
                    case 27:
                        return (T) NetworkModule_ProvideHDSRetrofitFactory.provideHDSRetrofit(this.singletonCImpl.hDSOkHttpClient(), NetworkModule_ProvideHDSGsonFactoryFactory.provideHDSGsonFactory());
                    case 28:
                        return (T) new HDSTokenProvider();
                    case 29:
                        return (T) new RouteManagerImpl(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), this.singletonCImpl.bindGPXRouteParserProvider.get(), this.singletonCImpl.routeLocalDataSource());
                    case 30:
                        return (T) new GpxRouteParserImpl(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule));
                    case 31:
                        return (T) new OfflineMapManager();
                    case 32:
                        return (T) new BackupDataManagerImpl(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonCImpl.applicationContextModule), this.singletonCImpl.vehicleDao(), this.singletonCImpl.reminderDao(), this.singletonCImpl.activityDao(), this.singletonCImpl.sosConnectionDao(), this.singletonCImpl.bindCornerByCornerManagerProvider.get());
                    case 33:
                        return (T) new CornerByCornerManagerImpl(this.singletonCImpl.provideCircuitsRepositoryProvider.get(), this.singletonCImpl.provideCircuitSettingsRepositoryProvider.get(), this.singletonCImpl.provideCircuitLapTimesRepositoryProvider.get());
                    case 34:
                        return (T) RepositoryModule_ProvideCircuitsRepositoryFactory.provideCircuitsRepository(this.singletonCImpl.circuitsRepositoryImpl());
                    case 35:
                        return (T) RepositoryModule_ProvideCircuitSettingsRepositoryFactory.provideCircuitSettingsRepository(this.singletonCImpl.circuitSettingsRepositoryImpl());
                    case 36:
                        return (T) RepositoryModule_ProvideCircuitLapTimesRepositoryFactory.provideCircuitLapTimesRepository(this.singletonCImpl.circuitLapTimesRepositoryImpl());
                    case 37:
                        return (T) new DealerManagerImpl(this.singletonCImpl.dealerRemoteDataSource());
                    case 38:
                        return (T) NetworkModule_ProvideDealerApiFactory.provideDealerApi(this.singletonCImpl.provideDealerRetrofitProvider.get());
                    case 39:
                        return (T) NetworkModule_ProvideDealerRetrofitFactory.provideDealerRetrofit(this.singletonCImpl.dealerOkHttpClient(), NetworkModule_ProvideGsonFactoryFactory.provideGsonFactory());
                    case 40:
                        return (T) RepositoryModule_ProvideUserRepositoryFactory.provideUserRepository(this.singletonCImpl.deleteAccountRemoteDataSource());
                    case 41:
                        return (T) NetworkModule_ProvideUserApiFactory.provideUserApi(this.singletonCImpl.provideRetrofitProvider.get());
                    case 42:
                        return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(this.singletonCImpl.authInterceptorOkHttpClientOkHttpClient(), NetworkModule_ProvideGsonFactoryFactory.provideGsonFactory());
                    default:
                        throw new AssertionError(this.id);
                }
            }
        }
    }
}
