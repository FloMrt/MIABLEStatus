package com.here.sdk.search;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.PickedPlace;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.OnTaskCompleted;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class OfflineSearchEngine extends NativeBase implements SearchInterface {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    public static native OfflineSearchIndex.Error setIndexOptions(SDKNativeEngine sDKNativeEngine, OfflineSearchIndex.Options options, OfflineSearchIndexListener offlineSearchIndexListener);

    public native TaskHandle attach(MyPlaces myPlaces, OnTaskCompleted onTaskCompleted);

    public native TaskHandle search(StructuredQuery structuredQuery, SearchOptions searchOptions, SearchCallback searchCallback);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle searchByAddress(AddressQuery addressQuery, SearchOptions searchOptions, SearchCallback searchCallback);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle searchByCategory(CategoryQuery categoryQuery, SearchOptions searchOptions, SearchCallback searchCallback);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle searchByCoordinates(GeoCoordinates geoCoordinates, SearchOptions searchOptions, SearchCallback searchCallback);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle searchByPickedPlace(PickedPlace pickedPlace, LanguageCode languageCode, PlaceIdSearchCallback placeIdSearchCallback);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle searchByPlaceId(PlaceIdQuery placeIdQuery, LanguageCode languageCode, PlaceIdSearchCallback placeIdSearchCallback);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle searchByText(TextQuery textQuery, SearchOptions searchOptions, SearchCallback searchCallback);

    public native TaskHandle suggest(StructuredQuery structuredQuery, SearchOptions searchOptions, SuggestCallback suggestCallback);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle suggestByText(TextQuery textQuery, SearchOptions searchOptions, SuggestCallback suggestCallback);

    public OfflineSearchEngine() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public OfflineSearchEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected OfflineSearchEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.OfflineSearchEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OfflineSearchEngine.disposeNativeHandle(j2);
            }
        });
    }
}
