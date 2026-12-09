package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public class ASTIdentifier extends JexlNode {
    private int register;

    public ASTIdentifier(int i) {
        super(i);
        this.register = -1;
    }

    public ASTIdentifier(Parser parser, int i) {
        super(parser, i);
        this.register = -1;
    }

    void setRegister(String str) {
        if (str.charAt(0) == '#') {
            this.register = Integer.parseInt(str.substring(1));
        }
    }

    void setRegister(int i) {
        this.register = i;
    }

    public int getRegister() {
        return this.register;
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }
}
