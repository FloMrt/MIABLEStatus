package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public interface Node {
    Object jjtAccept(ParserVisitor parserVisitor, Object obj);

    void jjtAddChild(Node node, int i);

    void jjtClose();

    Node jjtGetChild(int i);

    int jjtGetNumChildren();

    Node jjtGetParent();

    void jjtOpen();

    void jjtSetParent(Node node);
}
