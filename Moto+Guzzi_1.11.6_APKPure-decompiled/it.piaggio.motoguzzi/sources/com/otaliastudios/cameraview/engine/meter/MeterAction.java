package com.otaliastudios.cameraview.engine.meter;

import com.otaliastudios.cameraview.CameraLogger;
import com.otaliastudios.cameraview.engine.CameraEngine;
import com.otaliastudios.cameraview.engine.action.ActionHolder;
import com.otaliastudios.cameraview.engine.action.ActionWrapper;
import com.otaliastudios.cameraview.engine.action.Actions;
import com.otaliastudios.cameraview.engine.action.BaseAction;
import com.otaliastudios.cameraview.engine.metering.Camera2MeteringTransform;
import com.otaliastudios.cameraview.engine.offset.Reference;
import com.otaliastudios.cameraview.metering.MeteringRegions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MeterAction extends ActionWrapper {
    private BaseAction action;
    private final CameraEngine engine;
    private List<BaseMeter> meters;
    private final MeteringRegions regions;
    private final boolean skipIfPossible;
    private static final String TAG = "MeterAction";
    private static final CameraLogger LOG = CameraLogger.create(TAG);

    public MeterAction(CameraEngine cameraEngine, MeteringRegions meteringRegions, boolean z) {
        this.regions = meteringRegions;
        this.engine = cameraEngine;
        this.skipIfPossible = z;
    }

    @Override // com.otaliastudios.cameraview.engine.action.ActionWrapper
    public BaseAction getAction() {
        return this.action;
    }

    public boolean isSuccessful() {
        Iterator<BaseMeter> it2 = this.meters.iterator();
        while (it2.hasNext()) {
            if (!it2.next().isSuccessful()) {
                LOG.i("isSuccessful:", "returning false.");
                return false;
            }
        }
        LOG.i("isSuccessful:", "returning true.");
        return true;
    }

    @Override // com.otaliastudios.cameraview.engine.action.ActionWrapper, com.otaliastudios.cameraview.engine.action.BaseAction
    protected void onStart(ActionHolder actionHolder) {
        CameraLogger cameraLogger = LOG;
        cameraLogger.w("onStart:", "initializing.");
        initialize(actionHolder);
        cameraLogger.w("onStart:", "initialized.");
        super.onStart(actionHolder);
    }

    private void initialize(ActionHolder actionHolder) {
        List arrayList = new ArrayList();
        if (this.regions != null) {
            Camera2MeteringTransform camera2MeteringTransform = new Camera2MeteringTransform(this.engine.getAngles(), this.engine.getPreview().getSurfaceSize(), this.engine.getPreviewStreamSize(Reference.VIEW), this.engine.getPreview().isCropping(), actionHolder.getCharacteristics(this), actionHolder.getBuilder(this));
            arrayList = this.regions.transform(camera2MeteringTransform).get(Integer.MAX_VALUE, camera2MeteringTransform);
        }
        ExposureMeter exposureMeter = new ExposureMeter(arrayList, this.skipIfPossible);
        FocusMeter focusMeter = new FocusMeter(arrayList, this.skipIfPossible);
        WhiteBalanceMeter whiteBalanceMeter = new WhiteBalanceMeter(arrayList, this.skipIfPossible);
        this.meters = Arrays.asList(exposureMeter, focusMeter, whiteBalanceMeter);
        this.action = Actions.together(exposureMeter, focusMeter, whiteBalanceMeter);
    }
}
