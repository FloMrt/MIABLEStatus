package com.here.services.playback.internal.cell;

import com.here.odnp.cell.ICellManager;
import com.here.odnp.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class NullCellManager implements ICellManager {
    private static final String TAG = "services.playback.internal.cell.NullCellManager";

    @Override // com.here.odnp.cell.ICellManager
    public void cancelCellScan() {
    }

    @Override // com.here.odnp.cell.ICellManager
    public void close() {
    }

    @Override // com.here.odnp.cell.ICellManager
    public boolean isCellNeighborSupported() {
        return true;
    }

    @Override // com.here.odnp.cell.ICellManager
    public boolean isCellSupported() {
        return true;
    }

    @Override // com.here.odnp.cell.ICellManager
    public void open(ICellManager.ICellListener iCellListener) {
    }

    @Override // com.here.odnp.cell.ICellManager
    public boolean startCellScan() {
        return false;
    }

    public NullCellManager() {
        Log.v(TAG, "NullCellManager", new Object[0]);
    }
}
