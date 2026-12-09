package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public final class ASTReferenceExpression extends ASTArrayAccess {
    public ASTReferenceExpression(int i) {
        super(i);
    }

    public ASTReferenceExpression(Parser parser, int i) {
        super(parser, i);
    }

    @Override // org.apache.commons.jexl2.parser.ASTArrayAccess, org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }
}
