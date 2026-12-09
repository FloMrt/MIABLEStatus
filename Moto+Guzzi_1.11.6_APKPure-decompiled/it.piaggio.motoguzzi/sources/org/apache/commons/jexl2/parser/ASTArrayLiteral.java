package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public final class ASTArrayLiteral extends JexlNode implements JexlNode.Literal<Object> {
    Object array;
    boolean constant;

    ASTArrayLiteral(int i) {
        super(i);
        this.array = null;
        this.constant = false;
    }

    ASTArrayLiteral(Parser parser, int i) {
        super(parser, i);
        this.array = null;
        this.constant = false;
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public void jjtClose() {
        if (this.children == null || this.children.length == 0) {
            this.array = new Object[0];
            this.constant = true;
        } else {
            this.constant = isConstant();
        }
    }

    @Override // org.apache.commons.jexl2.parser.JexlNode.Literal
    public Object getLiteral() {
        return this.array;
    }

    public void setLiteral(Object obj) {
        if (this.constant) {
            if (obj != null && !obj.getClass().isArray()) {
                throw new IllegalArgumentException(obj.getClass() + " is not an array");
            }
            this.array = obj;
        }
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }
}
