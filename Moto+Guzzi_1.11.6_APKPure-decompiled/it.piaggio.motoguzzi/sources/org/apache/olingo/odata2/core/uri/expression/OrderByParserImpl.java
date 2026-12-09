package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.uri.expression.ExpressionParserException;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;
import org.apache.olingo.odata2.api.uri.expression.SortOrder;

/* JADX INFO: loaded from: classes5.dex */
public class OrderByParserImpl extends FilterParserImpl implements OrderByParser {
    public OrderByParserImpl(EdmEntityType edmEntityType) {
        super(edmEntityType);
    }

    @Override // org.apache.olingo.odata2.core.uri.expression.OrderByParser
    public OrderByExpression parseOrderByString(String str) throws ExpressionParserInternalError, ExpressionParserException {
        Token tokenLookToken;
        this.curExpression = str;
        OrderByExpressionImpl orderByExpressionImpl = new OrderByExpressionImpl(this.curExpression);
        try {
            this.tokenList = new Tokenizer(str).tokenize();
            do {
                try {
                    OrderExpressionImpl orderExpressionImpl = new OrderExpressionImpl(readElements(readElement(null), 0));
                    tokenLookToken = this.tokenList.lookToken();
                    if (tokenLookToken == null) {
                        orderExpressionImpl.setSortOrder(SortOrder.asc);
                    } else if (tokenLookToken.getKind() == TokenKind.LITERAL && "asc".equals(tokenLookToken.getUriLiteral())) {
                        orderExpressionImpl.setSortOrder(SortOrder.asc);
                        this.tokenList.next();
                        tokenLookToken = this.tokenList.lookToken();
                    } else if (tokenLookToken.getKind() == TokenKind.LITERAL && "desc".equals(tokenLookToken.getUriLiteral())) {
                        orderExpressionImpl.setSortOrder(SortOrder.desc);
                        this.tokenList.next();
                        tokenLookToken = this.tokenList.lookToken();
                    } else if (tokenLookToken.getKind() == TokenKind.COMMA) {
                        orderExpressionImpl.setSortOrder(SortOrder.asc);
                    } else {
                        throw FilterParserExceptionImpl.createINVALID_SORT_ORDER(tokenLookToken, this.curExpression);
                    }
                    orderByExpressionImpl.addOrder(orderExpressionImpl);
                    if (tokenLookToken == null) {
                        return orderByExpressionImpl;
                    }
                    if (tokenLookToken.getKind() == TokenKind.COMMA) {
                        this.tokenList.next();
                    } else {
                        throw FilterParserExceptionImpl.createCOMMA_OR_END_EXPECTED_AT_POS(tokenLookToken, this.curExpression);
                    }
                } catch (ExpressionParserException e) {
                    e.setFilterTree(orderByExpressionImpl);
                    throw e;
                }
            } while (this.tokenList.lookToken() != null);
            throw FilterParserExceptionImpl.createEXPRESSION_EXPECTED_AFTER_POS(tokenLookToken, this.curExpression);
        } catch (TokenizerException e2) {
            throw FilterParserExceptionImpl.createERROR_IN_TOKENIZER(e2, this.curExpression);
        }
    }
}
