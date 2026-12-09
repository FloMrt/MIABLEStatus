package org.apache.commons.jexl2;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.apache.commons.jexl2.JexlEngine.SoftCache;
import org.apache.commons.jexl2.introspection.JexlMethod;
import org.apache.commons.jexl2.parser.ASTJexlScript;
import org.apache.commons.jexl2.parser.JexlNode;
import org.apache.commons.jexl2.parser.StringParser;

/* JADX INFO: loaded from: classes5.dex */
public final class UnifiedJEXL {
    private static final int CACHE_SIZE = 256;
    private static final char DEF_CHAR = '#';
    private static final char IMM_CHAR = '$';
    private final JexlEngine.SoftCache<String, Expression> cache;
    private final JexlEngine jexl;

    private enum BlockType {
        VERBATIM,
        DIRECTIVE
    }

    private enum ParseState {
        CONST,
        IMMEDIATE0,
        DEFERRED0,
        IMMEDIATE1,
        DEFERRED1,
        ESCAPE
    }

    public UnifiedJEXL(JexlEngine jexlEngine) {
        this(jexlEngine, 256);
    }

    public UnifiedJEXL(JexlEngine jexlEngine, int i) {
        this.jexl = jexlEngine;
        jexlEngine.getClass();
        this.cache = jexlEngine.new SoftCache<>(i);
    }

    private enum ExpressionType {
        CONSTANT(0),
        IMMEDIATE(1),
        DEFERRED(2),
        NESTED(2),
        COMPOSITE(-1);

        private final int index;

        ExpressionType(int i) {
            this.index = i;
        }
    }

    private static class ExpressionBuilder {
        private final int[] counts = {0, 0, 0};
        private final ArrayList<Expression> expressions;

        ExpressionBuilder(int i) {
            this.expressions = new ArrayList<>(i <= 0 ? 3 : i);
        }

        void add(Expression expression) {
            int[] iArr = this.counts;
            int i = expression.getType().index;
            iArr[i] = iArr[i] + 1;
            this.expressions.add(expression);
        }

        Expression build(UnifiedJEXL unifiedJEXL, Expression expression) {
            int i = 0;
            for (int i2 : this.counts) {
                i += i2;
            }
            if (this.expressions.size() != i) {
                throw new IllegalStateException("parsing algorithm error, exprs: " + this.expressions.size() + ", constant:" + this.counts[ExpressionType.CONSTANT.index] + ", immediate:" + this.counts[ExpressionType.IMMEDIATE.index] + ", deferred:" + this.counts[ExpressionType.DEFERRED.index]);
            }
            if (this.expressions.size() == 1) {
                return this.expressions.get(0);
            }
            unifiedJEXL.getClass();
            return unifiedJEXL.new CompositeExpression(this.counts, this.expressions, expression);
        }
    }

    public JexlEngine getEngine() {
        return this.jexl;
    }

    public void clearCache() {
        synchronized (this.cache) {
            this.cache.clear();
        }
    }

    public static class Exception extends RuntimeException {
        private static final long serialVersionUID = -8201402995815975726L;

        public Exception(String str, Throwable th) {
            super(str, th);
        }
    }

    public abstract class Expression {
        protected final Expression source;

        public abstract StringBuilder asString(StringBuilder sb);

        protected abstract Object evaluate(Interpreter interpreter);

        abstract ExpressionType getType();

        protected void getVariables(Set<List<String>> set) {
        }

        public boolean isImmediate() {
            return true;
        }

        protected Expression prepare(Interpreter interpreter) {
            return this;
        }

        Expression(Expression expression) {
            this.source = expression == null ? this : expression;
        }

        public final boolean isDeferred() {
            return !isImmediate();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            asString(sb);
            if (this.source != this) {
                sb.append(" /*= ");
                sb.append(this.source.toString());
                sb.append(" */");
            }
            return sb.toString();
        }

        public String asString() {
            StringBuilder sb = new StringBuilder();
            asString(sb);
            return sb.toString();
        }

        public Set<List<String>> getVariables() {
            return Collections.EMPTY_SET;
        }

        public Expression prepare(JexlContext jexlContext) {
            try {
                Interpreter interpreter = new Interpreter(UnifiedJEXL.this.jexl, jexlContext, !UnifiedJEXL.this.jexl.isLenient(), UnifiedJEXL.this.jexl.isSilent());
                if (jexlContext instanceof TemplateContext) {
                    interpreter.setFrame(((TemplateContext) jexlContext).getFrame());
                }
                return prepare(interpreter);
            } catch (JexlException e) {
                Exception exceptionCreateException = UnifiedJEXL.this.createException("prepare", this, e);
                if (UnifiedJEXL.this.jexl.isSilent()) {
                    UnifiedJEXL.this.jexl.logger.warn(exceptionCreateException.getMessage(), exceptionCreateException.getCause());
                    return null;
                }
                throw exceptionCreateException;
            }
        }

        public Object evaluate(JexlContext jexlContext) {
            try {
                Interpreter interpreter = new Interpreter(UnifiedJEXL.this.jexl, jexlContext, !UnifiedJEXL.this.jexl.isLenient(), UnifiedJEXL.this.jexl.isSilent());
                if (jexlContext instanceof TemplateContext) {
                    interpreter.setFrame(((TemplateContext) jexlContext).getFrame());
                }
                return evaluate(interpreter);
            } catch (JexlException e) {
                Exception exceptionCreateException = UnifiedJEXL.this.createException("prepare", this, e);
                if (UnifiedJEXL.this.jexl.isSilent()) {
                    UnifiedJEXL.this.jexl.logger.warn(exceptionCreateException.getMessage(), exceptionCreateException.getCause());
                    return null;
                }
                throw exceptionCreateException;
            }
        }

        public final Expression getSource() {
            return this.source;
        }
    }

    private class ConstantExpression extends Expression {
        private final Object value;

        ConstantExpression(Object obj, Expression expression) {
            super(expression);
            if (obj == null) {
                throw new NullPointerException("constant can not be null");
            }
            this.value = obj instanceof String ? StringParser.buildString((String) obj, false) : obj;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        ExpressionType getType() {
            return ExpressionType.CONSTANT;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public StringBuilder asString(StringBuilder sb) {
            Object obj = this.value;
            if (obj != null) {
                sb.append(obj.toString());
            }
            return sb;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Object evaluate(Interpreter interpreter) {
            return this.value;
        }
    }

    private abstract class JexlBasedExpression extends Expression {
        protected final CharSequence expr;
        protected final JexlNode node;

        protected JexlBasedExpression(CharSequence charSequence, JexlNode jexlNode, Expression expression) {
            super(expression);
            this.expr = charSequence;
            this.node = jexlNode;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public StringBuilder asString(StringBuilder sb) {
            sb.append(isImmediate() ? '$' : UnifiedJEXL.DEF_CHAR);
            sb.append("{");
            sb.append(this.expr);
            sb.append("}");
            return sb;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Object evaluate(Interpreter interpreter) {
            return interpreter.interpret(this.node);
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public Set<List<String>> getVariables() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            getVariables(linkedHashSet);
            return linkedHashSet;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected void getVariables(Set<List<String>> set) {
            UnifiedJEXL.this.jexl.getVariables(this.node, set, null);
        }
    }

    private class ImmediateExpression extends JexlBasedExpression {
        ImmediateExpression(CharSequence charSequence, JexlNode jexlNode, Expression expression) {
            super(charSequence, jexlNode, expression);
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        ExpressionType getType() {
            return ExpressionType.IMMEDIATE;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Expression prepare(Interpreter interpreter) {
            Object objEvaluate = evaluate(interpreter);
            if (objEvaluate != null) {
                return UnifiedJEXL.this.new ConstantExpression(objEvaluate, this.source);
            }
            return null;
        }
    }

    private class DeferredExpression extends JexlBasedExpression {
        @Override // org.apache.commons.jexl2.UnifiedJEXL.JexlBasedExpression, org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected void getVariables(Set<List<String>> set) {
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public boolean isImmediate() {
            return false;
        }

        DeferredExpression(CharSequence charSequence, JexlNode jexlNode, Expression expression) {
            super(charSequence, jexlNode, expression);
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        ExpressionType getType() {
            return ExpressionType.DEFERRED;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Expression prepare(Interpreter interpreter) {
            return UnifiedJEXL.this.new ImmediateExpression(this.expr, this.node, this.source);
        }
    }

    private class NestedExpression extends JexlBasedExpression {
        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public boolean isImmediate() {
            return false;
        }

        NestedExpression(CharSequence charSequence, JexlNode jexlNode, Expression expression) {
            super(charSequence, jexlNode, expression);
            if (this.source != this) {
                throw new IllegalArgumentException("Nested expression can not have a source");
            }
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.JexlBasedExpression, org.apache.commons.jexl2.UnifiedJEXL.Expression
        public StringBuilder asString(StringBuilder sb) {
            sb.append(this.expr);
            return sb;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        ExpressionType getType() {
            return ExpressionType.NESTED;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Expression prepare(Interpreter interpreter) {
            String string = interpreter.interpret(this.node).toString();
            return UnifiedJEXL.this.new ImmediateExpression(string, UnifiedJEXL.this.jexl.parse(string, UnifiedJEXL.this.jexl.isDebug() ? this.node.debugInfo() : null, null), this);
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.JexlBasedExpression, org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Object evaluate(Interpreter interpreter) {
            return prepare(interpreter).evaluate(interpreter);
        }
    }

    private class CompositeExpression extends Expression {
        protected final Expression[] exprs;
        private final int meta;

        CompositeExpression(int[] iArr, ArrayList<Expression> arrayList, Expression expression) {
            super(expression);
            this.exprs = (Expression[]) arrayList.toArray(new Expression[arrayList.size()]);
            this.meta = (iArr[ExpressionType.DEFERRED.index] > 0 ? 2 : 0) | (iArr[ExpressionType.IMMEDIATE.index] > 0 ? 1 : 0);
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public boolean isImmediate() {
            return (this.meta & 2) == 0;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        ExpressionType getType() {
            return ExpressionType.COMPOSITE;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public StringBuilder asString(StringBuilder sb) {
            for (Expression expression : this.exprs) {
                expression.asString(sb);
            }
            return sb;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        public Set<List<String>> getVariables() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Expression expression : this.exprs) {
                expression.getVariables(linkedHashSet);
            }
            return linkedHashSet;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Expression prepare(Interpreter interpreter) {
            if (this.source == this) {
                int length = this.exprs.length;
                ExpressionBuilder expressionBuilder = new ExpressionBuilder(length);
                boolean z = true;
                for (int i = 0; i < length; i++) {
                    Expression expression = this.exprs[i];
                    Expression expressionPrepare = expression.prepare(interpreter);
                    if (expressionPrepare != null) {
                        expressionBuilder.add(expressionPrepare);
                    }
                    z &= expression == expressionPrepare;
                }
                if (!z) {
                    return expressionBuilder.build(UnifiedJEXL.this, this);
                }
            }
            return this;
        }

        @Override // org.apache.commons.jexl2.UnifiedJEXL.Expression
        protected Object evaluate(Interpreter interpreter) {
            int length = this.exprs.length;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < length; i++) {
                Object objEvaluate = this.exprs[i].evaluate(interpreter);
                if (objEvaluate != null) {
                    sb.append(objEvaluate.toString());
                }
            }
            return sb.toString();
        }
    }

    public Expression parse(String str) {
        Expression expression;
        try {
            JexlEngine.SoftCache<String, Expression> softCache = this.cache;
            if (softCache == null) {
                return parseExpression(str, null);
            }
            synchronized (softCache) {
                expression = this.cache.get(str);
                if (expression == null) {
                    expression = parseExpression(str, null);
                    this.cache.put(str, expression);
                }
            }
            return expression;
        } catch (JexlException e) {
            Exception exception = new Exception("failed to parse '" + str + Constants.QUOTES, e);
            if (this.jexl.isSilent()) {
                this.jexl.logger.warn(exception.getMessage(), exception.getCause());
                return null;
            }
            throw exception;
        } catch (Exception e2) {
            if (this.jexl.isSilent()) {
                this.jexl.logger.warn(e2.getMessage(), e2.getCause());
                return null;
            }
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Exception createException(String str, Expression expression, java.lang.Exception exc) {
        String message;
        StringBuilder sb = new StringBuilder("failed to ");
        sb.append(str);
        if (expression != null) {
            sb.append(" '");
            sb.append(expression.toString());
            sb.append(Constants.QUOTES);
        }
        Throwable cause = exc.getCause();
        if (cause != null && (message = cause.getMessage()) != null) {
            sb.append(", ");
            sb.append(message);
        }
        return new Exception(sb.toString(), exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Expression parseExpression(String str, JexlEngine.Scope scope) {
        Expression expression;
        boolean z;
        ParseState parseState;
        ParseState parseState2;
        Expression deferredExpression;
        int length = str.length();
        ExpressionBuilder expressionBuilder = new ExpressionBuilder(0);
        StringBuilder sb = new StringBuilder(length);
        ParseState parseState3 = ParseState.CONST;
        int i = -1;
        int string = 0;
        int i2 = 0;
        boolean z2 = false;
        while (string < length) {
            char cCharAt = str.charAt(string);
            switch (AnonymousClass1.$SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState[parseState3.ordinal()]) {
                case 1:
                    z = false;
                    if (cCharAt != '$') {
                        if (cCharAt == '#') {
                            parseState3 = ParseState.DEFERRED0;
                            i = string;
                        } else if (cCharAt == '\\') {
                            parseState = ParseState.ESCAPE;
                        } else {
                            sb.append(cCharAt);
                        }
                        string++;
                    } else {
                        parseState = ParseState.IMMEDIATE0;
                    }
                    parseState3 = parseState;
                    string++;
                    break;
                case 2:
                    if (cCharAt == '{') {
                        parseState = ParseState.IMMEDIATE1;
                        if (sb.length() > 0) {
                            expressionBuilder.add(new ConstantExpression(sb.toString(), null));
                            z = false;
                            sb.delete(0, Integer.MAX_VALUE);
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                        sb.append('$');
                        sb.append(cCharAt);
                        parseState = ParseState.CONST;
                    }
                    parseState3 = parseState;
                    string++;
                    break;
                case 3:
                    if (cCharAt == '{') {
                        parseState2 = ParseState.DEFERRED1;
                        if (sb.length() > 0) {
                            expressionBuilder.add(new ConstantExpression(sb.toString(), null));
                            sb.delete(0, Integer.MAX_VALUE);
                        }
                    } else {
                        sb.append(DEF_CHAR);
                        sb.append(cCharAt);
                        parseState2 = ParseState.CONST;
                    }
                    parseState3 = parseState2;
                    z = false;
                    string++;
                    break;
                case 4:
                    if (cCharAt == '}') {
                        expressionBuilder.add(new ImmediateExpression(sb.toString(), this.jexl.parse(sb, null, scope), null));
                        sb.delete(0, Integer.MAX_VALUE);
                        parseState2 = ParseState.CONST;
                        parseState3 = parseState2;
                    } else {
                        sb.append(cCharAt);
                    }
                    z = false;
                    string++;
                    break;
                case 5:
                    if (cCharAt == '\"' || cCharAt == '\'') {
                        sb.append(cCharAt);
                        string = StringParser.readString(sb, str, string + 1, cCharAt);
                    } else if (cCharAt == '{') {
                        if (str.charAt(string - 1) == '$') {
                            i2++;
                            sb.deleteCharAt(sb.length() - 1);
                            z2 = true;
                        }
                    } else if (cCharAt != '}') {
                        sb.append(cCharAt);
                    } else if (i2 > 0) {
                        i2--;
                    } else {
                        if (z2) {
                            deferredExpression = new NestedExpression(str.substring(i, string + 1), this.jexl.parse(sb, null, scope), null);
                        } else {
                            deferredExpression = new DeferredExpression(sb.toString(), this.jexl.parse(sb, null, scope), null);
                        }
                        expressionBuilder.add(deferredExpression);
                        sb.delete(0, Integer.MAX_VALUE);
                        parseState3 = ParseState.CONST;
                        z2 = false;
                    }
                    z = false;
                    string++;
                    break;
                case 6:
                    if (cCharAt == '#') {
                        sb.append(DEF_CHAR);
                    } else if (cCharAt == '$') {
                        sb.append('$');
                    } else {
                        sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        sb.append(cCharAt);
                    }
                    parseState2 = ParseState.CONST;
                    parseState3 = parseState2;
                    z = false;
                    string++;
                    break;
                default:
                    throw new UnsupportedOperationException("unexpected expression type");
            }
        }
        if (parseState3 != ParseState.CONST) {
            throw new Exception("malformed expression: " + str, null);
        }
        if (sb.length() > 0) {
            expression = null;
            expressionBuilder.add(new ConstantExpression(sb.toString(), null));
        } else {
            expression = null;
        }
        return expressionBuilder.build(this, expression);
    }

    /* JADX INFO: renamed from: org.apache.commons.jexl2.UnifiedJEXL$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState;

        static {
            int[] iArr = new int[ParseState.values().length];
            $SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState = iArr;
            try {
                iArr[ParseState.CONST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState[ParseState.IMMEDIATE0.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState[ParseState.DEFERRED0.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState[ParseState.IMMEDIATE1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState[ParseState.DEFERRED1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$commons$jexl2$UnifiedJEXL$ParseState[ParseState.ESCAPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static final class TemplateBlock {
        private final String body;
        private final BlockType type;

        TemplateBlock(BlockType blockType, String str) {
            this.type = blockType;
            this.body = str;
        }

        public String toString() {
            return this.body;
        }
    }

    public final class Template {
        private final Expression[] exprs;
        private final String prefix;
        private final ASTJexlScript script;
        private final TemplateBlock[] source;

        public Template(String str, Reader reader, String... strArr) {
            if (str == null) {
                throw new NullPointerException("null prefix");
            }
            if (Constants.DOLLAR.equals(str) || "${".equals(str) || "#".equals(str) || "#{".equals(str)) {
                throw new IllegalArgumentException(str + ": is not a valid directive pattern");
            }
            if (reader == null) {
                throw new NullPointerException("null input");
            }
            JexlEngine.Scope scope = new JexlEngine.Scope(strArr);
            this.prefix = str;
            List<TemplateBlock> template = UnifiedJEXL.this.readTemplate(str, reader);
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int i = 0;
            int i2 = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < template.size(); i4++) {
                TemplateBlock templateBlock = template.get(i4);
                if (templateBlock.type != BlockType.VERBATIM) {
                    i2 = i2 < 0 ? i4 : i2;
                    sb.append(templateBlock.body);
                } else {
                    sb.append("jexl:print(");
                    sb.append(i3);
                    sb.append(");");
                    i3++;
                }
            }
            ASTJexlScript aSTJexlScript = UnifiedJEXL.this.getEngine().parse(sb.toString(), null, scope);
            this.script = aSTJexlScript;
            JexlEngine.Scope scope2 = aSTJexlScript.getScope();
            while (i < template.size()) {
                TemplateBlock templateBlock2 = template.get(i);
                if (templateBlock2.type == BlockType.VERBATIM) {
                    arrayList.add(UnifiedJEXL.this.parseExpression(templateBlock2.body, i > i2 ? scope2 : null));
                }
                i++;
            }
            this.source = (TemplateBlock[]) template.toArray(new TemplateBlock[template.size()]);
            this.exprs = (Expression[]) arrayList.toArray(new Expression[arrayList.size()]);
        }

        private Template(String str, TemplateBlock[] templateBlockArr, ASTJexlScript aSTJexlScript, Expression[] expressionArr) {
            this.prefix = str;
            this.source = templateBlockArr;
            this.script = aSTJexlScript;
            this.exprs = expressionArr;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (TemplateBlock templateBlock : this.source) {
                if (templateBlock.type == BlockType.DIRECTIVE) {
                    sb.append(this.prefix);
                }
                sb.append(templateBlock.toString());
                sb.append('\n');
            }
            return sb.toString();
        }

        public String asString() {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            int i2 = 0;
            while (true) {
                TemplateBlock[] templateBlockArr = this.source;
                if (i < templateBlockArr.length) {
                    if (templateBlockArr[i].type == BlockType.DIRECTIVE) {
                        sb.append(this.prefix);
                    } else {
                        this.exprs[i2].asString(sb);
                        i2++;
                    }
                    i++;
                } else {
                    return sb.toString();
                }
            }
        }

        public Template prepare(JexlContext jexlContext) {
            TemplateContext templateContext = UnifiedJEXL.this.new TemplateContext(jexlContext, this.script.createFrame(null), this.exprs, null);
            Expression[] expressionArr = new Expression[this.exprs.length];
            int i = 0;
            while (true) {
                Expression[] expressionArr2 = this.exprs;
                if (i < expressionArr2.length) {
                    expressionArr[i] = expressionArr2[i].prepare(templateContext);
                    i++;
                } else {
                    return UnifiedJEXL.this.new Template(this.prefix, this.source, this.script, expressionArr);
                }
            }
        }

        public void evaluate(JexlContext jexlContext, Writer writer) {
            evaluate(jexlContext, writer, null);
        }

        public void evaluate(JexlContext jexlContext, Writer writer, Object... objArr) {
            JexlEngine.Frame frameCreateFrame = this.script.createFrame(objArr);
            Interpreter interpreterCreateInterpreter = UnifiedJEXL.this.jexl.createInterpreter(UnifiedJEXL.this.new TemplateContext(jexlContext, frameCreateFrame, this.exprs, writer), !UnifiedJEXL.this.jexl.isLenient(), false);
            interpreterCreateInterpreter.setFrame(frameCreateFrame);
            interpreterCreateInterpreter.interpret(this.script);
        }
    }

    public final class TemplateContext implements JexlContext, NamespaceResolver {
        private final Expression[] exprs;
        private final JexlEngine.Frame frame;
        private final JexlContext wrap;
        private final Writer writer;

        protected TemplateContext(JexlContext jexlContext, JexlEngine.Frame frame, Expression[] expressionArr, Writer writer) {
            this.wrap = jexlContext;
            this.frame = frame;
            this.exprs = expressionArr;
            this.writer = writer;
        }

        public JexlEngine.Frame getFrame() {
            return this.frame;
        }

        @Override // org.apache.commons.jexl2.JexlContext
        public Object get(String str) {
            if ("$jexl".equals(str)) {
                return this.writer;
            }
            return this.wrap.get(str);
        }

        @Override // org.apache.commons.jexl2.JexlContext
        public void set(String str, Object obj) {
            this.wrap.set(str, obj);
        }

        @Override // org.apache.commons.jexl2.JexlContext
        public boolean has(String str) {
            return this.wrap.has(str);
        }

        @Override // org.apache.commons.jexl2.NamespaceResolver
        public Object resolveNamespace(String str) {
            if ("jexl".equals(str)) {
                return this;
            }
            JexlContext jexlContext = this.wrap;
            if (jexlContext instanceof NamespaceResolver) {
                return ((NamespaceResolver) jexlContext).resolveNamespace(str);
            }
            return null;
        }

        public void include(Template template, Object... objArr) {
            template.evaluate(this.wrap, this.writer, objArr);
        }

        public void print(int i) {
            if (i >= 0) {
                Expression[] expressionArr = this.exprs;
                if (i >= expressionArr.length) {
                    return;
                }
                Expression expressionPrepare = expressionArr[i];
                if (expressionPrepare.isDeferred()) {
                    expressionPrepare = expressionPrepare.prepare(this.wrap);
                }
                if (expressionPrepare instanceof CompositeExpression) {
                    printComposite((CompositeExpression) expressionPrepare);
                } else {
                    doPrint(expressionPrepare.evaluate(this));
                }
            }
        }

        protected void printComposite(CompositeExpression compositeExpression) {
            for (Expression expression : compositeExpression.exprs) {
                doPrint(expression.evaluate(this));
            }
        }

        private void doPrint(Object obj) {
            try {
                if (obj instanceof CharSequence) {
                    this.writer.write(obj.toString());
                    return;
                }
                if (obj != null) {
                    Object[] objArr = {obj};
                    JexlMethod method = UnifiedJEXL.this.getEngine().getUberspect().getMethod(this.writer, "print", objArr, null);
                    if (method != null) {
                        method.invoke(this.writer, objArr);
                    } else {
                        this.writer.write(obj.toString());
                    }
                }
            } catch (IOException e) {
                throw UnifiedJEXL.this.createException("call print", null, e);
            } catch (java.lang.Exception e2) {
                throw UnifiedJEXL.this.createException("invoke print", null, e2);
            }
        }
    }

    protected int startsWith(CharSequence charSequence, CharSequence charSequence2) {
        int i = 0;
        while (Character.isSpaceChar(charSequence.charAt(i))) {
            i++;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, charSequence.length());
        if (charSequence2.length() > charSequenceSubSequence.length() || !charSequenceSubSequence.subSequence(0, charSequence2.length()).equals(charSequence2)) {
            return -1;
        }
        return i + charSequence2.length();
    }

    protected List<TemplateBlock> readTemplate(String str, Reader reader) {
        BufferedReader bufferedReader;
        try {
            str.length();
            ArrayList arrayList = new ArrayList();
            if (reader instanceof BufferedReader) {
                bufferedReader = (BufferedReader) reader;
            } else {
                bufferedReader = new BufferedReader(reader);
            }
            StringBuilder sb = new StringBuilder();
            BlockType blockType = null;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    arrayList.add(new TemplateBlock(blockType, sb.toString()));
                    return arrayList;
                }
                if (blockType == null) {
                    int iStartsWith = startsWith(line, str);
                    if (iStartsWith >= 0) {
                        BlockType blockType2 = BlockType.DIRECTIVE;
                        sb.append(line.subSequence(iStartsWith, line.length()));
                        blockType = blockType2;
                    } else {
                        blockType = BlockType.VERBATIM;
                        sb.append(line.subSequence(0, line.length()));
                        sb.append('\n');
                    }
                } else if (blockType == BlockType.DIRECTIVE) {
                    int iStartsWith2 = startsWith(line, str);
                    if (iStartsWith2 < 0) {
                        TemplateBlock templateBlock = new TemplateBlock(BlockType.DIRECTIVE, sb.toString());
                        sb.delete(0, Integer.MAX_VALUE);
                        arrayList.add(templateBlock);
                        blockType = BlockType.VERBATIM;
                        sb.append(line.subSequence(0, line.length()));
                    } else {
                        sb.append(line.subSequence(iStartsWith2, line.length()));
                    }
                } else if (blockType == BlockType.VERBATIM) {
                    int iStartsWith3 = startsWith(line, str);
                    if (iStartsWith3 >= 0) {
                        sb.append('\n');
                        TemplateBlock templateBlock2 = new TemplateBlock(BlockType.VERBATIM, sb.toString());
                        sb.delete(0, Integer.MAX_VALUE);
                        arrayList.add(templateBlock2);
                        blockType = BlockType.DIRECTIVE;
                        sb.append(line.subSequence(iStartsWith3, line.length()));
                    } else {
                        sb.append(line.subSequence(0, line.length()));
                    }
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public Template createTemplate(String str, Reader reader, String... strArr) {
        return new Template(str, reader, strArr);
    }

    public Template createTemplate(String str, String... strArr) {
        return new Template("$$", new StringReader(str), strArr);
    }

    public Template createTemplate(String str) {
        return new Template("$$", new StringReader(str), null);
    }
}
