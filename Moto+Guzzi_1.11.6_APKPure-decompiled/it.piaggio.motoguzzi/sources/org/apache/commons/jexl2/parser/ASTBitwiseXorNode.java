package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public class ASTBitwiseXorNode extends JexlNode {
    public ASTBitwiseXorNode(int i) {
        super(i);
    }

    public ASTBitwiseXorNode(Parser parser, int i) {
        super(parser, i);
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }
}
