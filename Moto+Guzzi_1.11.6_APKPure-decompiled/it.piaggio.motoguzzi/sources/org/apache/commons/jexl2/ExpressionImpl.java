package org.apache.commons.jexl2;

import com.facebook.internal.security.CertificateUtil;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import org.apache.commons.jexl2.parser.ASTJexlScript;

/* JADX INFO: loaded from: classes5.dex */
public class ExpressionImpl implements Expression, Script {
    protected final String expression;
    protected final JexlEngine jexl;
    protected final ASTJexlScript script;

    protected ExpressionImpl(JexlEngine jexlEngine, String str, ASTJexlScript aSTJexlScript) {
        this.jexl = jexlEngine;
        this.expression = str;
        this.script = aSTJexlScript;
    }

    @Override // org.apache.commons.jexl2.Expression
    public Object evaluate(JexlContext jexlContext) {
        if (this.script.jjtGetNumChildren() < 1) {
            return null;
        }
        Interpreter interpreterCreateInterpreter = this.jexl.createInterpreter(jexlContext);
        interpreterCreateInterpreter.setFrame(this.script.createFrame(null));
        return interpreterCreateInterpreter.interpret(this.script.jjtGetChild(0));
    }

    @Override // org.apache.commons.jexl2.Expression
    public String dump() {
        String str;
        Debugger debugger = new Debugger();
        boolean zDebug = debugger.debug(this.script);
        StringBuilder sb = new StringBuilder();
        sb.append(debugger.data());
        if (zDebug) {
            str = " /*" + debugger.start() + CertificateUtil.DELIMITER + debugger.end() + "*/";
        } else {
            str = "/*?:?*/ ";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // org.apache.commons.jexl2.Expression
    public String getExpression() {
        return this.expression;
    }

    public String toString() {
        String expression = getExpression();
        return expression == null ? "" : expression;
    }

    @Override // org.apache.commons.jexl2.Script
    public String getText() {
        return toString();
    }

    @Override // org.apache.commons.jexl2.Script
    public Object execute(JexlContext jexlContext) {
        Interpreter interpreterCreateInterpreter = this.jexl.createInterpreter(jexlContext);
        interpreterCreateInterpreter.setFrame(this.script.createFrame(null));
        return interpreterCreateInterpreter.interpret(this.script);
    }

    @Override // org.apache.commons.jexl2.Script
    public Object execute(JexlContext jexlContext, Object... objArr) {
        Interpreter interpreterCreateInterpreter = this.jexl.createInterpreter(jexlContext);
        interpreterCreateInterpreter.setFrame(this.script.createFrame(objArr));
        return interpreterCreateInterpreter.interpret(this.script);
    }

    @Override // org.apache.commons.jexl2.Script
    public String[] getParameters() {
        return this.script.getParameters();
    }

    @Override // org.apache.commons.jexl2.Script
    public String[] getLocalVariables() {
        return this.script.getLocalVariables();
    }

    @Override // org.apache.commons.jexl2.Script
    public Set<List<String>> getVariables() {
        return this.jexl.getVariables(this);
    }

    @Override // org.apache.commons.jexl2.Script
    public Callable<Object> callable(JexlContext jexlContext) {
        return callable(jexlContext, null);
    }

    @Override // org.apache.commons.jexl2.Script
    public Callable<Object> callable(JexlContext jexlContext, Object... objArr) {
        Interpreter interpreterCreateInterpreter = this.jexl.createInterpreter(jexlContext);
        interpreterCreateInterpreter.setFrame(this.script.createFrame(objArr));
        return new Callable<Object>(interpreterCreateInterpreter) { // from class: org.apache.commons.jexl2.ExpressionImpl.1
            private Object result;
            final /* synthetic */ Interpreter val$interpreter;

            {
                this.val$interpreter = interpreterCreateInterpreter;
                this.result = interpreterCreateInterpreter;
            }

            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                Object obj = this.result;
                Interpreter interpreter = this.val$interpreter;
                if (obj == interpreter) {
                    this.result = interpreter.interpret(ExpressionImpl.this.script);
                }
                return this.result;
            }
        };
    }
}
