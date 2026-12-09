package org.apache.commons.jexl2.parser;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ASTMapLiteral extends JexlNode implements JexlNode.Literal<Object> {
    boolean constant;
    Map<?, ?> map;

    ASTMapLiteral(int i) {
        super(i);
        this.map = null;
        this.constant = false;
    }

    ASTMapLiteral(Parser parser, int i) {
        super(parser, i);
        this.map = null;
        this.constant = false;
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public void jjtClose() {
        if (this.children == null || this.children.length == 0) {
            this.map = Collections.EMPTY_MAP;
            this.constant = true;
        } else {
            this.constant = isConstant();
        }
    }

    @Override // org.apache.commons.jexl2.parser.JexlNode.Literal
    public Object getLiteral() {
        return this.map;
    }

    public void setLiteral(Object obj) {
        if (this.constant) {
            if (!(obj instanceof Map)) {
                throw new IllegalArgumentException(obj.getClass() + " is not an array");
            }
            this.map = (Map) obj;
        }
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }
}
