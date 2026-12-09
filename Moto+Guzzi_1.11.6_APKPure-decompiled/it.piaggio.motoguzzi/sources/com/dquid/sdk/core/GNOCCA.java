package com.dquid.sdk.core;

import com.dquid.sdk.utils.DQLog;

/* JADX INFO: loaded from: classes.dex */
public class GNOCCA {
    private static final int MAX_SIZE = 131072;
    private static final int MIN_SIZE = 1024;
    private static final String TAG = "GNOCCA";
    private final int SHRINK_THR = 100;
    private int lessThenQuarterCount = 0;
    private byte[] buffer = new byte[1024];
    private int rIdx = 0;
    private int wIdx = 0;
    private int quarterLength = 4096;

    public boolean setEmpty() {
        this.buffer = new byte[1024];
        this.rIdx = 0;
        this.wIdx = 0;
        this.quarterLength = 4096;
        return true;
    }

    public int bytesCount() {
        int i = this.wIdx - this.rIdx;
        byte[] bArr = this.buffer;
        return (i + bArr.length) % bArr.length;
    }

    public boolean isEmpty() {
        return this.rIdx == this.wIdx;
    }

    public int size() {
        return this.buffer.length;
    }

    public synchronized void put(byte[] bArr) throws IllegalArgumentException {
        if (bArr.length >= 131072) {
            throw new IllegalArgumentException("Data too large");
        }
        if (bytesAvailable() >= bArr.length) {
            _put(bArr);
        } else {
            byte[] bArr2 = this.buffer;
            if (bArr2.length == 131072) {
                DQLog.wtf(TAG, "Warning!!! GNOCCA (oh yeah) can't take anymore!", new Object[0]);
                _put(bArr);
                this.rIdx = (this.wIdx + 1) % this.buffer.length;
            } else {
                grow(getNewSizeForStoring((bArr2.length - bytesAvailable()) + bArr.length));
                _put(bArr);
            }
        }
    }

    public byte getByte() throws IndexOutOfBoundsException {
        return getByte(0);
    }

    public synchronized byte getByte(int i) throws IndexOutOfBoundsException {
        byte[] bArr;
        if (isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        if (i > (this.buffer.length - bytesAvailable()) - 1) {
            throw new IndexOutOfBoundsException();
        }
        bArr = this.buffer;
        return bArr[(this.rIdx + i) % bArr.length];
    }

    public synchronized byte[] get(int i) throws IndexOutOfBoundsException {
        byte[] bArr;
        int i2 = this.wIdx;
        int i3 = this.rIdx;
        if (i2 == i3 || i == 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 < i2) {
            int iMin = Math.min(i2 - i3, i);
            bArr = new byte[iMin];
            System.arraycopy(this.buffer, this.rIdx, bArr, 0, iMin);
        } else {
            byte[] bArr2 = this.buffer;
            if (bArr2.length - i3 >= i) {
                bArr = new byte[i];
                System.arraycopy(bArr2, i3, bArr, 0, i);
            } else {
                int iMin2 = Math.min(i - (bArr2.length - i3), i2);
                byte[] bArr3 = this.buffer;
                int length = bArr3.length;
                int i4 = this.rIdx;
                int i5 = iMin2 + (length - i4);
                byte[] bArr4 = new byte[i5];
                System.arraycopy(bArr3, i4, bArr4, 0, bArr3.length - i4);
                byte[] bArr5 = this.buffer;
                int length2 = bArr5.length;
                int i6 = this.rIdx;
                System.arraycopy(bArr5, 0, bArr4, length2 - i6, i5 - (bArr5.length - i6));
                bArr = bArr4;
            }
        }
        return bArr;
    }

    public synchronized byte take() throws IndexOutOfBoundsException {
        byte b;
        if (isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr = this.buffer;
        int length = bArr.length;
        int i = this.rIdx;
        b = bArr[(length + (i - 1)) % bArr.length];
        this.rIdx = (i + 1) % bArr.length;
        if (canShrink()) {
            shrink(getNewSizeForStoring(bytesCount()) << 1);
        }
        return b;
    }

    public synchronized byte[] take(int i) throws IllegalStateException {
        byte[] bArr;
        int i2 = this.wIdx;
        int i3 = this.rIdx;
        if (i2 == i3 || i == 0) {
            throw new IllegalStateException();
        }
        if (i3 < i2) {
            int iMin = Math.min(i2 - i3, i);
            bArr = new byte[iMin];
            System.arraycopy(this.buffer, this.rIdx, bArr, 0, iMin);
            this.rIdx += iMin;
        } else {
            byte[] bArr2 = this.buffer;
            if (bArr2.length - i3 >= i) {
                bArr = new byte[i];
                System.arraycopy(bArr2, i3, bArr, 0, i);
                this.rIdx = (this.rIdx + i) % this.buffer.length;
            } else {
                int iMin2 = Math.min(i - (bArr2.length - i3), i2);
                byte[] bArr3 = this.buffer;
                int length = bArr3.length;
                int i4 = this.rIdx;
                int i5 = iMin2 + (length - i4);
                byte[] bArr4 = new byte[i5];
                System.arraycopy(bArr3, i4, bArr4, 0, bArr3.length - i4);
                byte[] bArr5 = this.buffer;
                int length2 = bArr5.length;
                int i6 = this.rIdx;
                System.arraycopy(bArr5, 0, bArr4, length2 - i6, i5 - (bArr5.length - i6));
                this.rIdx = (this.rIdx + i5) % this.buffer.length;
                bArr = bArr4;
            }
        }
        if (canShrink()) {
            shrink(getNewSizeForStoring(bytesCount()) << 1);
        }
        return bArr;
    }

    private int bytesAvailable() {
        byte[] bArr = this.buffer;
        return ((bArr.length - (this.wIdx - this.rIdx)) - 1) % bArr.length;
    }

    private int getNewSizeForStoring(int i) {
        return 2 << ((int) (Math.log10(i) / Math.log10(2.0d)));
    }

    private void _put(byte[] bArr) {
        byte[] bArr2 = this.buffer;
        int length = bArr2.length;
        int i = this.wIdx;
        if (length - i < bArr.length) {
            System.arraycopy(bArr, 0, bArr2, i, bArr2.length - i);
            byte[] bArr3 = this.buffer;
            int length2 = bArr3.length;
            int i2 = this.wIdx;
            System.arraycopy(bArr, length2 - i2, bArr3, 0, bArr.length - (bArr3.length - i2));
            this.wIdx = bArr.length - (this.buffer.length - this.wIdx);
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i, bArr.length);
        this.wIdx = (this.wIdx + bArr.length) % this.buffer.length;
    }

    private boolean canShrink() {
        if (this.buffer.length > 1024) {
            if (bytesCount() < this.quarterLength) {
                int i = this.lessThenQuarterCount + 1;
                this.lessThenQuarterCount = i;
                if (i >= 100) {
                    return true;
                }
            } else {
                this.lessThenQuarterCount = 0;
            }
        }
        return false;
    }

    private void grow(int i) {
        byte[] bArr = new byte[i];
        int i2 = this.rIdx;
        int i3 = this.wIdx;
        if (i2 < i3) {
            System.arraycopy(this.buffer, i2, bArr, i2, i3 - i2);
        } else if (i3 < i2) {
            try {
                byte[] bArr2 = this.buffer;
                System.arraycopy(bArr2, i2, bArr, i2, bArr2.length - i2);
                byte[] bArr3 = this.buffer;
                System.arraycopy(bArr3, 0, bArr, bArr3.length, this.wIdx);
                this.wIdx = (this.wIdx + this.buffer.length) % i;
            } catch (ArrayIndexOutOfBoundsException e) {
                e.printStackTrace();
            }
        }
        this.buffer = bArr;
        this.quarterLength = i >> 2;
    }

    private void shrink(int i) {
        if (bytesCount() > i) {
            return;
        }
        byte[] bArr = new byte[i];
        try {
            System.arraycopy(get(bytesCount()), 0, bArr, 0, bytesCount());
            this.wIdx = bytesCount();
            this.rIdx = 0;
            this.buffer = bArr;
            this.quarterLength = Math.min(i >> 2, 1024);
        } catch (IndexOutOfBoundsException unused) {
        }
    }
}
