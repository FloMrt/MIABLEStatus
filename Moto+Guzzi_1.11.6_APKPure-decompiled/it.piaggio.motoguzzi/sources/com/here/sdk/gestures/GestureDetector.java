package com.here.sdk.gestures;

import android.view.MotionEvent;
import com.here.sdk.core.Point2D;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GestureDetector {
    private InternalGestureDetector mDetector;

    private static class TouchEvent {
        Map<Long, TouchPoint> points;
        long timestamp;
        TouchPhase touchPhase;

        TouchEvent(Map<Long, TouchPoint> map, long j, TouchPhase touchPhase) {
            this.points = map;
            this.timestamp = j;
            this.touchPhase = touchPhase;
        }
    }

    public GestureDetector(InternalGestureDetector internalGestureDetector) {
        this.mDetector = internalGestureDetector;
    }

    public void processMotionEvent(MotionEvent motionEvent) {
        TouchEvent touchEventConvert = convert(motionEvent);
        this.mDetector.processTouchEvent(touchEventConvert.points, touchEventConvert.timestamp, touchEventConvert.touchPhase);
    }

    public Gestures getGestures() {
        return this.mDetector.getGestures();
    }

    private static TouchEvent convert(MotionEvent motionEvent) {
        HashMap map = new HashMap();
        int pointerCount = motionEvent.getPointerCount();
        TouchPhase eventPhase = getEventPhase(motionEvent);
        int i = 0;
        while (i < pointerCount) {
            long pointerId = motionEvent.getPointerId(i);
            map.put(Long.valueOf(pointerId), new TouchPoint(pointerId, new Point2D(motionEvent.getX(i), motionEvent.getY(i)), (motionEvent.getActionIndex() == i || eventPhase == TouchPhase.MOVE) ? eventPhase : TouchPhase.STATIONARY));
            i++;
        }
        return new TouchEvent(map, motionEvent.getEventTime(), eventPhase);
    }

    private static TouchPhase getEventPhase(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    return TouchPhase.MOVE;
                }
                if (actionMasked == 3) {
                    return TouchPhase.CANCEL;
                }
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return null;
                    }
                }
            }
            return TouchPhase.END;
        }
        return TouchPhase.BEGIN;
    }
}
