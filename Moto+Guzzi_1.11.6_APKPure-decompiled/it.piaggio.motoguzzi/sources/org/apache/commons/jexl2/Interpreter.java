package org.apache.commons.jexl2;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.apache.commons.jexl2.introspection.JexlMethod;
import org.apache.commons.jexl2.introspection.JexlPropertyGet;
import org.apache.commons.jexl2.introspection.JexlPropertySet;
import org.apache.commons.jexl2.introspection.Uberspect;
import org.apache.commons.jexl2.parser.ASTAdditiveNode;
import org.apache.commons.jexl2.parser.ASTAdditiveOperator;
import org.apache.commons.jexl2.parser.ASTAmbiguous;
import org.apache.commons.jexl2.parser.ASTAndNode;
import org.apache.commons.jexl2.parser.ASTArrayAccess;
import org.apache.commons.jexl2.parser.ASTArrayLiteral;
import org.apache.commons.jexl2.parser.ASTAssignment;
import org.apache.commons.jexl2.parser.ASTBitwiseAndNode;
import org.apache.commons.jexl2.parser.ASTBitwiseComplNode;
import org.apache.commons.jexl2.parser.ASTBitwiseOrNode;
import org.apache.commons.jexl2.parser.ASTBitwiseXorNode;
import org.apache.commons.jexl2.parser.ASTBlock;
import org.apache.commons.jexl2.parser.ASTConstructorNode;
import org.apache.commons.jexl2.parser.ASTDivNode;
import org.apache.commons.jexl2.parser.ASTEQNode;
import org.apache.commons.jexl2.parser.ASTERNode;
import org.apache.commons.jexl2.parser.ASTEmptyFunction;
import org.apache.commons.jexl2.parser.ASTFalseNode;
import org.apache.commons.jexl2.parser.ASTFloatLiteral;
import org.apache.commons.jexl2.parser.ASTForeachStatement;
import org.apache.commons.jexl2.parser.ASTFunctionNode;
import org.apache.commons.jexl2.parser.ASTGENode;
import org.apache.commons.jexl2.parser.ASTGTNode;
import org.apache.commons.jexl2.parser.ASTIdentifier;
import org.apache.commons.jexl2.parser.ASTIfStatement;
import org.apache.commons.jexl2.parser.ASTIntegerLiteral;
import org.apache.commons.jexl2.parser.ASTJexlScript;
import org.apache.commons.jexl2.parser.ASTLENode;
import org.apache.commons.jexl2.parser.ASTLTNode;
import org.apache.commons.jexl2.parser.ASTMapEntry;
import org.apache.commons.jexl2.parser.ASTMapLiteral;
import org.apache.commons.jexl2.parser.ASTMethodNode;
import org.apache.commons.jexl2.parser.ASTModNode;
import org.apache.commons.jexl2.parser.ASTMulNode;
import org.apache.commons.jexl2.parser.ASTNENode;
import org.apache.commons.jexl2.parser.ASTNRNode;
import org.apache.commons.jexl2.parser.ASTNotNode;
import org.apache.commons.jexl2.parser.ASTNullLiteral;
import org.apache.commons.jexl2.parser.ASTNumberLiteral;
import org.apache.commons.jexl2.parser.ASTOrNode;
import org.apache.commons.jexl2.parser.ASTReference;
import org.apache.commons.jexl2.parser.ASTReferenceExpression;
import org.apache.commons.jexl2.parser.ASTReturnStatement;
import org.apache.commons.jexl2.parser.ASTSizeFunction;
import org.apache.commons.jexl2.parser.ASTSizeMethod;
import org.apache.commons.jexl2.parser.ASTStringLiteral;
import org.apache.commons.jexl2.parser.ASTTernaryNode;
import org.apache.commons.jexl2.parser.ASTTrueNode;
import org.apache.commons.jexl2.parser.ASTUnaryMinusNode;
import org.apache.commons.jexl2.parser.ASTVar;
import org.apache.commons.jexl2.parser.ASTWhileStatement;
import org.apache.commons.jexl2.parser.JexlNode;
import org.apache.commons.jexl2.parser.ParserVisitor;
import org.apache.commons.jexl2.parser.SimpleNode;
import org.apache.commons.logging.Log;

/* JADX INFO: loaded from: classes5.dex */
public class Interpreter implements ParserVisitor {
    protected static final Object[] EMPTY_PARAMS = new Object[0];
    protected final JexlArithmetic arithmetic;
    protected final boolean cache;
    private volatile boolean cancelled;
    protected final JexlContext context;
    protected final Map<String, Object> functions;
    protected Map<String, Object> functors;
    protected final Log logger;
    private String[] parameters;
    protected Object[] registers;
    protected boolean silent;
    protected boolean strict;
    protected final Uberspect uberspect;

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTNullLiteral aSTNullLiteral, Object obj) {
        return null;
    }

    @Deprecated
    public Interpreter(JexlEngine jexlEngine, JexlContext jexlContext) {
        this(jexlEngine, jexlContext, !jexlEngine.isLenient(), jexlEngine.isSilent());
    }

    public Interpreter(JexlEngine jexlEngine, JexlContext jexlContext, boolean z, boolean z2) {
        this.registers = null;
        this.parameters = null;
        this.cancelled = false;
        this.logger = jexlEngine.logger;
        this.uberspect = jexlEngine.uberspect;
        this.arithmetic = jexlEngine.arithmetic;
        this.functions = jexlEngine.functions;
        this.strict = z;
        this.silent = z2;
        this.cache = jexlEngine.cache != null;
        this.context = jexlContext == null ? JexlEngine.EMPTY_CONTEXT : jexlContext;
        this.functors = null;
    }

    protected Interpreter(Interpreter interpreter) {
        this.registers = null;
        this.parameters = null;
        this.cancelled = false;
        this.logger = interpreter.logger;
        this.uberspect = interpreter.uberspect;
        this.arithmetic = interpreter.arithmetic;
        this.functions = interpreter.functions;
        this.strict = interpreter.strict;
        this.silent = interpreter.silent;
        this.cache = interpreter.cache;
        this.context = interpreter.context;
        this.functors = interpreter.functors;
    }

    @Deprecated
    public void setStrict(boolean z) {
        this.strict = z;
    }

    @Deprecated
    public void setSilent(boolean z) {
        this.silent = z;
    }

    public boolean isStrict() {
        return this.strict;
    }

    public boolean isSilent() {
        return this.silent;
    }

    public Object interpret(JexlNode jexlNode) {
        Object value;
        try {
            try {
                value = jexlNode.jjtAccept(this, null);
            } catch (JexlException.Return e) {
                value = e.getValue();
            } catch (JexlException e2) {
                if (this.silent) {
                    this.logger.warn(e2.getMessage(), e2.getCause());
                    this.functors = null;
                    this.parameters = null;
                    this.registers = null;
                    return null;
                }
                throw e2;
            }
            this.functors = null;
            this.parameters = null;
            this.registers = null;
            return value;
        } catch (Throwable th) {
            this.functors = null;
            this.parameters = null;
            this.registers = null;
            throw th;
        }
    }

    protected JexlContext getContext() {
        return this.context;
    }

    protected Uberspect getUberspect() {
        return this.uberspect;
    }

    @Deprecated
    protected void setRegisters(Object... objArr) {
        if (objArr != null) {
            int length = objArr.length;
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = "#" + i;
            }
            this.parameters = strArr;
        }
        this.registers = objArr;
    }

    protected void setFrame(JexlEngine.Frame frame) {
        if (frame != null) {
            this.parameters = frame.getParameters();
            this.registers = frame.getRegisters();
        } else {
            this.parameters = null;
            this.registers = null;
        }
    }

    protected JexlNode findNullOperand(RuntimeException runtimeException, JexlNode jexlNode, Object obj, Object obj2) {
        if ((runtimeException instanceof ArithmeticException) && JexlException.NULL_OPERAND == runtimeException.getMessage()) {
            if (obj == null) {
                return jexlNode.jjtGetChild(0);
            }
            if (obj2 == null) {
                return jexlNode.jjtGetChild(1);
            }
        }
        return jexlNode;
    }

    protected Object unknownVariable(JexlException jexlException) {
        if (this.strict) {
            throw jexlException;
        }
        if (this.silent) {
            return null;
        }
        this.logger.warn(jexlException.getMessage());
        return null;
    }

    protected Object invocationFailed(JexlException jexlException) {
        if (this.strict || (jexlException instanceof JexlException.Return)) {
            throw jexlException;
        }
        if (this.silent) {
            return null;
        }
        this.logger.warn(jexlException.getMessage(), jexlException.getCause());
        return null;
    }

    protected boolean isCancelled() {
        if (this.cancelled | Thread.interrupted()) {
            this.cancelled = true;
        }
        return this.cancelled;
    }

    protected Object resolveNamespace(String str, JexlNode jexlNode) {
        Object objResolveNamespace;
        Object[] objArr;
        JexlMethod constructorMethod;
        Map<String, Object> map = this.functors;
        if (map != null) {
            objResolveNamespace = map.get(str);
            if (objResolveNamespace != null) {
                return objResolveNamespace;
            }
        } else {
            objResolveNamespace = null;
        }
        JexlContext jexlContext = this.context;
        if (jexlContext instanceof NamespaceResolver) {
            objResolveNamespace = ((NamespaceResolver) jexlContext).resolveNamespace(str);
        }
        if (objResolveNamespace == null) {
            objResolveNamespace = this.functions.get(str);
            if (str != null && objResolveNamespace == null) {
                throw new JexlException(jexlNode, "no such function namespace " + str);
            }
        }
        if (!(objResolveNamespace instanceof Class) || (constructorMethod = this.uberspect.getConstructorMethod(objResolveNamespace, (objArr = new Object[]{this.context}), jexlNode)) == null) {
            return objResolveNamespace;
        }
        try {
            Object objInvoke = constructorMethod.invoke(objResolveNamespace, objArr);
            if (this.functors == null) {
                this.functors = new HashMap();
            }
            this.functors.put(str, objInvoke);
            return objInvoke;
        } catch (Exception e) {
            throw new JexlException(jexlNode, "unable to instantiate namespace " + str, (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTAdditiveNode aSTAdditiveNode, Object obj) {
        Object objJjtAccept = aSTAdditiveNode.jjtGetChild(0).jjtAccept(this, obj);
        int iJjtGetNumChildren = aSTAdditiveNode.jjtGetNumChildren();
        for (int i = 2; i < iJjtGetNumChildren; i += 2) {
            Object objJjtAccept2 = aSTAdditiveNode.jjtGetChild(i).jjtAccept(this, obj);
            try {
                JexlNode jexlNodeJjtGetChild = aSTAdditiveNode.jjtGetChild(i - 1);
                if (jexlNodeJjtGetChild instanceof ASTAdditiveOperator) {
                    String str = jexlNodeJjtGetChild.image;
                    if ("+".equals(str)) {
                        objJjtAccept = this.arithmetic.add(objJjtAccept, objJjtAccept2);
                    } else if ("-".equals(str)) {
                        objJjtAccept = this.arithmetic.subtract(objJjtAccept, objJjtAccept2);
                    } else {
                        throw new UnsupportedOperationException("unknown operator " + str);
                    }
                } else {
                    throw new IllegalArgumentException("unknown operator " + jexlNodeJjtGetChild);
                }
            } catch (ArithmeticException e) {
                throw new JexlException(findNullOperand(e, aSTAdditiveNode, objJjtAccept, objJjtAccept2), "+/- error", (Throwable) e);
            }
        }
        return objJjtAccept;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTAdditiveOperator aSTAdditiveOperator, Object obj) {
        throw new UnsupportedOperationException("Shoud not be called.");
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTAndNode aSTAndNode, Object obj) {
        try {
            if (!this.arithmetic.toBoolean(aSTAndNode.jjtGetChild(0).jjtAccept(this, obj))) {
                return Boolean.FALSE;
            }
            try {
                if (!this.arithmetic.toBoolean(aSTAndNode.jjtGetChild(1).jjtAccept(this, obj))) {
                    return Boolean.FALSE;
                }
                return Boolean.TRUE;
            } catch (ArithmeticException e) {
                throw new JexlException(aSTAndNode.jjtGetChild(1), "boolean coercion error", (Throwable) e);
            }
        } catch (RuntimeException e2) {
            throw new JexlException(aSTAndNode.jjtGetChild(0), "boolean coercion error", (Throwable) e2);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTArrayAccess aSTArrayAccess, Object obj) {
        Object objJjtAccept = aSTArrayAccess.jjtGetChild(0).jjtAccept(this, obj);
        int iJjtGetNumChildren = aSTArrayAccess.jjtGetNumChildren();
        for (int i = 1; i < iJjtGetNumChildren; i++) {
            JexlNode jexlNodeJjtGetChild = aSTArrayAccess.jjtGetChild(i);
            if (jexlNodeJjtGetChild instanceof JexlNode.Literal) {
                objJjtAccept = jexlNodeJjtGetChild.jjtAccept(this, objJjtAccept);
            } else {
                objJjtAccept = getAttribute(objJjtAccept, jexlNodeJjtGetChild.jjtAccept(this, null), jexlNodeJjtGetChild);
            }
        }
        return objJjtAccept;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTArrayLiteral aSTArrayLiteral, Object obj) {
        Object literal = aSTArrayLiteral.getLiteral();
        if (literal != null) {
            return literal;
        }
        int iJjtGetNumChildren = aSTArrayLiteral.jjtGetNumChildren();
        Object[] objArr = new Object[iJjtGetNumChildren];
        for (int i = 0; i < iJjtGetNumChildren; i++) {
            objArr[i] = aSTArrayLiteral.jjtGetChild(i).jjtAccept(this, obj);
        }
        Object objNarrowArrayType = this.arithmetic.narrowArrayType(objArr);
        aSTArrayLiteral.setLiteral(objNarrowArrayType);
        return objNarrowArrayType;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x0114  */
    /* JADX WARN: Code duplicated, block: B:75:0x011c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0122  */
    /* JADX WARN: Code duplicated, block: B:79:0x013b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x0146  */
    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTAssignment aSTAssignment, Object obj) {
        int register;
        Object objJjtAccept;
        ASTArrayAccess aSTArrayAccess;
        Object objJjtAccept2;
        Object attribute;
        int i;
        String str;
        boolean z = false;
        JexlNode jexlNodeJjtGetChild = aSTAssignment.jjtGetChild(0);
        if (jexlNodeJjtGetChild instanceof ASTIdentifier) {
            register = ((ASTIdentifier) jexlNodeJjtGetChild).getRegister();
            if (register < 0) {
                throw new JexlException(jexlNodeJjtGetChild, "unknown variable " + jexlNodeJjtGetChild.image);
            }
        } else {
            if (!(jexlNodeJjtGetChild instanceof ASTReference)) {
                throw new JexlException(jexlNodeJjtGetChild, "illegal assignment form 0");
            }
            register = -1;
        }
        Object objJjtAccept3 = aSTAssignment.jjtGetChild(1).jjtAccept(this, obj);
        Object objJjtAccept4 = register >= 0 ? this.registers[register] : null;
        int iJjtGetNumChildren = jexlNodeJjtGetChild.jjtGetNumChildren() - 1;
        boolean z2 = iJjtGetNumChildren < 0 && register >= 0;
        int i2 = 0;
        boolean z3 = true;
        boolean z4 = true;
        JexlNode jexlNodeJjtGetChild2 = null;
        StringBuilder sb = null;
        for (int i3 = register >= 0 ? 1 : 0; i3 < iJjtGetNumChildren; i3++) {
            jexlNodeJjtGetChild2 = jexlNodeJjtGetChild.jjtGetChild(i3);
            objJjtAccept4 = jexlNodeJjtGetChild2.jjtAccept(this, objJjtAccept4);
            if (objJjtAccept4 == null) {
                z3 &= (jexlNodeJjtGetChild2 instanceof ASTIdentifier) || ((jexlNodeJjtGetChild2 instanceof ASTNumberLiteral) && ((ASTNumberLiteral) jexlNodeJjtGetChild2).isInteger());
                if (z3) {
                    if (i2 == 0) {
                        sb = new StringBuilder(jexlNodeJjtGetChild.jjtGetChild(0).image);
                        i2 = 1;
                    }
                    while (i2 <= i3) {
                        sb.append('.');
                        sb.append(jexlNodeJjtGetChild.jjtGetChild(i2).image);
                        i2++;
                    }
                    Object obj2 = this.context.get(sb.toString());
                    if (obj2 != null) {
                        z3 = false;
                    }
                    objJjtAccept4 = obj2;
                } else {
                    throw new JexlException(jexlNodeJjtGetChild2, "illegal assignment form");
                }
            }
        }
        JexlNode jexlNodeJjtGetChild3 = z2 ? null : jexlNodeJjtGetChild.jjtGetChild(iJjtGetNumChildren);
        if (jexlNodeJjtGetChild3 instanceof ASTIdentifier) {
            ASTIdentifier aSTIdentifier = (ASTIdentifier) jexlNodeJjtGetChild3;
            int register2 = aSTIdentifier.getRegister();
            if (register2 >= 0) {
                str = null;
            } else {
                str = aSTIdentifier.image;
                z = true;
                z4 = z2;
            }
            objJjtAccept = str;
            register = register2;
            z2 = z4;
        } else if (jexlNodeJjtGetChild3 instanceof ASTNumberLiteral) {
            ASTNumberLiteral aSTNumberLiteral = (ASTNumberLiteral) jexlNodeJjtGetChild3;
            if (aSTNumberLiteral.isInteger()) {
                objJjtAccept = aSTNumberLiteral.getLiteral();
                z = true;
            } else {
                if (jexlNodeJjtGetChild3 instanceof ASTArrayAccess) {
                    aSTArrayAccess = (ASTArrayAccess) jexlNodeJjtGetChild3;
                    objJjtAccept2 = aSTArrayAccess.jjtGetChild(0).jjtAccept(this, objJjtAccept4);
                    if (objJjtAccept2 != null) {
                        throw new JexlException(jexlNodeJjtGetChild3, "array element is null");
                    }
                    iJjtGetNumChildren = aSTArrayAccess.jjtGetNumChildren() - 1;
                    jexlNodeJjtGetChild2 = jexlNodeJjtGetChild3;
                    attribute = objJjtAccept2;
                    for (i = 1; i < iJjtGetNumChildren; i++) {
                        jexlNodeJjtGetChild2 = aSTArrayAccess.jjtGetChild(i);
                        if (jexlNodeJjtGetChild2 instanceof JexlNode.Literal) {
                            attribute = jexlNodeJjtGetChild2.jjtAccept(this, attribute);
                        } else {
                            attribute = getAttribute(attribute, jexlNodeJjtGetChild2.jjtAccept(this, null), jexlNodeJjtGetChild2);
                        }
                    }
                    objJjtAccept = aSTArrayAccess.jjtGetChild(iJjtGetNumChildren).jjtAccept(this, null);
                    objJjtAccept4 = attribute;
                } else {
                    if (z2) {
                        throw new JexlException(jexlNodeJjtGetChild2, "illegal assignment form");
                    }
                    objJjtAccept = null;
                }
                z = false;
            }
        } else {
            if (jexlNodeJjtGetChild3 instanceof ASTArrayAccess) {
                aSTArrayAccess = (ASTArrayAccess) jexlNodeJjtGetChild3;
                objJjtAccept2 = aSTArrayAccess.jjtGetChild(0).jjtAccept(this, objJjtAccept4);
                if (objJjtAccept2 != null) {
                    throw new JexlException(jexlNodeJjtGetChild3, "array element is null");
                }
                iJjtGetNumChildren = aSTArrayAccess.jjtGetNumChildren() - 1;
                jexlNodeJjtGetChild2 = jexlNodeJjtGetChild3;
                attribute = objJjtAccept2;
                while (i < iJjtGetNumChildren) {
                    jexlNodeJjtGetChild2 = aSTArrayAccess.jjtGetChild(i);
                    if (jexlNodeJjtGetChild2 instanceof JexlNode.Literal) {
                        attribute = jexlNodeJjtGetChild2.jjtAccept(this, attribute);
                    } else {
                        attribute = getAttribute(attribute, jexlNodeJjtGetChild2.jjtAccept(this, null), jexlNodeJjtGetChild2);
                    }
                }
                objJjtAccept = aSTArrayAccess.jjtGetChild(iJjtGetNumChildren).jjtAccept(this, null);
                objJjtAccept4 = attribute;
            } else {
                if (z2) {
                    throw new JexlException(jexlNodeJjtGetChild2, "illegal assignment form");
                }
                objJjtAccept = null;
            }
            z = false;
        }
        if (z2) {
            this.registers[register] = objJjtAccept3;
            return objJjtAccept3;
        }
        if (!z || !z3 || objJjtAccept4 != null) {
            if (objJjtAccept == null) {
                throw new JexlException(jexlNodeJjtGetChild3, "property is null");
            }
            if (objJjtAccept4 == null) {
                throw new JexlException(jexlNodeJjtGetChild2, "bean is null");
            }
            setAttribute(objJjtAccept4, objJjtAccept, objJjtAccept3, jexlNodeJjtGetChild3);
            return objJjtAccept3;
        }
        if (sb != null) {
            if (iJjtGetNumChildren > 0) {
                sb.append('.');
            }
            sb.append(objJjtAccept);
            objJjtAccept = sb.toString();
        }
        try {
            this.context.set(String.valueOf(objJjtAccept), objJjtAccept3);
            return objJjtAccept3;
        } catch (UnsupportedOperationException e) {
            throw new JexlException((JexlNode) aSTAssignment, "context is readonly", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTBitwiseAndNode aSTBitwiseAndNode, Object obj) {
        try {
            return this.arithmetic.bitwiseAnd(aSTBitwiseAndNode.jjtGetChild(0).jjtAccept(this, obj), aSTBitwiseAndNode.jjtGetChild(1).jjtAccept(this, obj));
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTBitwiseAndNode, "& error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTBitwiseComplNode aSTBitwiseComplNode, Object obj) {
        try {
            return this.arithmetic.bitwiseComplement(aSTBitwiseComplNode.jjtGetChild(0).jjtAccept(this, obj));
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTBitwiseComplNode, "~ error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTBitwiseOrNode aSTBitwiseOrNode, Object obj) {
        try {
            return this.arithmetic.bitwiseOr(aSTBitwiseOrNode.jjtGetChild(0).jjtAccept(this, obj), aSTBitwiseOrNode.jjtGetChild(1).jjtAccept(this, obj));
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTBitwiseOrNode, "| error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTBitwiseXorNode aSTBitwiseXorNode, Object obj) {
        try {
            return this.arithmetic.bitwiseXor(aSTBitwiseXorNode.jjtGetChild(0).jjtAccept(this, obj), aSTBitwiseXorNode.jjtGetChild(1).jjtAccept(this, obj));
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTBitwiseXorNode, "^ error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTBlock aSTBlock, Object obj) {
        int iJjtGetNumChildren = aSTBlock.jjtGetNumChildren();
        Object objJjtAccept = null;
        for (int i = 0; i < iJjtGetNumChildren; i++) {
            objJjtAccept = aSTBlock.jjtGetChild(i).jjtAccept(this, obj);
        }
        return objJjtAccept;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTDivNode aSTDivNode, Object obj) {
        Object objJjtAccept = aSTDivNode.jjtGetChild(0).jjtAccept(this, obj);
        Object objJjtAccept2 = aSTDivNode.jjtGetChild(1).jjtAccept(this, obj);
        try {
            return this.arithmetic.divide(objJjtAccept, objJjtAccept2);
        } catch (ArithmeticException e) {
            if (!this.strict) {
                return new Double(0.0d);
            }
            throw new JexlException(findNullOperand(e, aSTDivNode, objJjtAccept, objJjtAccept2), "divide error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTEmptyFunction aSTEmptyFunction, Object obj) {
        Object objJjtAccept = aSTEmptyFunction.jjtGetChild(0).jjtAccept(this, obj);
        if (objJjtAccept == null) {
            return Boolean.TRUE;
        }
        if ((objJjtAccept instanceof String) && "".equals(objJjtAccept)) {
            return Boolean.TRUE;
        }
        if (objJjtAccept.getClass().isArray() && ((Object[]) objJjtAccept).length == 0) {
            return Boolean.TRUE;
        }
        if (objJjtAccept instanceof Collection) {
            return ((Collection) objJjtAccept).isEmpty() ? Boolean.TRUE : Boolean.FALSE;
        }
        if (objJjtAccept instanceof Map) {
            return ((Map) objJjtAccept).isEmpty() ? Boolean.TRUE : Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTEQNode aSTEQNode, Object obj) {
        try {
            return this.arithmetic.equals(aSTEQNode.jjtGetChild(0).jjtAccept(this, obj), aSTEQNode.jjtGetChild(1).jjtAccept(this, obj)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTEQNode, "== error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTFalseNode aSTFalseNode, Object obj) {
        return Boolean.FALSE;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTForeachStatement aSTForeachStatement, Object obj) {
        ASTIdentifier aSTIdentifier = (ASTIdentifier) ((ASTReference) aSTForeachStatement.jjtGetChild(0)).jjtGetChild(0);
        int register = aSTIdentifier.getRegister();
        Object objJjtAccept = aSTForeachStatement.jjtGetChild(1).jjtAccept(this, obj);
        Object objJjtAccept2 = null;
        if (objJjtAccept != null && aSTForeachStatement.jjtGetNumChildren() >= 3) {
            JexlNode jexlNodeJjtGetChild = aSTForeachStatement.jjtGetChild(2);
            Iterator<?> iterator = this.uberspect.getIterator(objJjtAccept, aSTForeachStatement);
            if (iterator != null) {
                while (iterator.hasNext()) {
                    if (isCancelled()) {
                        throw new JexlException.Cancel(aSTForeachStatement);
                    }
                    Object next = iterator.next();
                    if (register < 0) {
                        this.context.set(aSTIdentifier.image, next);
                    } else {
                        this.registers[register] = next;
                    }
                    objJjtAccept2 = jexlNodeJjtGetChild.jjtAccept(this, obj);
                }
            }
        }
        return objJjtAccept2;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTGENode aSTGENode, Object obj) {
        try {
            return this.arithmetic.greaterThanOrEqual(aSTGENode.jjtGetChild(0).jjtAccept(this, obj), aSTGENode.jjtGetChild(1).jjtAccept(this, obj)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTGENode, ">= error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTGTNode aSTGTNode, Object obj) {
        try {
            return this.arithmetic.greaterThan(aSTGTNode.jjtGetChild(0).jjtAccept(this, obj), aSTGTNode.jjtGetChild(1).jjtAccept(this, obj)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTGTNode, "> error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTERNode aSTERNode, Object obj) {
        JexlMethod method;
        Object objJjtAccept = aSTERNode.jjtGetChild(0).jjtAccept(this, obj);
        Object objJjtAccept2 = aSTERNode.jjtGetChild(1).jjtAccept(this, obj);
        try {
            if (!(objJjtAccept2 instanceof Pattern) && !(objJjtAccept2 instanceof String)) {
                if (objJjtAccept2 instanceof Set) {
                    return ((Set) objJjtAccept2).contains(objJjtAccept) ? Boolean.TRUE : Boolean.FALSE;
                }
                if (objJjtAccept2 instanceof Map) {
                    return ((Map) objJjtAccept2).containsKey(objJjtAccept) ? Boolean.TRUE : Boolean.FALSE;
                }
                if (objJjtAccept2 instanceof Collection) {
                    return ((Collection) objJjtAccept2).contains(objJjtAccept) ? Boolean.TRUE : Boolean.FALSE;
                }
                try {
                    try {
                        Object[] objArr = {objJjtAccept};
                        JexlMethod method2 = this.uberspect.getMethod(objJjtAccept2, "contains", objArr, aSTERNode);
                        if (method2 != null) {
                            return this.arithmetic.toBoolean(method2.invoke(objJjtAccept2, objArr)) ? Boolean.TRUE : Boolean.FALSE;
                        }
                        if (this.arithmetic.narrowArguments(objArr) && (method = this.uberspect.getMethod(objJjtAccept2, "contains", objArr, aSTERNode)) != null) {
                            return this.arithmetic.toBoolean(method.invoke(objJjtAccept2, objArr)) ? Boolean.TRUE : Boolean.FALSE;
                        }
                        Iterator<?> iterator = this.uberspect.getIterator(objJjtAccept2, aSTERNode);
                        if (iterator == null) {
                            return this.arithmetic.equals(objJjtAccept, objJjtAccept2) ? Boolean.TRUE : Boolean.FALSE;
                        }
                        while (iterator.hasNext()) {
                            Object next = iterator.next();
                            if (next == objJjtAccept || (next != null && next.equals(objJjtAccept))) {
                                return Boolean.TRUE;
                            }
                        }
                        return Boolean.FALSE;
                    } catch (InvocationTargetException e) {
                        throw new JexlException((JexlNode) aSTERNode, "=~ invocation error", e.getCause());
                    }
                } catch (Exception e2) {
                    throw new JexlException((JexlNode) aSTERNode, "=~ error", (Throwable) e2);
                }
            }
            return this.arithmetic.matches(objJjtAccept, objJjtAccept2) ? Boolean.TRUE : Boolean.FALSE;
        } catch (ArithmeticException e3) {
            throw new JexlException((JexlNode) aSTERNode, "=~ error", (Throwable) e3);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTIdentifier aSTIdentifier, Object obj) {
        if (isCancelled()) {
            throw new JexlException.Cancel(aSTIdentifier);
        }
        String str = aSTIdentifier.image;
        if (obj == null) {
            int register = aSTIdentifier.getRegister();
            if (register >= 0) {
                return this.registers[register];
            }
            Object obj2 = this.context.get(str);
            return (obj2 != null || (aSTIdentifier.jjtGetParent() instanceof ASTReference) || this.context.has(str) || isTernaryProtected(aSTIdentifier)) ? obj2 : unknownVariable(new JexlException.Variable(aSTIdentifier, str));
        }
        return getAttribute(obj, str, aSTIdentifier);
    }

    @Deprecated
    public Object visit(ASTFloatLiteral aSTFloatLiteral, Object obj) {
        throw new UnsupportedOperationException("Method should not be called; only present for API compatibiltiy");
    }

    @Deprecated
    public Object visit(ASTIntegerLiteral aSTIntegerLiteral, Object obj) {
        throw new UnsupportedOperationException("Method should not be called; only present for API compatibiltiy");
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTVar aSTVar, Object obj) {
        return visit((ASTIdentifier) aSTVar, obj);
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTIfStatement aSTIfStatement, Object obj) {
        try {
            if (this.arithmetic.toBoolean(aSTIfStatement.jjtGetChild(0).jjtAccept(this, obj))) {
                return aSTIfStatement.jjtGetChild(1).jjtAccept(this, obj);
            }
            if (aSTIfStatement.jjtGetNumChildren() == 3) {
                return aSTIfStatement.jjtGetChild(2).jjtAccept(this, obj);
            }
            return null;
        } catch (ArithmeticException e) {
            throw new JexlException(aSTIfStatement.jjtGetChild(0), "if error", (Throwable) e);
        } catch (JexlException e2) {
            throw e2;
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTNumberLiteral aSTNumberLiteral, Object obj) {
        if (obj != null && aSTNumberLiteral.isInteger()) {
            return getAttribute(obj, aSTNumberLiteral.getLiteral(), aSTNumberLiteral);
        }
        return aSTNumberLiteral.getLiteral();
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTJexlScript aSTJexlScript, Object obj) {
        int iJjtGetNumChildren = aSTJexlScript.jjtGetNumChildren();
        Object objJjtAccept = null;
        for (int i = 0; i < iJjtGetNumChildren; i++) {
            objJjtAccept = aSTJexlScript.jjtGetChild(i).jjtAccept(this, obj);
        }
        return objJjtAccept;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTLENode aSTLENode, Object obj) {
        try {
            return this.arithmetic.lessThanOrEqual(aSTLENode.jjtGetChild(0).jjtAccept(this, obj), aSTLENode.jjtGetChild(1).jjtAccept(this, obj)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTLENode, "<= error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTLTNode aSTLTNode, Object obj) {
        try {
            return this.arithmetic.lessThan(aSTLTNode.jjtGetChild(0).jjtAccept(this, obj), aSTLTNode.jjtGetChild(1).jjtAccept(this, obj)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (ArithmeticException e) {
            throw new JexlException((JexlNode) aSTLTNode, "< error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTMapEntry aSTMapEntry, Object obj) {
        return new Object[]{aSTMapEntry.jjtGetChild(0).jjtAccept(this, obj), aSTMapEntry.jjtGetChild(1).jjtAccept(this, obj)};
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTMapLiteral aSTMapLiteral, Object obj) {
        int iJjtGetNumChildren = aSTMapLiteral.jjtGetNumChildren();
        HashMap map = new HashMap();
        for (int i = 0; i < iJjtGetNumChildren; i++) {
            Object[] objArr = (Object[]) aSTMapLiteral.jjtGetChild(i).jjtAccept(this, obj);
            map.put(objArr[0], objArr[1]);
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0098 A[PHI: r4 r5
      0x0098: PHI (r4v4 org.apache.commons.jexl2.introspection.JexlMethod) = 
      (r4v3 org.apache.commons.jexl2.introspection.JexlMethod)
      (r4v6 org.apache.commons.jexl2.introspection.JexlMethod)
      (r4v6 org.apache.commons.jexl2.introspection.JexlMethod)
     binds: [B:16:0x0044, B:20:0x0054, B:42:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r5v4 org.apache.commons.jexl2.JexlException) = 
      (r5v0 org.apache.commons.jexl2.JexlException)
      (r5v0 org.apache.commons.jexl2.JexlException)
      (r5v6 org.apache.commons.jexl2.JexlException)
     binds: [B:16:0x0044, B:20:0x0054, B:42:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    private Object call(JexlNode jexlNode, Object obj, ASTIdentifier aSTIdentifier, int i) {
        JexlException jexlException;
        Object objTryInvoke;
        if (isCancelled()) {
            throw new JexlException.Cancel(jexlNode);
        }
        String str = aSTIdentifier.image;
        int iJjtGetNumChildren = jexlNode.jjtGetNumChildren() - i;
        Object[] objArr = new Object[iJjtGetNumChildren];
        boolean z = false;
        int i2 = 0;
        while (true) {
            jexlException = null;
            if (i2 < iJjtGetNumChildren) {
                objArr[i2] = jexlNode.jjtGetChild(i2 + i).jjtAccept(this, null);
                i2++;
            } else {
                try {
                    break;
                } catch (InvocationTargetException e) {
                    jexlException = new JexlException(jexlNode, "method invocation error", e.getCause());
                } catch (Exception e2) {
                    jexlException = new JexlException(jexlNode, "method error", (Throwable) e2);
                }
            }
        }
        if (this.cache) {
            Object objJjtGetValue = jexlNode.jjtGetValue();
            if (objJjtGetValue instanceof JexlMethod) {
                JexlMethod jexlMethod = (JexlMethod) objJjtGetValue;
                Object objTryInvoke2 = jexlMethod.tryInvoke(str, obj, objArr);
                if (!jexlMethod.tryFailed(objTryInvoke2)) {
                    return objTryInvoke2;
                }
            }
        }
        boolean z2 = this.cache;
        JexlMethod method = this.uberspect.getMethod(obj, str, objArr, jexlNode);
        if (method != null) {
            z = z2;
        } else {
            if (this.arithmetic.narrowArguments(objArr)) {
                method = this.uberspect.getMethod(obj, str, objArr, jexlNode);
            }
            if (method != null) {
                z = z2;
            } else {
                if (obj == this.context) {
                    int register = aSTIdentifier.getRegister();
                    if (register >= 0) {
                        objTryInvoke = this.registers[register];
                    } else {
                        objTryInvoke = this.context.get(str);
                    }
                } else {
                    JexlPropertyGet propertyGet = this.uberspect.getPropertyGet(obj, str, jexlNode);
                    objTryInvoke = propertyGet != null ? propertyGet.tryInvoke(obj, str) : null;
                }
                if (objTryInvoke instanceof Script) {
                    Script script = (Script) objTryInvoke;
                    JexlContext jexlContext = this.context;
                    if (iJjtGetNumChildren <= 0) {
                        objArr = null;
                    }
                    return script.execute(jexlContext, objArr);
                }
                if (objTryInvoke instanceof JexlMethod) {
                    method = (JexlMethod) objTryInvoke;
                } else {
                    jexlException = new JexlException.Method(jexlNode, str);
                    z = z2;
                }
            }
        }
        if (jexlException == null) {
            Object objInvoke = method.invoke(obj, objArr);
            if (z && method.isCacheable()) {
                jexlNode.jjtSetValue(method);
            }
            return objInvoke;
        }
        return invocationFailed(jexlException);
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTMethodNode aSTMethodNode, Object obj) {
        if (obj == null) {
            if (aSTMethodNode.jjtGetParent().jjtGetChild(0) == aSTMethodNode) {
                obj = resolveNamespace(null, aSTMethodNode);
                if (obj == null) {
                    obj = this.context;
                }
            } else {
                throw new JexlException((JexlNode) aSTMethodNode, "attempting to call method on null");
            }
        }
        return call(aSTMethodNode, obj, (ASTIdentifier) aSTMethodNode.jjtGetChild(0), 1);
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTFunctionNode aSTFunctionNode, Object obj) {
        return call(aSTFunctionNode, resolveNamespace(aSTFunctionNode.jjtGetChild(0).image, aSTFunctionNode), (ASTIdentifier) aSTFunctionNode.jjtGetChild(1), 2);
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTConstructorNode aSTConstructorNode, Object obj) {
        JexlException jexlException;
        if (isCancelled()) {
            throw new JexlException.Cancel(aSTConstructorNode);
        }
        int i = 0;
        Object objJjtAccept = aSTConstructorNode.jjtGetChild(0).jjtAccept(this, obj);
        int iJjtGetNumChildren = aSTConstructorNode.jjtGetNumChildren() - 1;
        Object[] objArr = new Object[iJjtGetNumChildren];
        while (true) {
            jexlException = null;
            if (i < iJjtGetNumChildren) {
                int i2 = i + 1;
                objArr[i] = aSTConstructorNode.jjtGetChild(i2).jjtAccept(this, null);
                i = i2;
            } else {
                try {
                    break;
                } catch (InvocationTargetException e) {
                    jexlException = new JexlException((JexlNode) aSTConstructorNode, "constructor invocation error", e.getCause());
                } catch (Exception e2) {
                    jexlException = new JexlException((JexlNode) aSTConstructorNode, "constructor error", (Throwable) e2);
                }
            }
        }
        if (this.cache) {
            Object objJjtGetValue = aSTConstructorNode.jjtGetValue();
            if (objJjtGetValue instanceof JexlMethod) {
                JexlMethod jexlMethod = (JexlMethod) objJjtGetValue;
                Object objTryInvoke = jexlMethod.tryInvoke(null, objJjtAccept, objArr);
                if (!jexlMethod.tryFailed(objTryInvoke)) {
                    return objTryInvoke;
                }
            }
        }
        JexlMethod constructorMethod = this.uberspect.getConstructorMethod(objJjtAccept, objArr, aSTConstructorNode);
        if (constructorMethod == null) {
            if (this.arithmetic.narrowArguments(objArr)) {
                constructorMethod = this.uberspect.getConstructorMethod(objJjtAccept, objArr, aSTConstructorNode);
            }
            if (constructorMethod == null) {
                jexlException = new JexlException.Method(aSTConstructorNode, objJjtAccept.toString());
            }
        }
        if (jexlException == null) {
            Object objInvoke = constructorMethod.invoke(objJjtAccept, objArr);
            if (this.cache && constructorMethod.isCacheable()) {
                aSTConstructorNode.jjtSetValue(constructorMethod);
            }
            return objInvoke;
        }
        return invocationFailed(jexlException);
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTModNode aSTModNode, Object obj) {
        Object objJjtAccept = aSTModNode.jjtGetChild(0).jjtAccept(this, obj);
        Object objJjtAccept2 = aSTModNode.jjtGetChild(1).jjtAccept(this, obj);
        try {
            return this.arithmetic.mod(objJjtAccept, objJjtAccept2);
        } catch (ArithmeticException e) {
            if (!this.strict) {
                return new Double(0.0d);
            }
            throw new JexlException(findNullOperand(e, aSTModNode, objJjtAccept, objJjtAccept2), "% error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTMulNode aSTMulNode, Object obj) {
        Object objJjtAccept = aSTMulNode.jjtGetChild(0).jjtAccept(this, obj);
        Object objJjtAccept2 = aSTMulNode.jjtGetChild(1).jjtAccept(this, obj);
        try {
            return this.arithmetic.multiply(objJjtAccept, objJjtAccept2);
        } catch (ArithmeticException e) {
            throw new JexlException(findNullOperand(e, aSTMulNode, objJjtAccept, objJjtAccept2), "* error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTNENode aSTNENode, Object obj) {
        Object objJjtAccept = aSTNENode.jjtGetChild(0).jjtAccept(this, obj);
        Object objJjtAccept2 = aSTNENode.jjtGetChild(1).jjtAccept(this, obj);
        try {
            return this.arithmetic.equals(objJjtAccept, objJjtAccept2) ? Boolean.FALSE : Boolean.TRUE;
        } catch (ArithmeticException e) {
            throw new JexlException(findNullOperand(e, aSTNENode, objJjtAccept, objJjtAccept2), "!= error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTNRNode aSTNRNode, Object obj) {
        JexlMethod method;
        Object objJjtAccept = aSTNRNode.jjtGetChild(0).jjtAccept(this, obj);
        Object objJjtAccept2 = aSTNRNode.jjtGetChild(1).jjtAccept(this, obj);
        try {
            if (!(objJjtAccept2 instanceof Pattern) && !(objJjtAccept2 instanceof String)) {
                if (objJjtAccept2 instanceof Set) {
                    return ((Set) objJjtAccept2).contains(objJjtAccept) ? Boolean.FALSE : Boolean.TRUE;
                }
                if (objJjtAccept2 instanceof Map) {
                    return ((Map) objJjtAccept2).containsKey(objJjtAccept) ? Boolean.FALSE : Boolean.TRUE;
                }
                if (objJjtAccept2 instanceof Collection) {
                    return ((Collection) objJjtAccept2).contains(objJjtAccept) ? Boolean.FALSE : Boolean.TRUE;
                }
                try {
                    Object[] objArr = {objJjtAccept};
                    JexlMethod method2 = this.uberspect.getMethod(objJjtAccept2, "contains", objArr, aSTNRNode);
                    if (method2 != null) {
                        return this.arithmetic.toBoolean(method2.invoke(objJjtAccept2, objArr)) ? Boolean.FALSE : Boolean.TRUE;
                    }
                    if (this.arithmetic.narrowArguments(objArr) && (method = this.uberspect.getMethod(objJjtAccept2, "contains", objArr, aSTNRNode)) != null) {
                        return this.arithmetic.toBoolean(method.invoke(objJjtAccept2, objArr)) ? Boolean.FALSE : Boolean.TRUE;
                    }
                    Iterator<?> iterator = this.uberspect.getIterator(objJjtAccept2, aSTNRNode.jjtGetChild(1));
                    if (iterator == null) {
                        return this.arithmetic.equals(objJjtAccept, objJjtAccept2) ? Boolean.FALSE : Boolean.TRUE;
                    }
                    while (iterator.hasNext()) {
                        Object next = iterator.next();
                        if (next == objJjtAccept || (next != null && next.equals(objJjtAccept))) {
                            return Boolean.FALSE;
                        }
                    }
                    return Boolean.TRUE;
                } catch (InvocationTargetException e) {
                    throw new JexlException((JexlNode) aSTNRNode, "!~ invocation error", e.getCause());
                } catch (Exception e2) {
                    throw new JexlException((JexlNode) aSTNRNode, "!~ error", (Throwable) e2);
                }
            }
            return this.arithmetic.matches(objJjtAccept, objJjtAccept2) ? Boolean.FALSE : Boolean.TRUE;
        } catch (ArithmeticException e3) {
            throw new JexlException((JexlNode) aSTNRNode, "!~ error", (Throwable) e3);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTNotNode aSTNotNode, Object obj) {
        return this.arithmetic.toBoolean(aSTNotNode.jjtGetChild(0).jjtAccept(this, obj)) ? Boolean.FALSE : Boolean.TRUE;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTOrNode aSTOrNode, Object obj) {
        try {
            if (this.arithmetic.toBoolean(aSTOrNode.jjtGetChild(0).jjtAccept(this, obj))) {
                return Boolean.TRUE;
            }
            try {
                if (this.arithmetic.toBoolean(aSTOrNode.jjtGetChild(1).jjtAccept(this, obj))) {
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            } catch (ArithmeticException e) {
                throw new JexlException(aSTOrNode.jjtGetChild(1), "boolean coercion error", (Throwable) e);
            }
        } catch (ArithmeticException e2) {
            throw new JexlException(aSTOrNode.jjtGetChild(0), "boolean coercion error", (Throwable) e2);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTReference aSTReference, Object obj) {
        int iJjtGetNumChildren = aSTReference.jjtGetNumChildren();
        Object objJjtAccept = null;
        StringBuilder sb = null;
        String str = null;
        boolean z = true;
        int i = 0;
        for (int i2 = 0; i2 < iJjtGetNumChildren; i2++) {
            if (isCancelled()) {
                throw new JexlException.Cancel(aSTReference);
            }
            JexlNode jexlNodeJjtGetChild = aSTReference.jjtGetChild(i2);
            if (objJjtAccept == null && (jexlNodeJjtGetChild instanceof ASTNumberLiteral) && ((ASTNumberLiteral) jexlNodeJjtGetChild).isInteger()) {
                z &= i > 0;
            } else {
                z &= jexlNodeJjtGetChild instanceof ASTIdentifier;
                objJjtAccept = jexlNodeJjtGetChild.jjtAccept(this, objJjtAccept);
            }
            if (objJjtAccept == null && z) {
                if (i == 0) {
                    sb = new StringBuilder(aSTReference.jjtGetChild(0).image);
                    i = 1;
                }
                while (i <= i2) {
                    sb.append('.');
                    sb.append(aSTReference.jjtGetChild(i).image);
                    i++;
                }
                objJjtAccept = this.context.get(sb.toString());
            } else {
                str = jexlNodeJjtGetChild.image;
            }
        }
        if (objJjtAccept != null || !z || isTernaryProtected(aSTReference) || this.context.has(sb.toString()) || (iJjtGetNumChildren == 1 && (aSTReference.jjtGetChild(0) instanceof ASTIdentifier) && ((ASTIdentifier) aSTReference.jjtGetChild(0)).getRegister() >= 0)) {
            return objJjtAccept;
        }
        return unknownVariable(str != null ? new JexlException.Property(aSTReference, str) : new JexlException.Variable(aSTReference, sb.toString()));
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTReferenceExpression aSTReferenceExpression, Object obj) {
        return visit((ASTArrayAccess) aSTReferenceExpression, obj);
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTReturnStatement aSTReturnStatement, Object obj) {
        throw new JexlException.Return(aSTReturnStatement, null, aSTReturnStatement.jjtGetChild(0).jjtAccept(this, obj));
    }

    private boolean isTernaryProtected(JexlNode jexlNode) {
        for (JexlNode jexlNodeJjtGetParent = jexlNode.jjtGetParent(); jexlNodeJjtGetParent != null; jexlNodeJjtGetParent = jexlNodeJjtGetParent.jjtGetParent()) {
            if (jexlNodeJjtGetParent instanceof ASTTernaryNode) {
                return true;
            }
            if (!(jexlNodeJjtGetParent instanceof ASTReference) && !(jexlNodeJjtGetParent instanceof ASTArrayAccess)) {
                return false;
            }
        }
        return false;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTSizeFunction aSTSizeFunction, Object obj) {
        Object objJjtAccept = aSTSizeFunction.jjtGetChild(0).jjtAccept(this, obj);
        if (objJjtAccept == null) {
            throw new JexlException((JexlNode) aSTSizeFunction, "size() : argument is null", (Throwable) null);
        }
        return Integer.valueOf(sizeOf(aSTSizeFunction, objJjtAccept));
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTSizeMethod aSTSizeMethod, Object obj) {
        return Integer.valueOf(sizeOf(aSTSizeMethod, obj));
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTStringLiteral aSTStringLiteral, Object obj) {
        if (obj != null) {
            return getAttribute(obj, aSTStringLiteral.getLiteral(), aSTStringLiteral);
        }
        return aSTStringLiteral.image;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTTernaryNode aSTTernaryNode, Object obj) {
        Object objJjtAccept = aSTTernaryNode.jjtGetChild(0).jjtAccept(this, obj);
        if (aSTTernaryNode.jjtGetNumChildren() != 3) {
            return (objJjtAccept == null || !this.arithmetic.toBoolean(objJjtAccept)) ? aSTTernaryNode.jjtGetChild(1).jjtAccept(this, obj) : objJjtAccept;
        }
        if (objJjtAccept != null && this.arithmetic.toBoolean(objJjtAccept)) {
            return aSTTernaryNode.jjtGetChild(1).jjtAccept(this, obj);
        }
        return aSTTernaryNode.jjtGetChild(2).jjtAccept(this, obj);
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTTrueNode aSTTrueNode, Object obj) {
        return Boolean.TRUE;
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTUnaryMinusNode aSTUnaryMinusNode, Object obj) {
        JexlNode jexlNodeJjtGetChild = aSTUnaryMinusNode.jjtGetChild(0);
        try {
            Object objNegate = this.arithmetic.negate(jexlNodeJjtGetChild.jjtAccept(this, obj));
            return ((jexlNodeJjtGetChild instanceof ASTNumberLiteral) && (objNegate instanceof Number)) ? this.arithmetic.narrowNumber((Number) objNegate, ((ASTNumberLiteral) jexlNodeJjtGetChild).getLiteralClass()) : objNegate;
        } catch (ArithmeticException e) {
            throw new JexlException(jexlNodeJjtGetChild, "arithmetic error", (Throwable) e);
        }
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTWhileStatement aSTWhileStatement, Object obj) {
        JexlNode jexlNodeJjtGetChild = aSTWhileStatement.jjtGetChild(0);
        Object objJjtAccept = null;
        while (this.arithmetic.toBoolean(jexlNodeJjtGetChild.jjtAccept(this, obj))) {
            if (isCancelled()) {
                throw new JexlException.Cancel(aSTWhileStatement);
            }
            if (aSTWhileStatement.jjtGetNumChildren() > 1) {
                objJjtAccept = aSTWhileStatement.jjtGetChild(1).jjtAccept(this, obj);
            }
        }
        return objJjtAccept;
    }

    private int sizeOf(JexlNode jexlNode, Object obj) {
        if (obj instanceof Collection) {
            return ((Collection) obj).size();
        }
        if (obj.getClass().isArray()) {
            return Array.getLength(obj);
        }
        if (obj instanceof Map) {
            return ((Map) obj).size();
        }
        if (obj instanceof String) {
            return ((String) obj).length();
        }
        Object[] objArr = new Object[0];
        JexlMethod method = this.uberspect.getMethod(obj, "size", EMPTY_PARAMS, jexlNode);
        if (method != null && method.getReturnType() == Integer.TYPE) {
            try {
                return ((Integer) method.invoke(obj, objArr)).intValue();
            } catch (Exception e) {
                throw new JexlException(jexlNode, "size() : error executing", (Throwable) e);
            }
        }
        throw new JexlException(jexlNode, "size() : unsupported type : " + obj.getClass(), (Throwable) null);
    }

    public Object getAttribute(Object obj, Object obj2) {
        return getAttribute(obj, obj2, null);
    }

    protected Object getAttribute(Object obj, Object obj2, JexlNode jexlNode) {
        if (obj == null) {
            throw new JexlException(jexlNode, "object is null");
        }
        if (isCancelled()) {
            throw new JexlException.Cancel(jexlNode);
        }
        if (jexlNode != null && this.cache) {
            Object objJjtGetValue = jexlNode.jjtGetValue();
            if (objJjtGetValue instanceof JexlPropertyGet) {
                JexlPropertyGet jexlPropertyGet = (JexlPropertyGet) objJjtGetValue;
                Object objTryInvoke = jexlPropertyGet.tryInvoke(obj, obj2);
                if (!jexlPropertyGet.tryFailed(objTryInvoke)) {
                    return objTryInvoke;
                }
            }
        }
        JexlPropertyGet propertyGet = this.uberspect.getPropertyGet(obj, obj2, jexlNode);
        if (propertyGet == null) {
            return null;
        }
        try {
            Object objInvoke = propertyGet.invoke(obj);
            if (jexlNode != null && this.cache && propertyGet.isCacheable()) {
                jexlNode.jjtSetValue(propertyGet);
            }
            return objInvoke;
        } catch (Exception e) {
            if (jexlNode == null) {
                throw new RuntimeException(e);
            }
            JexlException.Property property = new JexlException.Property(jexlNode, obj2.toString());
            if (this.strict) {
                throw property;
            }
            if (this.silent) {
                return null;
            }
            this.logger.warn(property.getMessage());
            return null;
        }
    }

    public void setAttribute(Object obj, Object obj2, Object obj3) {
        setAttribute(obj, obj2, obj3, null);
    }

    protected void setAttribute(Object obj, Object obj2, Object obj3, JexlNode jexlNode) {
        JexlException jexlException;
        if (isCancelled()) {
            throw new JexlException.Cancel(jexlNode);
        }
        if (jexlNode != null && this.cache) {
            Object objJjtGetValue = jexlNode.jjtGetValue();
            if (objJjtGetValue instanceof JexlPropertySet) {
                JexlPropertySet jexlPropertySet = (JexlPropertySet) objJjtGetValue;
                if (!jexlPropertySet.tryFailed(jexlPropertySet.tryInvoke(obj, obj2, obj3))) {
                    return;
                }
            }
        }
        JexlPropertySet propertySet = this.uberspect.getPropertySet(obj, obj2, obj3, jexlNode);
        if (propertySet == null) {
            Object[] objArr = {obj3};
            if (this.arithmetic.narrowArguments(objArr)) {
                propertySet = this.uberspect.getPropertySet(obj, obj2, objArr[0], jexlNode);
            }
        }
        if (propertySet != null) {
            try {
                propertySet.invoke(obj, obj3);
                if (jexlNode != null && this.cache && propertySet.isCacheable()) {
                    jexlNode.jjtSetValue(propertySet);
                    return;
                }
                return;
            } catch (RuntimeException e) {
                if (jexlNode == null) {
                    throw e;
                }
                jexlException = new JexlException(jexlNode, "set object property error", (Throwable) e);
            } catch (Exception e2) {
                if (jexlNode == null) {
                    throw new RuntimeException(e2);
                }
                jexlException = new JexlException(jexlNode, "set object property error", (Throwable) e2);
            }
        } else {
            jexlException = null;
        }
        if (jexlException == null) {
            if (jexlNode == null) {
                throw new UnsupportedOperationException("unable to set object property, class: " + obj.getClass().getName() + ", property: " + obj2 + ", argument: " + obj3.getClass().getSimpleName());
            }
            jexlException = new JexlException.Property(jexlNode, obj2.toString());
        }
        if (this.strict) {
            throw jexlException;
        }
        if (this.silent) {
            return;
        }
        this.logger.warn(jexlException.getMessage());
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(SimpleNode simpleNode, Object obj) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override // org.apache.commons.jexl2.parser.ParserVisitor
    public Object visit(ASTAmbiguous aSTAmbiguous, Object obj) {
        throw new UnsupportedOperationException("unexpected type of node");
    }
}
