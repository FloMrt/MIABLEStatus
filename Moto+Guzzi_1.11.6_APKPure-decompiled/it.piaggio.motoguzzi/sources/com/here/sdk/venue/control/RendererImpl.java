package com.here.sdk.venue.control;

import com.here.NativeBase;
import com.here.sdk.core.GeoBox;
import com.here.sdk.venue.data.Crosswalk;
import com.here.sdk.venue.data.VenueGeometry;
import com.here.sdk.venue.data.VenueTopology;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class RendererImpl extends NativeBase implements Renderer {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.Renderer
    public native void addVenue(Venue venue);

    @Override // com.here.sdk.venue.control.Renderer
    public native boolean center(VenueGeometry venueGeometry);

    @Override // com.here.sdk.venue.control.Renderer
    public native GeoBox getViewRectangle();

    @Override // com.here.sdk.venue.control.Renderer
    public native float getZoomLevel();

    @Override // com.here.sdk.venue.control.Renderer
    public native void removeVenue(Venue venue);

    @Override // com.here.sdk.venue.control.Renderer
    public native void selectVenue(Venue venue);

    @Override // com.here.sdk.venue.control.Renderer
    public native void update();

    @Override // com.here.sdk.venue.control.Renderer
    public native void updateCrosswalk(Venue venue, List<Crosswalk> list);

    @Override // com.here.sdk.venue.control.Renderer
    public native void updateGeometries(Venue venue, List<VenueGeometry> list);

    @Override // com.here.sdk.venue.control.Renderer
    public native void updateTopologies(Venue venue, List<VenueTopology> list);

    protected RendererImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.RendererImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RendererImpl.disposeNativeHandle(j2);
            }
        });
    }
}
