package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public final class ASTStringLiteral extends JexlNode implements JexlNode.Literal<String> {
    @Override // org.apache.commons.jexl2.parser.JexlNode
    protected boolean isConstant(boolean z) {
        return true;
    }

    public ASTStringLiteral(int i) {
        super(i);
    }

    public ASTStringLiteral(Parser parser, int i) {
        super(parser, i);
    }

    @Override // org.apache.commons.jexl2.parser.JexlNode.Literal
    public String getLiteral() {
        return this.image;
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }
}
