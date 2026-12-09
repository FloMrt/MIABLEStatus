package com.piaggio.bike;

import androidx.hilt.work.HiltWrapper_WorkerFactoryModule;
import com.piaggio.bike.core.di.module.AppModule;
import com.piaggio.bike.core.di.module.ConstantModule;
import com.piaggio.bike.core.di.module.DispatcherModule;
import com.piaggio.bike.core.di.module.LocalDataModule;
import com.piaggio.bike.core.di.module.ManagerModule;
import com.piaggio.bike.core.di.module.NetworkModule;
import com.piaggio.bike.core.di.module.RepositoryModule;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.service.VehicleService_GeneratedInjector;
import com.piaggio.bike.data.worker.SOSFallReportWorker_HiltModule;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity_GeneratedInjector;
import com.piaggio.bike.ui.authentication.fragment.AuthenticationFragment_GeneratedInjector;
import com.piaggio.bike.ui.authentication.fragment.SignInFragment_GeneratedInjector;
import com.piaggio.bike.ui.community.CommunityFragment_GeneratedInjector;
import com.piaggio.bike.ui.community.photo.PhotoActivity_GeneratedInjector;
import com.piaggio.bike.ui.community.photo.camera.CameraFragment_GeneratedInjector;
import com.piaggio.bike.ui.community.photo.viewer.PhotoViewerFragment_GeneratedInjector;
import com.piaggio.bike.ui.home.HomeActivity_GeneratedInjector;
import com.piaggio.bike.ui.home.HomeFragment_GeneratedInjector;
import com.piaggio.bike.ui.home.HomeMenuFragment_GeneratedInjector;
import com.piaggio.bike.ui.home.HomeReminderFragment_GeneratedInjector;
import com.piaggio.bike.ui.home.viewmodel.SosHomeViewModel_HiltModules;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity_GeneratedInjector;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment_GeneratedInjector;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel_HiltModules;
import com.piaggio.bike.ui.maps.detail.MapDetailFragment_GeneratedInjector;
import com.piaggio.bike.ui.maps.detail.MapDetailViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity_GeneratedInjector;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.gpx.GpxActivity_GeneratedInjector;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity_GeneratedInjector;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseActivity_GeneratedInjector;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel_HiltModules;
import com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity_GeneratedInjector;
import com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity_NavigatorSettingFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity_GeneratedInjector;
import com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity_LanguagesFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloadActivity_GeneratedInjector;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment_GeneratedInjector;
import com.piaggio.bike.ui.navigator.widget.NavigatorWidgetViewModel_HiltModules;
import com.piaggio.bike.ui.settings.SettingsActivity_GeneratedInjector;
import com.piaggio.bike.ui.settings.SettingsFragment_GeneratedInjector;
import com.piaggio.bike.ui.settings.VehicleInfoFragment_GeneratedInjector;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment_GeneratedInjector;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataViewModel_HiltModules;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataActivity_GeneratedInjector;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataFragment_GeneratedInjector;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataViewModel_HiltModules;
import com.piaggio.bike.ui.settings.backup.tutorial.TutorialBackupActivity_GeneratedInjector;
import com.piaggio.bike.ui.settings.backup.tutorial.dialog.TutorialBackupBottomSheetDialogFragment_GeneratedInjector;
import com.piaggio.bike.ui.settings.backup.tutorial.screen.TutorialBackupFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.SosContactActivity_GeneratedInjector;
import com.piaggio.bike.ui.sos.SosEventActivity_GeneratedInjector;
import com.piaggio.bike.ui.sos.contact.SosContactFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.contact.SosContactViewModel_HiltModules;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel_HiltModules;
import com.piaggio.bike.ui.sos.main.SosFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel_HiltModules;
import com.piaggio.bike.ui.sos.request.SosRequestFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.request.SosRequestViewModel_HiltModules;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventViewModel_HiltModules;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactViewModel_HiltModules;
import com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity_GeneratedInjector;
import com.piaggio.bike.ui.sos.tutorial.SosTutorialFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.widget.SosWidgetFragment_GeneratedInjector;
import com.piaggio.bike.ui.sos.widget.SosWidgetViewModel_HiltModules;
import com.piaggio.bike.ui.splash.SplashActivity_GeneratedInjector;
import com.piaggio.bike.ui.user.DeleteAccountFragment_GeneratedInjector;
import com.piaggio.bike.ui.user.UserViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.configuration.VehicleDetailActivity_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.features.widget.LockUnlockWidgetFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetViewModel_HiltModules;
import com.piaggio.bike.ui.vehicle.pairing.PairingActivity_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment_GeneratedInjector;
import com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment_GeneratedInjector;
import dagger.Binds;
import dagger.Component;
import dagger.Module;
import dagger.Subcomponent;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_DefaultViewModelFactories_ActivityModule;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ViewModelModule;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_LifecycleModule;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivitySavedStateHandleModule;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.HiltWrapper_ActivityModule;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;
import jakarta.inject.Singleton;

/* JADX INFO: loaded from: classes4.dex */
public final class PiaggioApplication_HiltComponents {

    @Subcomponent(modules = {HiltWrapper_ActivityModule.class, HiltWrapper_DefaultViewModelFactories_ActivityModule.class, FragmentCBuilderModule.class, ViewCBuilderModule.class})
    public static abstract class ActivityC implements AuthenticationActivity_GeneratedInjector, PhotoActivity_GeneratedInjector, HomeActivity_GeneratedInjector, DealerLocatorActivity_GeneratedInjector, NavigatorLicenseDetailActivity_GeneratedInjector, GpxActivity_GeneratedInjector, NavigatorActivity_GeneratedInjector, NavigatorPurchaseActivity_GeneratedInjector, NavigatorSettingsActivity_GeneratedInjector, NavigatorSettingsLanguageActivity_GeneratedInjector, NavigatorMapDownloadActivity_GeneratedInjector, SettingsActivity_GeneratedInjector, RestoreDataActivity_GeneratedInjector, TutorialBackupActivity_GeneratedInjector, SosContactActivity_GeneratedInjector, SosEventActivity_GeneratedInjector, SosTutorialActivity_GeneratedInjector, SplashActivity_GeneratedInjector, VehicleDetailActivity_GeneratedInjector, VehicleFeaturesActivity_GeneratedInjector, CornerByCornerActivity_GeneratedInjector, PairingActivity_GeneratedInjector, ActivityComponent, DefaultViewModelFactories.ActivityEntryPoint, HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint, FragmentComponentManager.FragmentComponentBuilderEntryPoint, ViewComponentManager.ViewComponentBuilderEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ActivityComponentBuilder {
        }
    }

    @Module(subcomponents = {ActivityC.class})
    interface ActivityCBuilderModule {
        @Binds
        ActivityComponentBuilder bind(ActivityC.Builder builder);
    }

    @Subcomponent(modules = {BackupDataViewModel_HiltModules.KeyModule.class, CircuitAllRideDataViewModel_HiltModules.KeyModule.class, CircuitDetailViewModel_HiltModules.KeyModule.class, CircuitSectionSettingViewModel_HiltModules.KeyModule.class, CircuitSettingViewModel_HiltModules.KeyModule.class, CircuitsViewModel_HiltModules.KeyModule.class, CornerByCornerViewModel_HiltModules.KeyModule.class, CornerByCornerWidgetViewModel_HiltModules.KeyModule.class, DealerLocatorViewModel_HiltModules.KeyModule.class, EditRouteViewModel_HiltModules.KeyModule.class, FeatureCatalogViewModel_HiltModules.KeyModule.class, FeaturePurchaseDetailViewModel_HiltModules.KeyModule.class, FeaturePurchaseProcessViewModel_HiltModules.KeyModule.class, GpxNavigatorViewModel_HiltModules.KeyModule.class, GpxRoutesViewModel_HiltModules.KeyModule.class, HiltWrapper_ActivityRetainedComponentManager_LifecycleModule.class, HiltWrapper_ActivitySavedStateHandleModule.class, ImportRouteViewModel_HiltModules.KeyModule.class, MapDetailViewModel_HiltModules.KeyModule.class, NavigatorLicenseRedirectViewModel_HiltModules.KeyModule.class, NavigatorLicenseViewModel_HiltModules.KeyModule.class, NavigatorPurchaseViewModel_HiltModules.KeyModule.class, NavigatorWidgetViewModel_HiltModules.KeyModule.class, ActivityCBuilderModule.class, ViewModelCBuilderModule.class, RestoreDataViewModel_HiltModules.KeyModule.class, SosContactViewModel_HiltModules.KeyModule.class, SosFallEventViewModel_HiltModules.KeyModule.class, SosHomeViewModel_HiltModules.KeyModule.class, SosReceivedEventViewModel_HiltModules.KeyModule.class, SosRequestViewModel_HiltModules.KeyModule.class, SosSentEventViewModel_HiltModules.KeyModule.class, SosSetAsPrimaryContactViewModel_HiltModules.KeyModule.class, SosWidgetViewModel_HiltModules.KeyModule.class, UserViewModel_HiltModules.KeyModule.class, VehicleFeaturesViewModel_HiltModules.KeyModule.class})
    public static abstract class ActivityRetainedC implements ActivityRetainedComponent, ActivityComponentManager.ActivityComponentBuilderEntryPoint, HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ActivityRetainedComponentBuilder {
        }
    }

    @Module(subcomponents = {ActivityRetainedC.class})
    interface ActivityRetainedCBuilderModule {
        @Binds
        ActivityRetainedComponentBuilder bind(ActivityRetainedC.Builder builder);
    }

    @Subcomponent(modules = {ViewWithFragmentCBuilderModule.class})
    public static abstract class FragmentC implements AuthenticationFragment_GeneratedInjector, SignInFragment_GeneratedInjector, CommunityFragment_GeneratedInjector, CameraFragment_GeneratedInjector, PhotoViewerFragment_GeneratedInjector, HomeFragment_GeneratedInjector, HomeMenuFragment_GeneratedInjector, HomeReminderFragment_GeneratedInjector, DealerLocatorFragment_GeneratedInjector, MapDetailFragment_GeneratedInjector, NavigatorLicenseDetailFragment_GeneratedInjector, EditRouteFragment_GeneratedInjector, ImportRouteFragment_GeneratedInjector, GpxRoutesFragment_GeneratedInjector, NavigatorPurchaseFragment_GeneratedInjector, NavigatorSettingsActivity_NavigatorSettingFragment_GeneratedInjector, NavigatorSettingsLanguageActivity_LanguagesFragment_GeneratedInjector, NavigatorMapDownloaderFragment_GeneratedInjector, NavigatorMapDownloaderListFragment_GeneratedInjector, NavigatorWidgetFragment_GeneratedInjector, SettingsFragment_GeneratedInjector, VehicleInfoFragment_GeneratedInjector, BackupDataFragment_GeneratedInjector, RestoreDataFragment_GeneratedInjector, TutorialBackupBottomSheetDialogFragment_GeneratedInjector, TutorialBackupFragment_GeneratedInjector, SosContactFragment_GeneratedInjector, SosFallEventFragment_GeneratedInjector, SosFragment_GeneratedInjector, SosReceivedEventFragment_GeneratedInjector, SosRequestFragment_GeneratedInjector, SosSentEventFragment_GeneratedInjector, SosSetAsPrimaryContactFragment_GeneratedInjector, SosTutorialFragment_GeneratedInjector, SosWidgetFragment_GeneratedInjector, DeleteAccountFragment_GeneratedInjector, VehicleListFragment_GeneratedInjector, FeatureCatalogFragment_GeneratedInjector, CircuitAllRideDataFragment_GeneratedInjector, CircuitsFragment_GeneratedInjector, CircuitDetailFragment_GeneratedInjector, CXCFileUploadFragment_GeneratedInjector, CircuitSettingFragment_GeneratedInjector, CircuitSectionSettingFragment_GeneratedInjector, FeaturePurchaseDetailFragment_GeneratedInjector, FeaturePurchaseProcessFragment_GeneratedInjector, LockUnlockWidgetFragment_GeneratedInjector, CornerByCornerWidgetFragment_GeneratedInjector, ConnectionVehicleSaveFragment_GeneratedInjector, StatisticsFragment_GeneratedInjector, FragmentComponent, DefaultViewModelFactories.FragmentEntryPoint, ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends FragmentComponentBuilder {
        }
    }

    @Module(subcomponents = {FragmentC.class})
    interface FragmentCBuilderModule {
        @Binds
        FragmentComponentBuilder bind(FragmentC.Builder builder);
    }

    @Subcomponent
    public static abstract class ServiceC implements VehicleService_GeneratedInjector, ServiceComponent, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ServiceComponentBuilder {
        }
    }

    @Module(subcomponents = {ServiceC.class})
    interface ServiceCBuilderModule {
        @Binds
        ServiceComponentBuilder bind(ServiceC.Builder builder);
    }

    @Singleton
    @Component(modules = {AppModule.class, ApplicationContextModule.class, ConstantModule.class, DispatcherModule.class, HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule.class, HiltWrapper_WorkerFactoryModule.class, LocalDataModule.class, ManagerModule.class, NetworkModule.class, ActivityRetainedCBuilderModule.class, ServiceCBuilderModule.class, RepositoryModule.class, SOSFallReportWorker_HiltModule.class})
    @javax.inject.Singleton
    public static abstract class SingletonC implements PiaggioApplication_GeneratedInjector, ManagerModule.UnlockFeatureManagerEntryPoint, DataManager.DataManagerDependencyInterface, FragmentGetContextFix.FragmentGetContextFixEntryPoint, HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint, ServiceComponentManager.ServiceComponentBuilderEntryPoint, SingletonComponent, GeneratedComponent {
    }

    @Subcomponent
    public static abstract class ViewC implements ViewComponent, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ViewComponentBuilder {
        }
    }

    @Module(subcomponents = {ViewC.class})
    interface ViewCBuilderModule {
        @Binds
        ViewComponentBuilder bind(ViewC.Builder builder);
    }

    @Subcomponent(modules = {BackupDataViewModel_HiltModules.BindsModule.class, CircuitAllRideDataViewModel_HiltModules.BindsModule.class, CircuitDetailViewModel_HiltModules.BindsModule.class, CircuitSectionSettingViewModel_HiltModules.BindsModule.class, CircuitSettingViewModel_HiltModules.BindsModule.class, CircuitsViewModel_HiltModules.BindsModule.class, CornerByCornerViewModel_HiltModules.BindsModule.class, CornerByCornerWidgetViewModel_HiltModules.BindsModule.class, DealerLocatorViewModel_HiltModules.BindsModule.class, EditRouteViewModel_HiltModules.BindsModule.class, FeatureCatalogViewModel_HiltModules.BindsModule.class, FeaturePurchaseDetailViewModel_HiltModules.BindsModule.class, FeaturePurchaseProcessViewModel_HiltModules.BindsModule.class, GpxNavigatorViewModel_HiltModules.BindsModule.class, GpxRoutesViewModel_HiltModules.BindsModule.class, HiltWrapper_HiltViewModelFactory_ViewModelModule.class, ImportRouteViewModel_HiltModules.BindsModule.class, MapDetailViewModel_HiltModules.BindsModule.class, NavigatorLicenseRedirectViewModel_HiltModules.BindsModule.class, NavigatorLicenseViewModel_HiltModules.BindsModule.class, NavigatorPurchaseViewModel_HiltModules.BindsModule.class, NavigatorWidgetViewModel_HiltModules.BindsModule.class, RestoreDataViewModel_HiltModules.BindsModule.class, SosContactViewModel_HiltModules.BindsModule.class, SosFallEventViewModel_HiltModules.BindsModule.class, SosHomeViewModel_HiltModules.BindsModule.class, SosReceivedEventViewModel_HiltModules.BindsModule.class, SosRequestViewModel_HiltModules.BindsModule.class, SosSentEventViewModel_HiltModules.BindsModule.class, SosSetAsPrimaryContactViewModel_HiltModules.BindsModule.class, SosWidgetViewModel_HiltModules.BindsModule.class, UserViewModel_HiltModules.BindsModule.class, VehicleFeaturesViewModel_HiltModules.BindsModule.class})
    public static abstract class ViewModelC implements ViewModelComponent, HiltViewModelFactory.ViewModelFactoriesEntryPoint, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ViewModelComponentBuilder {
        }
    }

    @Module(subcomponents = {ViewModelC.class})
    interface ViewModelCBuilderModule {
        @Binds
        ViewModelComponentBuilder bind(ViewModelC.Builder builder);
    }

    @Subcomponent
    public static abstract class ViewWithFragmentC implements ViewWithFragmentComponent, GeneratedComponent {

        @Subcomponent.Builder
        interface Builder extends ViewWithFragmentComponentBuilder {
        }
    }

    @Module(subcomponents = {ViewWithFragmentC.class})
    interface ViewWithFragmentCBuilderModule {
        @Binds
        ViewWithFragmentComponentBuilder bind(ViewWithFragmentC.Builder builder);
    }

    private PiaggioApplication_HiltComponents() {
    }
}
