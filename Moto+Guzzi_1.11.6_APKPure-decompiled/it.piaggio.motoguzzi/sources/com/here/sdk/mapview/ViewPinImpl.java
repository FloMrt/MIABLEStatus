package com.here.sdk.mapview;

import android.view.View;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Point2D;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
class ViewPinImpl implements MapView.ViewPin {
    private Anchor2D mAnchorPoint = new Anchor2D(0.5d, 0.5d);
    private GeoCoordinates mGeoCoordinates;
    private View mView;
    private WeakReference<ViewPinsManager> mViewPinsManager;

    ViewPinImpl(ViewPinsManager viewPinsManager, View view, GeoCoordinates geoCoordinates) {
        this.mViewPinsManager = new WeakReference<>(viewPinsManager);
        this.mView = view;
        this.mGeoCoordinates = geoCoordinates;
    }

    @Override // com.here.sdk.mapview.MapView.ViewPin
    public void unpin() {
        ViewPinsManager viewPinsManager = this.mViewPinsManager.get();
        if (viewPinsManager != null) {
            viewPinsManager.unpinView(getView());
        }
        this.mViewPinsManager = null;
    }

    @Override // com.here.sdk.mapview.MapView.ViewPin
    public GeoCoordinates getGeoCoordinates() {
        return this.mGeoCoordinates;
    }

    @Override // com.here.sdk.mapview.MapView.ViewPin
    public void setGeoCoordinates(GeoCoordinates geoCoordinates) {
        this.mGeoCoordinates = geoCoordinates;
        updatePosition();
    }

    @Override // com.here.sdk.mapview.MapView.ViewPin
    public void setAnchorPoint(Anchor2D anchor2D) {
        this.mAnchorPoint = new Anchor2D(anchor2D.horizontal, anchor2D.vertical);
        updatePosition();
    }

    @Override // com.here.sdk.mapview.MapView.ViewPin
    public Anchor2D getAnchorPoint() {
        return this.mAnchorPoint;
    }

    View getView() {
        return this.mView;
    }

    void updatePosition() {
        ViewPinsManager viewPinsManager = this.mViewPinsManager.get();
        if (viewPinsManager == null) {
            return;
        }
        Point2D point2DConvertToScreenCoordinates = viewPinsManager.convertToScreenCoordinates(this.mGeoCoordinates);
        if (point2DConvertToScreenCoordinates == null) {
            this.mView.setVisibility(8);
            return;
        }
        double measuredWidth = -(((double) this.mView.getMeasuredWidth()) * this.mAnchorPoint.horizontal);
        double d = -(((double) this.mView.getMeasuredHeight()) * this.mAnchorPoint.vertical);
        if (this.mView.getLayoutDirection() == 1) {
            measuredWidth = (measuredWidth + ((double) this.mView.getMeasuredWidth())) - ((double) viewPinsManager.getWidth());
        }
        this.mView.setTranslationX((float) (point2DConvertToScreenCoordinates.x + measuredWidth));
        this.mView.setTranslationY((float) (point2DConvertToScreenCoordinates.y + d));
        this.mView.setVisibility(0);
    }
}
