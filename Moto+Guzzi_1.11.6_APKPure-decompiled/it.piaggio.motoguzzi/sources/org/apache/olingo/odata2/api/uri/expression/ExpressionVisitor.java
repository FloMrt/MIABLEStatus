package org.apache.olingo.odata2.api.uri.expression;

import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmTyped;

/* JADX INFO: loaded from: classes5.dex */
public interface ExpressionVisitor {
    Object visitBinary(BinaryExpression binaryExpression, BinaryOperator binaryOperator, Object obj, Object obj2);

    Object visitFilterExpression(FilterExpression filterExpression, String str, Object obj);

    Object visitLiteral(LiteralExpression literalExpression, EdmLiteral edmLiteral);

    Object visitMember(MemberExpression memberExpression, Object obj, Object obj2);

    Object visitMethod(MethodExpression methodExpression, MethodOperator methodOperator, List<Object> list);

    Object visitOrder(OrderExpression orderExpression, Object obj, SortOrder sortOrder);

    Object visitOrderByExpression(OrderByExpression orderByExpression, String str, List<Object> list);

    Object visitProperty(PropertyExpression propertyExpression, String str, EdmTyped edmTyped);

    Object visitUnary(UnaryExpression unaryExpression, UnaryOperator unaryOperator, Object obj);
}
