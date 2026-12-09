package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmStructuralType;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.uri.expression.BinaryOperator;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionParserException;
import org.apache.olingo.odata2.api.uri.expression.PropertyExpression;

/* JADX INFO: loaded from: classes5.dex */
public class FilterParserExceptionImpl extends ExpressionParserException {
    private static final long serialVersionUID = 77;

    public static ExpressionParserException createERROR_IN_TOKENIZER(TokenizerException tokenizerException, String str) {
        Token token = tokenizerException.getToken();
        MessageReference messageReferenceCreate = ExpressionParserException.ERROR_IN_TOKENIZER.create();
        messageReferenceCreate.addContent(token.getUriLiteral());
        messageReferenceCreate.addContent(Integer.toString(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate, tokenizerException);
    }

    public static ExpressionParserException createINVALID_TRAILING_TOKEN_DETECTED_AFTER_PARSING(Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.INVALID_TRAILING_TOKEN_DETECTED_AFTER_PARSING.create();
        messageReferenceCreate.addContent(token.getUriLiteral());
        messageReferenceCreate.addContent(Integer.toString(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createEXPRESSION_EXPECTED_AFTER_POS(Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.EXPRESSION_EXPECTED_AFTER_POS.create();
        messageReferenceCreate.addContent(Integer.toString(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createEXPRESSION_EXPECTED_AFTER_POS(int i, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.EXPRESSION_EXPECTED_AFTER_POS.create();
        messageReferenceCreate.addContent(Integer.valueOf(i));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createCOMMA_OR_END_EXPECTED_AT_POS(Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.COMMA_OR_END_EXPECTED_AT_POS.create();
        messageReferenceCreate.addContent(Integer.toString(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createEXPRESSION_EXPECTED_AT_POS(Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.EXPRESSION_EXPECTED_AT_POS.create();
        messageReferenceCreate.addContent(Integer.toString(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createCOMMA_OR_CLOSING_PARENTHESIS_EXPECTED_AFTER_POS(Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.COMMA_OR_CLOSING_PARENTHESIS_EXPECTED_AFTER_POS.create();
        messageReferenceCreate.addContent(Integer.toString(token.getPosition() + token.getUriLiteral().length()));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0118  */
    public static ExpressionParserException createMETHOD_WRONG_ARG_COUNT(MethodExpressionImpl methodExpressionImpl, Token token, String str) {
        MessageReference messageReferenceCreate;
        int minParameter = methodExpressionImpl.getMethodInfo().getMinParameter();
        int maxParameter = methodExpressionImpl.getMethodInfo().getMaxParameter();
        if (minParameter == -1 && maxParameter == -1) {
            messageReferenceCreate = null;
        } else if (minParameter != -1 && maxParameter == -1) {
            messageReferenceCreate = ExpressionParserException.METHOD_WRONG_ARG_X_OR_MORE.create();
            messageReferenceCreate.addContent(methodExpressionImpl.getMethod().toUriLiteral());
            messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
            messageReferenceCreate.addContent(str);
            messageReferenceCreate.addContent(Integer.valueOf(minParameter));
        } else if (minParameter == -1 && maxParameter != -1) {
            MessageReference messageReferenceCreate2 = ExpressionParserException.METHOD_WRONG_ARG_X_OR_LESS.create();
            messageReferenceCreate2.addContent(methodExpressionImpl.getMethod().toUriLiteral());
            messageReferenceCreate2.addContent(Integer.valueOf(token.getPosition() + 1));
            messageReferenceCreate2.addContent(str);
            messageReferenceCreate2.addContent(Integer.valueOf(maxParameter));
            messageReferenceCreate = messageReferenceCreate2;
        } else if (minParameter == -1 || maxParameter == -1) {
            messageReferenceCreate = null;
        } else if (minParameter == maxParameter) {
            messageReferenceCreate = ExpressionParserException.METHOD_WRONG_ARG_EXACT.create();
            messageReferenceCreate.addContent(methodExpressionImpl.getMethod().toUriLiteral());
            messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
            messageReferenceCreate.addContent(str);
            messageReferenceCreate.addContent(Integer.valueOf(minParameter));
        } else {
            MessageReference messageReferenceCreate3 = ExpressionParserException.METHOD_WRONG_ARG_BETWEEN.create();
            messageReferenceCreate3.addContent(methodExpressionImpl.getMethod().toUriLiteral());
            messageReferenceCreate3.addContent(Integer.valueOf(token.getPosition() + 1));
            messageReferenceCreate3.addContent(str);
            messageReferenceCreate3.addContent(Integer.valueOf(minParameter));
            messageReferenceCreate3.addContent(Integer.valueOf(maxParameter));
            messageReferenceCreate = messageReferenceCreate3;
        }
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createMETHOD_WRONG_INPUT_TYPE(MethodExpressionImpl methodExpressionImpl, Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.METHOD_WRONG_INPUT_TYPE.create();
        messageReferenceCreate.addContent(methodExpressionImpl.getMethod().toUriLiteral());
        messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createLEFT_SIDE_NOT_A_PROPERTY(Token token, String str) throws ExpressionParserInternalError {
        MessageReference messageReferenceCreate = ExpressionParserException.LEFT_SIDE_NOT_A_PROPERTY.create();
        messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createLEFT_SIDE_NOT_STRUCTURAL_TYPE(EdmType edmType, PropertyExpressionImpl propertyExpressionImpl, Token token, String str) throws ExpressionParserInternalError {
        MessageReference messageReferenceCreate = ExpressionParserException.LEFT_SIDE_NOT_STRUCTURAL_TYPE.create();
        try {
            messageReferenceCreate.addContent(propertyExpressionImpl.getUriLiteral());
            messageReferenceCreate.addContent(edmType.getNamespace() + Edm.DELIMITER + edmType.getName());
            messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
            messageReferenceCreate.addContent(str);
            return new ExpressionParserException(messageReferenceCreate);
        } catch (EdmException e) {
            throw ExpressionParserInternalError.createERROR_ACCESSING_EDM(e);
        }
    }

    public static ExpressionParserException createPROPERTY_NAME_NOT_FOUND_IN_TYPE(EdmStructuralType edmStructuralType, PropertyExpression propertyExpression, Token token, String str) throws ExpressionParserInternalError {
        MessageReference messageReferenceCreate = ExpressionParserException.PROPERTY_NAME_NOT_FOUND_IN_TYPE.create();
        try {
            messageReferenceCreate.addContent(propertyExpression.getUriLiteral());
            messageReferenceCreate.addContent(edmStructuralType.getNamespace() + Edm.DELIMITER + edmStructuralType.getName());
            messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
            messageReferenceCreate.addContent(str);
            return new ExpressionParserException(messageReferenceCreate);
        } catch (EdmException e) {
            throw ExpressionParserInternalError.createERROR_ACCESSING_EDM(e);
        }
    }

    public static ExpressionParserException createTOKEN_UNDETERMINATED_STRING(int i, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.TOKEN_UNDETERMINATED_STRING.create();
        messageReferenceCreate.addContent(Integer.valueOf(i + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createINVALID_TYPES_FOR_BINARY_OPERATOR(BinaryOperator binaryOperator, EdmType edmType, EdmType edmType2, Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.INVALID_TYPES_FOR_BINARY_OPERATOR.create();
        messageReferenceCreate.addContent(binaryOperator.toUriLiteral());
        try {
            messageReferenceCreate.addContent(edmType.getNamespace() + Edm.DELIMITER + edmType.getName());
        } catch (EdmException unused) {
            messageReferenceCreate.addContent("");
        }
        try {
            messageReferenceCreate.addContent(edmType2.getNamespace() + Edm.DELIMITER + edmType2.getName());
        } catch (EdmException unused2) {
            messageReferenceCreate.addContent("");
        }
        messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createMISSING_CLOSING_PARENTHESIS(int i, String str, TokenizerExpectError tokenizerExpectError) {
        MessageReference messageReferenceCreate = ExpressionParserException.MISSING_CLOSING_PARENTHESIS.create();
        messageReferenceCreate.addContent(Integer.valueOf(i + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate, tokenizerExpectError);
    }

    public static ExpressionParserException createINVALID_SORT_ORDER(Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.INVALID_SORT_ORDER.create();
        messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createINVALID_METHOD_CALL(CommonExpression commonExpression, Token token, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.INVALID_METHOD_CALL.create();
        messageReferenceCreate.addContent(commonExpression.getUriLiteral());
        messageReferenceCreate.addContent(Integer.valueOf(token.getPosition() + 1));
        messageReferenceCreate.addContent(str);
        return new ExpressionParserException(messageReferenceCreate);
    }

    public static ExpressionParserException createTYPE_EXPECTED_AT(EdmType edmType, EdmType edmType2, int i, String str) {
        MessageReference messageReferenceCreate = ExpressionParserException.TYPE_EXPECTED_AT.create();
        try {
            messageReferenceCreate.addContent(edmType.getNamespace() + '.' + edmType.getName());
        } catch (EdmException unused) {
            messageReferenceCreate.addContent("");
        }
        messageReferenceCreate.addContent(Integer.valueOf(i));
        messageReferenceCreate.addContent(str);
        if (edmType2 != null) {
            try {
                messageReferenceCreate.addContent(edmType2.getNamespace() + '.' + edmType2.getName());
            } catch (EdmException unused2) {
                messageReferenceCreate.addContent("");
            }
        } else {
            messageReferenceCreate.addContent("null");
        }
        return new ExpressionParserException(messageReferenceCreate);
    }
}
