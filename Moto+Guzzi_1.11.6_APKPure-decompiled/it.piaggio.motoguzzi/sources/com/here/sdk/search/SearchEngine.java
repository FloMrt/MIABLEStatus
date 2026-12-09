package com.here.sdk.search;

import com.here.NativeBase;
import com.here.sdk.core.GeoCircle;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.PickedPlace;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchEngine extends NativeBase implements SearchInterface {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    public native TaskHandle search(GeoCircle geoCircle, SearchOptions searchOptions, SearchCallback searchCallback);

    public native TaskHandle search(GeoCircle geoCircle, SearchOptions searchOptions, SearchCallbackExtended searchCallbackExtended);

    public native TaskHandle search(GeoCoordinates geoCoordinates, SearchOptions searchOptions, SearchCallbackExtended searchCallbackExtended);

    public native TaskHandle search(AddressQuery addressQuery, SearchOptions searchOptions, SearchCallbackExtended searchCallbackExtended);

    public native TaskHandle search(CategoryQuery categoryQuery, SearchOptions searchOptions, SearchCallbackExtended searchCallbackExtended);

    public native TaskHandle search(PlaceIdQuery placeIdQuery, LanguageCode languageCode, PlaceIdSearchCallbackExtended placeIdSearchCallbackExtended);

    public native TaskHandle search(TextQuery textQuery, SearchOptions searchOptions, SearchCallbackExtended searchCallbackExtended);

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

    public native TaskHandle sendRequest(String str, SearchCallback searchCallback);

    public native TaskHandle sendRequest(String str, SearchCallbackExtended searchCallbackExtended);

    public native SearchError setCustomOption(String str, String str2);

    native void setEVInterface(EVSearchInterface eVSearchInterface);

    public native TaskHandle suggest(TextQuery textQuery, SearchOptions searchOptions, SuggestCallbackExtended suggestCallbackExtended);

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle suggestByText(TextQuery textQuery, SearchOptions searchOptions, SuggestCallback suggestCallback);

    public SearchEngine() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public SearchEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected SearchEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.SearchEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SearchEngine.disposeNativeHandle(j2);
            }
        });
    }
}
