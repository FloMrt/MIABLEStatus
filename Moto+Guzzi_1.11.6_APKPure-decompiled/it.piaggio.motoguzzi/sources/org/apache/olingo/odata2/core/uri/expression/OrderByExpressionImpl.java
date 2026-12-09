package org.apache.olingo.odata2.core.uri.expression;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExceptionVisitExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionVisitor;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;
import org.apache.olingo.odata2.api.uri.expression.OrderExpression;

/* JADX INFO: loaded from: classes5.dex */
public class OrderByExpressionImpl implements OrderByExpression {
    private String orderbyString;
    List<OrderExpression> orders = new ArrayList();

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public EdmType getEdmType() {
        return null;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public CommonExpression setEdmType(EdmType edmType) {
        return this;
    }

    public OrderByExpressionImpl(String str) {
        this.orderbyString = str;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.OrderByExpression
    public String getExpressionString() {
        return this.orderbyString;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.OrderByExpression
    public List<OrderExpression> getOrders() {
        return this.orders;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.OrderByExpression
    public int getOrdersCount() {
        return this.orders.size();
    }

    public void addOrder(OrderExpression orderExpression) {
        this.orders.add(orderExpression);
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public ExpressionKind getKind() {
        return ExpressionKind.ORDERBY;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public String getUriLiteral() {
        return this.orderbyString;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.Visitable
    public Object accept(ExpressionVisitor expressionVisitor) throws ODataApplicationException, ExceptionVisitExpression {
        ArrayList arrayList = new ArrayList();
        Iterator<OrderExpression> it2 = this.orders.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().accept(expressionVisitor));
        }
        return expressionVisitor.visitOrderByExpression(this, this.orderbyString, arrayList);
    }
}
