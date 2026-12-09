package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public class ASTBitwiseAndNode extends JexlNode {
    public ASTBitwiseAndNode(int i) {
        super(i);
    }

    public ASTBitwiseAndNode(Parser parser, int i) {
        super(parser, i);
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }
}
