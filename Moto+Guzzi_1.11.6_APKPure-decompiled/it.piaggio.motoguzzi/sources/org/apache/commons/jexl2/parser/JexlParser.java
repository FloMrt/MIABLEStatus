package org.apache.commons.jexl2.parser;

import org.apache.commons.jexl2.DebugInfo;
import org.apache.commons.jexl2.JexlEngine;
import org.apache.commons.jexl2.JexlException;

/* JADX INFO: loaded from: classes5.dex */
public class JexlParser extends StringParser {
    protected JexlEngine.Scope frame;

    public void Identifier(boolean z) throws ParseException {
    }

    public Token getToken(int i) {
        return null;
    }

    void jjtreeOpenNodeScope(JexlNode jexlNode) {
    }

    public void setFrame(JexlEngine.Scope scope) {
        this.frame = scope;
    }

    public JexlEngine.Scope getFrame() {
        return this.frame;
    }

    public String checkVariable(ASTIdentifier aSTIdentifier, String str) {
        Integer register;
        JexlEngine.Scope scope = this.frame;
        if (scope != null && (register = scope.getRegister(str)) != null) {
            aSTIdentifier.setRegister(register.intValue());
        }
        return str;
    }

    public void declareVariable(ASTVar aSTVar, String str) {
        if (this.frame == null) {
            this.frame = new JexlEngine.Scope(null);
        }
        aSTVar.setRegister(this.frame.declareVariable(str).intValue());
        aSTVar.image = str;
    }

    public final void Identifier() throws ParseException {
        Identifier(false);
    }

    void jjtreeCloseNodeScope(JexlNode jexlNode) throws ParseException {
        DebugInfo debugInfo;
        if (!(jexlNode instanceof ASTAmbiguous) || jexlNode.jjtGetNumChildren() <= 0) {
            return;
        }
        Token token = getToken(0);
        if (token != null) {
            debugInfo = new DebugInfo(token.image, token.beginLine, token.beginColumn);
        } else {
            debugInfo = jexlNode.debugInfo();
        }
        throw new JexlException.Parsing(debugInfo, "Ambiguous statement, missing ';' between expressions", null);
    }
}
