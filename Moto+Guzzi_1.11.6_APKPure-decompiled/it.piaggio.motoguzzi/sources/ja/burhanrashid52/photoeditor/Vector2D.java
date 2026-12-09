package ja.burhanrashid52.photoeditor;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
class Vector2D extends PointF {
    public Vector2D() {
    }

    public Vector2D(float f, float f2) {
        super(f, f2);
    }

    public static float getAngle(Vector2D vector2D, Vector2D vector2D2) {
        vector2D.normalize();
        vector2D2.normalize();
        return (float) ((Math.atan2(vector2D2.y, vector2D2.x) - Math.atan2(vector2D.y, vector2D.x)) * 57.29577951308232d);
    }

    public void normalize() {
        float fSqrt = (float) Math.sqrt((this.x * this.x) + (this.y * this.y));
        this.x /= fSqrt;
        this.y /= fSqrt;
    }
}
