package org.apache.olingo.odata2.core.debug;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.uri.ExpandSelectTreeNode;
import org.apache.olingo.odata2.api.uri.UriInfo;
import org.apache.olingo.odata2.api.uri.expression.BinaryExpression;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExceptionVisitExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionParserException;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;
import org.apache.olingo.odata2.api.uri.expression.MemberExpression;
import org.apache.olingo.odata2.api.uri.expression.MethodExpression;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;
import org.apache.olingo.odata2.api.uri.expression.OrderExpression;
import org.apache.olingo.odata2.api.uri.expression.UnaryExpression;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;
import org.apache.olingo.odata2.core.uri.ExpandSelectTreeCreator;
import org.apache.olingo.odata2.core.uri.ExpandSelectTreeNodeImpl;
import org.apache.olingo.odata2.core.uri.expression.JsonVisitor;

/* JADX INFO: loaded from: classes5.dex */
public class DebugInfoUri implements DebugInfo {
    private final ExpressionParserException exception;
    private final ExpandSelectTreeNodeImpl expandSelectTree;
    private final FilterExpression filter;
    private final OrderByExpression orderBy;
    private final UriInfo uriInfo;

    public DebugInfoUri(UriInfo uriInfo, ExpressionParserException expressionParserException) {
        this.uriInfo = uriInfo;
        this.filter = uriInfo == null ? null : uriInfo.getFilter();
        this.orderBy = uriInfo == null ? null : uriInfo.getOrderBy();
        this.expandSelectTree = uriInfo != null ? getExpandSelect() : null;
        this.exception = expressionParserException;
    }

    private ExpandSelectTreeNodeImpl getExpandSelect() {
        try {
            if (this.uriInfo.getExpand().isEmpty() && this.uriInfo.getSelect().isEmpty()) {
                return null;
            }
            return new ExpandSelectTreeCreator(this.uriInfo.getSelect(), this.uriInfo.getExpand()).create();
        } catch (EdmException unused) {
            return null;
        }
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public String getName() {
        return "URI";
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendJson(JsonStreamWriter jsonStreamWriter) throws IOException {
        String str;
        jsonStreamWriter.beginObject();
        ExpressionParserException expressionParserException = this.exception;
        if (expressionParserException != null && expressionParserException.getFilterTree() != null) {
            jsonStreamWriter.name("error").beginObject().namedStringValue("expression", this.exception.getFilterTree().getUriLiteral()).endObject();
            if (this.filter != null || this.orderBy != null || this.expandSelectTree != null) {
                jsonStreamWriter.separator();
            }
        }
        FilterExpression filterExpression = this.filter;
        String str2 = null;
        if (filterExpression != null) {
            try {
                str = (String) filterExpression.accept(new JsonVisitor());
            } catch (ODataApplicationException | ExceptionVisitExpression unused) {
                str = null;
            }
            jsonStreamWriter.name("filter").unquotedValue(str);
            if (this.orderBy != null || this.expandSelectTree != null) {
                jsonStreamWriter.separator();
            }
        }
        OrderByExpression orderByExpression = this.orderBy;
        if (orderByExpression != null) {
            try {
                str2 = (String) orderByExpression.accept(new JsonVisitor());
            } catch (ODataApplicationException | ExceptionVisitExpression unused2) {
            }
            jsonStreamWriter.name("orderby").unquotedValue(str2);
            if (this.expandSelectTree != null) {
                jsonStreamWriter.separator();
            }
        }
        if (this.expandSelectTree != null) {
            jsonStreamWriter.name("expandSelect").unquotedValue(this.expandSelectTree.toJsonString());
        }
        jsonStreamWriter.endObject();
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendHtml(Writer writer) throws IOException {
        ExpressionParserException expressionParserException = this.exception;
        if (expressionParserException != null && expressionParserException.getFilterTree() != null) {
            writer.append("<h2>Expression Information</h2>\n").append("<pre class=\"code\">").append((CharSequence) this.exception.getFilterTree().getUriLiteral()).append("</pre>\n");
        }
        if (this.filter != null) {
            writer.append("<h2>Filter</h2>\n").append("<ul class=\"expr\"><li>");
            appendExpression(this.filter.getExpression(), writer);
            writer.append("</li></ul>\n");
        }
        if (this.orderBy != null) {
            writer.append("<h2>Orderby</h2>\n").append((CharSequence) (this.orderBy.getOrdersCount() == 1 ? "<ul" : "<ol")).append(" class=\"expr\">\n");
            for (OrderExpression orderExpression : this.orderBy.getOrders()) {
                writer.append("<li>");
                appendExpression(orderExpression.getExpression(), writer);
                ExpressionKind kind = orderExpression.getExpression().getKind();
                if (kind == ExpressionKind.PROPERTY || kind == ExpressionKind.LITERAL) {
                    writer.append("<br />");
                }
                writer.append("<span class=\"order\">").append((CharSequence) orderExpression.getSortOrder().toString()).append("</span></li>\n");
            }
            writer.append((CharSequence) (this.orderBy.getOrdersCount() == 1 ? "</ul" : "</ol")).append(">\n");
        }
        if (this.expandSelectTree != null) {
            writer.append("<h2>Expand/Select</h2>\n");
            appendExpandSelect(this.expandSelectTree, writer);
        }
    }

    private void appendExpression(CommonExpression commonExpression, Writer writer) throws IOException {
        String uriLiteral;
        ExpressionKind kind = commonExpression.getKind();
        Writer writerAppend = writer.append("<span class=\"kind\">").append((CharSequence) kind.toString()).append("</span> <span class=\"literal\">");
        if (kind == ExpressionKind.MEMBER) {
            uriLiteral = ((MemberExpression) commonExpression).getProperty().getUriLiteral();
        } else {
            uriLiteral = commonExpression.getUriLiteral();
        }
        writerAppend.append((CharSequence) uriLiteral).append("</span>, type <span class=\"type\">").append((CharSequence) commonExpression.getEdmType().toString()).append("</span>");
        if (kind == ExpressionKind.UNARY) {
            writer.append("<ul class=\"expr\"><li>");
            appendExpression(((UnaryExpression) commonExpression).getOperand(), writer);
            writer.append("</li></ul>");
            return;
        }
        if (kind == ExpressionKind.BINARY) {
            writer.append("<ol class=\"expr\"><li>");
            BinaryExpression binaryExpression = (BinaryExpression) commonExpression;
            appendExpression(binaryExpression.getLeftOperand(), writer);
            writer.append("</li><li>");
            appendExpression(binaryExpression.getRightOperand(), writer);
            writer.append("</li></ol>");
            return;
        }
        if (kind == ExpressionKind.METHOD) {
            MethodExpression methodExpression = (MethodExpression) commonExpression;
            if (methodExpression.getParameterCount() > 0) {
                writer.append("<ol class=\"expr\">");
                for (CommonExpression commonExpression2 : methodExpression.getParameters()) {
                    writer.append("<li>");
                    appendExpression(commonExpression2, writer);
                    writer.append("</li>");
                }
                writer.append("</ol>");
                return;
            }
            return;
        }
        if (kind == ExpressionKind.MEMBER) {
            writer.append("<ul class=\"expr\"><li>");
            appendExpression(((MemberExpression) commonExpression).getPath(), writer);
            writer.append("</li></ul>");
        }
    }

    private void appendExpandSelect(ExpandSelectTreeNode expandSelectTreeNode, Writer writer) throws IOException {
        writer.append("<ul class=\"expand\">\n").append("<li>");
        if (expandSelectTreeNode.isAll()) {
            writer.append("all properties");
        } else {
            Iterator<EdmProperty> it2 = expandSelectTreeNode.getProperties().iterator();
            while (it2.hasNext()) {
                try {
                    writer.append("property <span class=\"prop\">").append((CharSequence) it2.next().getName()).append("</span><br />");
                } catch (EdmException unused) {
                }
            }
        }
        writer.append("</li>\n");
        if (!expandSelectTreeNode.getLinks().isEmpty()) {
            for (String str : expandSelectTreeNode.getLinks().keySet()) {
                writer.append("<li>link <span class=\"link\">").append((CharSequence) str).append("</span>");
                ExpandSelectTreeNode expandSelectTreeNode2 = expandSelectTreeNode.getLinks().get(str);
                if (expandSelectTreeNode2 != null) {
                    writer.append('\n');
                    appendExpandSelect(expandSelectTreeNode2, writer);
                }
                writer.append("</li>\n");
            }
        }
        writer.append("</ul>\n");
    }
}
