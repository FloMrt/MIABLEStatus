package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Point3D;

/* JADX INFO: loaded from: classes4.dex */
public class MeshBuilder extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make();

    public native Mesh build();

    public native QuadMeshBuilder quad(Point3D point3D, Point3D point3D2, Point3D point3D3, Point3D point3D4);

    public native TriangleMeshBuilder triangle(Point3D point3D, Point3D point3D2, Point3D point3D3);

    public MeshBuilder() {
        this(make(), null);
        cacheThisInstance();
    }

    protected MeshBuilder(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MeshBuilder.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MeshBuilder.disposeNativeHandle(j2);
            }
        });
    }
}
