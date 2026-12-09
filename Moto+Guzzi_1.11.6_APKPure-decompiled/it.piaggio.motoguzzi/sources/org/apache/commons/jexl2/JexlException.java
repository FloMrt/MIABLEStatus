package org.apache.commons.jexl2;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.UndeclaredThrowableException;
import org.apache.commons.jexl2.parser.JexlNode;
import org.apache.commons.jexl2.parser.ParseException;
import org.apache.commons.jexl2.parser.TokenMgrError;

/* JADX INFO: loaded from: classes5.dex */
public class JexlException extends RuntimeException {
    private static final int MAX_EXCHARLOC = 10;
    private static final int MIN_EXCHARLOC = 5;
    public static final String NULL_OPERAND = "jexl.null";
    protected final transient JexlInfo info;
    protected final transient JexlNode mark;

    public JexlException(JexlNode jexlNode, String str) {
        super(str);
        this.mark = jexlNode;
        this.info = jexlNode != null ? jexlNode.debugInfo() : null;
    }

    public JexlException(JexlNode jexlNode, String str, Throwable th) {
        super(str, unwrap(th));
        this.mark = jexlNode;
        this.info = jexlNode != null ? jexlNode.debugInfo() : null;
    }

    public JexlException(JexlInfo jexlInfo, String str) {
        super(str);
        this.mark = null;
        this.info = jexlInfo;
    }

    public JexlException(JexlInfo jexlInfo, String str, Throwable th) {
        super(str, unwrap(th));
        this.mark = null;
        this.info = jexlInfo;
    }

    private static Throwable unwrap(Throwable th) {
        if (th instanceof InvocationTargetException) {
            return ((InvocationTargetException) th).getTargetException();
        }
        return th instanceof UndeclaredThrowableException ? ((UndeclaredThrowableException) th).getUndeclaredThrowable() : th;
    }

    protected String detailedMessage() {
        return super.getMessage();
    }

    protected String parserError(String str, String str2) {
        int column = this.info.debugInfo().getColumn();
        int i = column + 5;
        int i2 = column - 5;
        if (i2 < 0) {
            i = column + 10;
            i2 = 0;
        }
        int length = str2.length();
        if (length < 10) {
            return str + " error in '" + str2 + Constants.QUOTES;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" error near '... ");
        if (i > length) {
            i = length;
        }
        sb.append(str2.substring(i2, i));
        sb.append(" ...'");
        return sb.toString();
    }

    public static class Tokenization extends JexlException {
        public Tokenization(JexlInfo jexlInfo, CharSequence charSequence, TokenMgrError tokenMgrError) {
            super(merge(jexlInfo, tokenMgrError), charSequence.toString(), tokenMgrError);
        }

        private static DebugInfo merge(JexlInfo jexlInfo, TokenMgrError tokenMgrError) {
            DebugInfo debugInfo = jexlInfo != null ? jexlInfo.debugInfo() : null;
            if (tokenMgrError == null) {
                return debugInfo;
            }
            if (debugInfo == null) {
                return new DebugInfo("", tokenMgrError.getLine(), tokenMgrError.getColumn());
            }
            return new DebugInfo(debugInfo.getName(), tokenMgrError.getLine(), tokenMgrError.getColumn());
        }

        public String getExpression() {
            return super.detailedMessage();
        }

        @Override // org.apache.commons.jexl2.JexlException
        protected String detailedMessage() {
            return parserError("tokenization", getExpression());
        }
    }

    public static class Parsing extends JexlException {
        public Parsing(JexlInfo jexlInfo, CharSequence charSequence, ParseException parseException) {
            super(merge(jexlInfo, parseException), charSequence.toString(), parseException);
        }

        private static DebugInfo merge(JexlInfo jexlInfo, ParseException parseException) {
            DebugInfo debugInfo = jexlInfo != null ? jexlInfo.debugInfo() : null;
            if (parseException == null) {
                return debugInfo;
            }
            if (debugInfo == null) {
                return new DebugInfo("", parseException.getLine(), parseException.getColumn());
            }
            return new DebugInfo(debugInfo.getName(), parseException.getLine(), parseException.getColumn());
        }

        public String getExpression() {
            return super.detailedMessage();
        }

        @Override // org.apache.commons.jexl2.JexlException
        protected String detailedMessage() {
            return parserError("parsing", getExpression());
        }
    }

    public static class Variable extends JexlException {
        public Variable(JexlNode jexlNode, String str) {
            super(jexlNode, str);
        }

        public String getVariable() {
            return super.detailedMessage();
        }

        @Override // org.apache.commons.jexl2.JexlException
        protected String detailedMessage() {
            return "undefined variable " + getVariable();
        }
    }

    public static class Property extends JexlException {
        public Property(JexlNode jexlNode, String str) {
            super(jexlNode, str);
        }

        public String getProperty() {
            return super.detailedMessage();
        }

        @Override // org.apache.commons.jexl2.JexlException
        protected String detailedMessage() {
            return "inaccessible or unknown property " + getProperty();
        }
    }

    public static class Method extends JexlException {
        public Method(JexlNode jexlNode, String str) {
            super(jexlNode, str);
        }

        public String getMethod() {
            return super.detailedMessage();
        }

        @Override // org.apache.commons.jexl2.JexlException
        protected String detailedMessage() {
            return "unknown, ambiguous or inaccessible method " + getMethod();
        }
    }

    protected static class Return extends JexlException {
        private final Object result;

        protected Return(JexlNode jexlNode, String str, Object obj) {
            super(jexlNode, str);
            this.result = obj;
        }

        public Object getValue() {
            return this.result;
        }
    }

    protected static class Cancel extends JexlException {
        protected Cancel(JexlNode jexlNode) {
            super(jexlNode, "execution cancelled", (Throwable) null);
        }
    }

    public String getInfo(int[] iArr) {
        Debugger debugger = new Debugger();
        if (debugger.debug(this.mark)) {
            if (iArr != null && iArr.length >= 2) {
                iArr[0] = debugger.start();
                iArr[1] = debugger.end();
            }
            return debugger.data();
        }
        return "";
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Debugger debugger = new Debugger();
        StringBuilder sb = new StringBuilder();
        JexlInfo jexlInfo = this.info;
        if (jexlInfo != null) {
            sb.append(jexlInfo.debugString());
        }
        if (debugger.debug(this.mark)) {
            sb.append("![");
            sb.append(debugger.start());
            sb.append(",");
            sb.append(debugger.end());
            sb.append("]: '");
            sb.append(debugger.data());
            sb.append(Constants.QUOTES);
        }
        sb.append(' ');
        sb.append(detailedMessage());
        Throwable cause = getCause();
        if (cause != null && NULL_OPERAND == cause.getMessage()) {
            sb.append(" caused by null operand");
        }
        return sb.toString();
    }
}
