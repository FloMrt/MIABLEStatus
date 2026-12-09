package com.here.sdk.mapview;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.here.sdk.core.Color;
import com.here.sdk.core.engine.SDKLogger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
class AttributeUtils {
    private static final String LOG_TAG = "AttributeUtils";

    AttributeUtils() {
    }

    static MapViewOptions getOptions(Context context, AttributeSet attributeSet) {
        MapRenderMode mapRenderMode;
        MapProjection mapProjection;
        MapViewOptions mapViewOptions = null;
        if (context != null && attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, StyleableAttributes.mapView, 0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(StyleableAttributes.projection)) {
                mapViewOptions = new MapViewOptions();
                if (typedArrayObtainStyledAttributes.getInt(StyleableAttributes.projection, 0) == 1) {
                    mapProjection = MapProjection.WEB_MERCATOR;
                } else {
                    mapProjection = MapProjection.GLOBE;
                }
                mapViewOptions.projection = mapProjection;
            }
            if (typedArrayObtainStyledAttributes.hasValue(StyleableAttributes.initialBackgroundColor)) {
                if (mapViewOptions == null) {
                    mapViewOptions = new MapViewOptions();
                }
                mapViewOptions.initialBackgroundColor = Color.valueOf(typedArrayObtainStyledAttributes.getColor(StyleableAttributes.initialBackgroundColor, MapView.DEFAULT_BACKGROUND_COLOR.toArgb()));
            }
            if (typedArrayObtainStyledAttributes.hasValue(StyleableAttributes.renderMode)) {
                if (mapViewOptions == null) {
                    mapViewOptions = new MapViewOptions();
                }
                if (typedArrayObtainStyledAttributes.getInt(StyleableAttributes.renderMode, 0) == 1) {
                    mapRenderMode = MapRenderMode.TEXTURE;
                } else {
                    mapRenderMode = MapRenderMode.SURFACE;
                }
                mapViewOptions.renderMode = mapRenderMode;
            }
        }
        return mapViewOptions;
    }

    static MapScheme getMapScheme(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, StyleableAttributes.mapView, 0, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(StyleableAttributes.mapScheme)) {
            return null;
        }
        int i = typedArrayObtainStyledAttributes.getInt(StyleableAttributes.mapScheme, 0);
        switch (i) {
            case 0:
                return MapScheme.NORMAL_DAY;
            case 1:
                return MapScheme.NORMAL_NIGHT;
            case 2:
                return MapScheme.SATELLITE;
            case 3:
                return MapScheme.HYBRID_DAY;
            case 4:
                return MapScheme.HYBRID_NIGHT;
            case 5:
                return MapScheme.LITE_DAY;
            case 6:
                return MapScheme.LITE_NIGHT;
            case 7:
                return MapScheme.LITE_HYBRID_DAY;
            case 8:
                return MapScheme.LITE_HYBRID_NIGHT;
            case 9:
                return MapScheme.LOGISTICS_DAY;
            default:
                SDKLogger.error(LOG_TAG, "Invalid map scheme value " + i);
                return null;
        }
    }

    static MapScene.LoadSceneCallback getCallback(final Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        if (context.isRestricted()) {
            throw new IllegalStateException("The on_load_scene attribute cannot be used within a restricted context");
        }
        final String string = context.getTheme().obtainStyledAttributes(attributeSet, StyleableAttributes.mapView, 0, 0).getString(StyleableAttributes.onLoadScene);
        if (string == null || string.isEmpty()) {
            return null;
        }
        try {
            final Method method = getActivity(context).getClass().getMethod(string, MapError.class);
            return new MapScene.LoadSceneCallback() { // from class: com.here.sdk.mapview.AttributeUtils$$ExternalSyntheticLambda0
                @Override // com.here.sdk.mapview.MapScene.LoadSceneCallback
                public final void onLoadScene(MapError mapError) {
                    AttributeUtils.lambda$getCallback$0(method, context, string, mapError);
                }
            };
        } catch (NoSuchMethodException unused) {
            throw new IllegalStateException("Could not find a method " + string + "(MapError) in activity " + getActivity(context));
        }
    }

    static /* synthetic */ void lambda$getCallback$0(Method method, Context context, String str, MapError mapError) {
        try {
            method.invoke(context, mapError);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(String.format("Could not execute non public method '%s' of the activity", str), e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException(String.format("Could not execute method '%s' of the activity", str), e2);
        }
    }

    private static Activity getActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }
}
