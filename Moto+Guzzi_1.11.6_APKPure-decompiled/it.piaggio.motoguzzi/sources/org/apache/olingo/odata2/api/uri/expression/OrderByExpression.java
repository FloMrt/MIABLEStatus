package org.apache.olingo.odata2.api.uri.expression;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface OrderByExpression extends CommonExpression {
    String getExpressionString();

    List<OrderExpression> getOrders();

    int getOrdersCount();
}
