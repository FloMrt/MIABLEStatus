package com.here.sdk.search;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.PickedPlace;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
class SearchInterfaceImpl extends NativeBase implements SearchInterface {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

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

    @Override // com.here.sdk.search.SearchInterface
    public native TaskHandle suggestByText(TextQuery textQuery, SearchOptions searchOptions, SuggestCallback suggestCallback);

    protected SearchInterfaceImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.SearchInterfaceImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SearchInterfaceImpl.disposeNativeHandle(j2);
            }
        });
    }
}
