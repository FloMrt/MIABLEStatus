package com.here.sdk.mapview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Point2D;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class ViewPinsManager extends FrameLayout implements MapCameraListener {
    private static final FrameLayout.LayoutParams sOverlayParameter = new FrameLayout.LayoutParams(-2, -2);
    private GeoConverter mConverter;
    private int mHeight;
    private List<ViewPinImpl> mViewPins;
    private int mWidth;

    ViewPinsManager(Context context) {
        super(context);
        this.mViewPins = new LinkedList();
    }

    @Override // com.here.sdk.mapview.MapCameraListener
    public void onMapCameraUpdated(MapCamera.State state) {
        updatePositions();
    }

    void updatePositions() {
        Iterator<ViewPinImpl> it2 = this.mViewPins.iterator();
        while (it2.hasNext()) {
            it2.next().updatePosition();
        }
    }

    void setup(GeoConverter geoConverter, int i, int i2) {
        this.mConverter = geoConverter;
        this.mWidth = i;
        this.mHeight = i2;
        measure(i, i2);
        for (ViewPinImpl viewPinImpl : this.mViewPins) {
            viewPinImpl.getView().measure(this.mWidth, this.mHeight);
            viewPinImpl.updatePosition();
        }
    }

    MapView.ViewPin pinView(View view, GeoCoordinates geoCoordinates) {
        if (view.getParent() != null || findViewPin(view) != null) {
            return null;
        }
        ViewPinImpl viewPinImpl = new ViewPinImpl(this, view, geoCoordinates);
        this.mViewPins.add(viewPinImpl);
        addView(view, sOverlayParameter);
        viewPinImpl.getView().measure(this.mWidth, this.mHeight);
        viewPinImpl.updatePosition();
        return viewPinImpl;
    }

    void unpinView(View view) {
        ViewPinImpl viewPinImplFindViewPin = findViewPin(view);
        if (viewPinImplFindViewPin == null) {
            return;
        }
        this.mViewPins.remove(viewPinImplFindViewPin);
        removeView(view);
    }

    List<ViewPinImpl> getViewPins() {
        return this.mViewPins;
    }

    Point2D convertToScreenCoordinates(GeoCoordinates geoCoordinates) {
        Point2D point2DApply;
        GeoConverter geoConverter = this.mConverter;
        if (geoConverter != null && (point2DApply = geoConverter.apply(geoCoordinates)) != null && point2DApply.x >= 0.0d && point2DApply.x < this.mWidth && point2DApply.y >= 0.0d && point2DApply.y < this.mHeight) {
            return point2DApply;
        }
        return null;
    }

    private ViewPinImpl findViewPin(View view) {
        for (ViewPinImpl viewPinImpl : this.mViewPins) {
            if (viewPinImpl.getView() == view) {
                return viewPinImpl;
            }
        }
        return null;
    }
}
