package org.apache.commons.jexl2;

import java.math.MathContext;

/* JADX INFO: loaded from: classes5.dex */
public class JexlThreadedArithmetic extends JexlArithmetic {
    static final ThreadLocal<Features> FEATURES = new ThreadLocal<Features>() { // from class: org.apache.commons.jexl2.JexlThreadedArithmetic.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public synchronized Features initialValue() {
            return new Features();
        }
    };

    static class Features {
        private Boolean lenient = null;
        private MathContext mathContext = null;
        private Integer mathScale = null;

        Features() {
        }
    }

    public JexlThreadedArithmetic(boolean z) {
        super(z);
    }

    public JexlThreadedArithmetic(boolean z, MathContext mathContext, int i) {
        super(z, mathContext, i);
    }

    public static void setLenient(Boolean bool) {
        FEATURES.get().lenient = bool;
    }

    public static void setMathScale(Integer num) {
        FEATURES.get().mathScale = num;
    }

    public static void setMathContext(MathContext mathContext) {
        FEATURES.get().mathContext = mathContext;
    }

    @Override // org.apache.commons.jexl2.JexlArithmetic
    public boolean isLenient() {
        Boolean bool = FEATURES.get().lenient;
        return bool == null ? super.isLenient() : bool.booleanValue();
    }

    @Override // org.apache.commons.jexl2.JexlArithmetic
    public int getMathScale() {
        Integer num = FEATURES.get().mathScale;
        return num == null ? super.getMathScale() : num.intValue();
    }

    @Override // org.apache.commons.jexl2.JexlArithmetic
    public MathContext getMathContext() {
        MathContext mathContext = FEATURES.get().mathContext;
        return mathContext == null ? super.getMathContext() : mathContext;
    }
}
