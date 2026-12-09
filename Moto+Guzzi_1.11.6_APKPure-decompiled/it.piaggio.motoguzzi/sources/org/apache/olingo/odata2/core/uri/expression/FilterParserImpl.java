package org.apache.olingo.odata2.core.uri.expression;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.EdmComplexType;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmMultiplicity;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.api.edm.EdmStructuralType;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.edm.EdmTypeKind;
import org.apache.olingo.odata2.api.edm.EdmTyped;
import org.apache.olingo.odata2.api.uri.expression.BinaryExpression;
import org.apache.olingo.odata2.api.uri.expression.BinaryOperator;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionParserException;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;
import org.apache.olingo.odata2.api.uri.expression.MethodExpression;
import org.apache.olingo.odata2.api.uri.expression.MethodOperator;
import org.apache.olingo.odata2.api.uri.expression.UnaryExpression;
import org.apache.olingo.odata2.api.uri.expression.UnaryOperator;
import org.apache.olingo.odata2.core.edm.EdmBoolean;
import org.apache.olingo.odata2.core.edm.EdmSimpleTypeFacadeImpl;

/* JADX INFO: loaded from: classes5.dex */
public class FilterParserImpl implements FilterParser {
    protected static Map<String, InfoBinaryOperator> availableBinaryOperators;
    protected static Map<String, InfoMethod> availableMethods;
    protected static Map<String, InfoUnaryOperator> availableUnaryOperators;
    protected String curExpression;
    protected EdmEntityType resourceEntityType;
    protected TokenList tokenList = null;

    static {
        initAvailTables();
    }

    public FilterParserImpl(EdmEntityType edmEntityType) {
        this.resourceEntityType = edmEntityType;
    }

    @Override // org.apache.olingo.odata2.core.uri.expression.FilterParser
    public FilterExpression parseFilterString(String str) throws ExpressionParserInternalError, ExpressionParserException {
        return parseFilterString(str, false);
    }

    public FilterExpression parseFilterString(String str, boolean z) throws ExpressionParserInternalError, ExpressionParserException {
        this.curExpression = str;
        try {
            TokenList tokenList = new Tokenizer(str).tokenize();
            this.tokenList = tokenList;
            if (!tokenList.hasTokens()) {
                return new FilterExpressionImpl(str);
            }
            try {
                CommonExpression elements = readElements(readElement(null), 0);
                if (this.tokenList.tokenCount() > this.tokenList.currentToken) {
                    TokenList tokenList2 = this.tokenList;
                    throw FilterParserExceptionImpl.createINVALID_TRAILING_TOKEN_DETECTED_AFTER_PARSING(tokenList2.elementAt(tokenList2.currentToken), str);
                }
                if (z && elements.getEdmType() != null && elements.getEdmType() != EdmSimpleTypeKind.Boolean.getEdmSimpleTypeInstance()) {
                    throw FilterParserExceptionImpl.createTYPE_EXPECTED_AT(EdmBoolean.getInstance(), elements.getEdmType(), 1, this.curExpression);
                }
                return new FilterExpressionImpl(str, elements);
            } catch (ExpressionParserException e) {
                e.setFilterTree(new FilterExpressionImpl(str));
                throw e;
            }
        } catch (TokenizerException e2) {
            throw FilterParserExceptionImpl.createERROR_IN_TOKENIZER(e2, this.curExpression);
        }
    }

    protected CommonExpression readElements(CommonExpression commonExpression, int i) throws ExpressionParserInternalError, ExpressionParserException {
        BinaryExpression binaryExpressionImpl;
        ActualBinaryOperator binaryOperator = readBinaryOperator();
        CommonExpression commonExpression2 = commonExpression;
        while (binaryOperator != null && binaryOperator.getOP().getPriority() >= i) {
            this.tokenList.next();
            CommonExpression element = readElement(commonExpression2, binaryOperator);
            if (element == null) {
                throw FilterParserExceptionImpl.createEXPRESSION_EXPECTED_AFTER_POS(binaryOperator.getToken().getPosition() + binaryOperator.getToken().getUriLiteral().length(), this.curExpression);
            }
            ActualBinaryOperator binaryOperator2 = readBinaryOperator();
            while (binaryOperator2 != null && binaryOperator2.getOP().getPriority() > binaryOperator.getOP().getPriority()) {
                element = readElements(element, binaryOperator2.getOP().getPriority());
                binaryOperator2 = readBinaryOperator();
            }
            if (binaryOperator.getOP().getOperator() == BinaryOperator.PROPERTY_ACCESS) {
                binaryExpressionImpl = new MemberExpressionImpl(commonExpression2, element);
            } else {
                binaryExpressionImpl = new BinaryExpressionImpl(binaryOperator.getOP(), commonExpression2, element, binaryOperator.getToken());
            }
            try {
                validateBinaryOperatorTypes(binaryExpressionImpl);
                binaryOperator = readBinaryOperator();
                commonExpression2 = binaryExpressionImpl;
            } catch (ExpressionParserException e) {
                e.setFilterTree(binaryExpressionImpl);
                throw e;
            }
        }
        if (this.tokenList.lookToken() != null && commonExpression2.getKind() == ExpressionKind.PROPERTY && this.tokenList.lookToken().getKind() == TokenKind.OPENPAREN) {
            throw FilterParserExceptionImpl.createINVALID_METHOD_CALL(commonExpression2, this.tokenList.lookPrevToken(), this.curExpression);
        }
        return commonExpression2;
    }

    protected CommonExpression readParenthesis() throws ExpressionParserInternalError, ExpressionParserException {
        Token tokenExpectToken = this.tokenList.expectToken(TokenKind.OPENPAREN, true);
        CommonExpression elements = readElements(readElement(null), 0);
        try {
            this.tokenList.expectToken(TokenKind.CLOSEPAREN);
            return elements;
        } catch (TokenizerExpectError e) {
            throw FilterParserExceptionImpl.createMISSING_CLOSING_PARENTHESIS(tokenExpectToken.getPosition(), this.curExpression, e);
        }
    }

    protected MethodExpression readParameters(InfoMethod infoMethod, MethodExpressionImpl methodExpressionImpl, Token token) throws ExpressionParserInternalError, ExpressionParserException {
        Token tokenExpectToken = this.tokenList.expectToken(TokenKind.OPENPAREN, true);
        Token tokenLookToken = this.tokenList.lookToken();
        if (tokenLookToken == null) {
            throw FilterParserExceptionImpl.createEXPRESSION_EXPECTED_AFTER_POS(tokenExpectToken, this.curExpression);
        }
        boolean z = false;
        boolean z2 = true;
        while (tokenLookToken.getKind() != TokenKind.CLOSEPAREN) {
            if (!z2) {
                throw FilterParserExceptionImpl.createCOMMA_OR_CLOSING_PARENTHESIS_EXPECTED_AFTER_POS(this.tokenList.lookPrevToken(), this.curExpression);
            }
            CommonExpression element = readElement(null);
            if (element != null) {
                element = readElements(element, 0);
            }
            if (element == null && z) {
                throw FilterParserExceptionImpl.createEXPRESSION_EXPECTED_AFTER_POS(tokenLookToken, this.curExpression);
            }
            if (element != null) {
                methodExpressionImpl.appendParameter(element);
            }
            tokenLookToken = this.tokenList.lookToken();
            if (tokenLookToken == null) {
                throw FilterParserExceptionImpl.createCOMMA_OR_CLOSING_PARENTHESIS_EXPECTED_AFTER_POS(this.tokenList.lookPrevToken(), this.curExpression);
            }
            if (tokenLookToken.getKind() != TokenKind.COMMA) {
                z2 = false;
            } else {
                if (element == null) {
                    throw FilterParserExceptionImpl.createEXPRESSION_EXPECTED_AT_POS(tokenLookToken, this.curExpression);
                }
                this.tokenList.expectToken(",", true);
                z2 = true;
                z = true;
            }
        }
        this.tokenList.expectToken(TokenKind.CLOSEPAREN, true);
        int size = methodExpressionImpl.getParameters().size();
        if (infoMethod.getMinParameter() > -1 && size < infoMethod.getMinParameter()) {
            throw FilterParserExceptionImpl.createMETHOD_WRONG_ARG_COUNT(methodExpressionImpl, token, this.curExpression);
        }
        if (infoMethod.getMaxParameter() <= -1 || size <= infoMethod.getMaxParameter()) {
            return methodExpressionImpl;
        }
        throw FilterParserExceptionImpl.createMETHOD_WRONG_ARG_COUNT(methodExpressionImpl, token, this.curExpression);
    }

    protected CommonExpression readElement(CommonExpression commonExpression) throws ExpressionParserInternalError, ExpressionParserException {
        return readElement(commonExpression, null);
    }

    protected CommonExpression readElement(CommonExpression commonExpression, ActualBinaryOperator actualBinaryOperator) throws ExpressionParserInternalError, ExpressionParserException {
        Token tokenLookToken = this.tokenList.lookToken();
        if (tokenLookToken == null) {
            return null;
        }
        int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$expression$TokenKind[tokenLookToken.getKind().ordinal()];
        if (i == 1) {
            return readParenthesis();
        }
        if (i == 2 || i == 3) {
            return null;
        }
        InfoUnaryOperator infoUnaryOperatorIsUnaryOperator = isUnaryOperator(tokenLookToken);
        if (infoUnaryOperatorIsUnaryOperator != null) {
            return readUnaryoperator(tokenLookToken, infoUnaryOperatorIsUnaryOperator);
        }
        Token tokenExpectToken = this.tokenList.expectToken(tokenLookToken.getUriLiteral(), true);
        InfoMethod infoMethodIsMethod = isMethod(tokenExpectToken, this.tokenList.lookToken());
        if (infoMethodIsMethod != null) {
            return readMethod(tokenExpectToken, infoMethodIsMethod);
        }
        if (tokenExpectToken.getKind() == TokenKind.SIMPLE_TYPE) {
            return new LiteralExpressionImpl(tokenExpectToken.getUriLiteral(), tokenExpectToken.getJavaLiteral());
        }
        if (tokenExpectToken.getKind() == TokenKind.LITERAL) {
            PropertyExpressionImpl propertyExpressionImpl = new PropertyExpressionImpl(tokenExpectToken.getUriLiteral(), tokenExpectToken.getJavaLiteral());
            validateEdmProperty(commonExpression, propertyExpressionImpl, tokenExpectToken, actualBinaryOperator);
            return propertyExpressionImpl;
        }
        throw ExpressionParserInternalError.createCOMMON();
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.uri.expression.FilterParserImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$core$uri$expression$TokenKind;

        static {
            int[] iArr = new int[TokenKind.values().length];
            $SwitchMap$org$apache$olingo$odata2$core$uri$expression$TokenKind = iArr;
            try {
                iArr[TokenKind.OPENPAREN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$expression$TokenKind[TokenKind.CLOSEPAREN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$expression$TokenKind[TokenKind.COMMA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected CommonExpression readUnaryoperator(Token token, InfoUnaryOperator infoUnaryOperator) throws ExpressionParserInternalError, ExpressionParserException {
        this.tokenList.expectToken(token.getUriLiteral(), true);
        UnaryExpressionImpl unaryExpressionImpl = new UnaryExpressionImpl(infoUnaryOperator, readElement(null));
        validateUnaryOperatorTypes(unaryExpressionImpl);
        return unaryExpressionImpl;
    }

    protected CommonExpression readMethod(Token token, InfoMethod infoMethod) throws ExpressionParserInternalError, ExpressionParserException {
        MethodExpressionImpl methodExpressionImpl = new MethodExpressionImpl(infoMethod);
        readParameters(infoMethod, methodExpressionImpl, token);
        validateMethodTypes(methodExpressionImpl, token);
        return methodExpressionImpl;
    }

    protected ActualBinaryOperator readBinaryOperator() {
        Token tokenLookToken = this.tokenList.lookToken();
        if (tokenLookToken == null) {
            return null;
        }
        InfoBinaryOperator infoBinaryOperator = ((tokenLookToken.getKind() == TokenKind.SYMBOL && "/".equals(tokenLookToken.getUriLiteral())) || tokenLookToken.getKind() == TokenKind.LITERAL) ? availableBinaryOperators.get(tokenLookToken.getUriLiteral()) : null;
        if (infoBinaryOperator == null) {
            return null;
        }
        return new ActualBinaryOperator(infoBinaryOperator, tokenLookToken);
    }

    protected InfoUnaryOperator isUnaryOperator(Token token) {
        if (token.getKind() == TokenKind.LITERAL || token.getKind() == TokenKind.SYMBOL) {
            return availableUnaryOperators.get(token.getUriLiteral());
        }
        return null;
    }

    protected InfoMethod isMethod(Token token, Token token2) {
        if (token2 == null || token2.getKind() != TokenKind.OPENPAREN) {
            return null;
        }
        return availableMethods.get(token.getUriLiteral());
    }

    protected void validateEdmProperty(CommonExpression commonExpression, PropertyExpressionImpl propertyExpressionImpl, Token token, ActualBinaryOperator actualBinaryOperator) throws ExpressionParserInternalError, ExpressionParserException {
        EdmEntityType edmEntityType = this.resourceEntityType;
        if (edmEntityType == null) {
            return;
        }
        if (commonExpression == null) {
            validateEdmPropertyOfStructuredType(edmEntityType, propertyExpressionImpl, token);
            return;
        }
        EdmType edmType = commonExpression.getEdmType();
        if (actualBinaryOperator != null && actualBinaryOperator.operator.getOperator() != BinaryOperator.PROPERTY_ACCESS) {
            validateEdmPropertyOfStructuredType(this.resourceEntityType, propertyExpressionImpl, token);
            return;
        }
        if (commonExpression.getKind() != ExpressionKind.PROPERTY && commonExpression.getKind() != ExpressionKind.MEMBER) {
            if (actualBinaryOperator != null) {
                throw FilterParserExceptionImpl.createLEFT_SIDE_NOT_A_PROPERTY(actualBinaryOperator.token, this.curExpression);
            }
            throw ExpressionParserInternalError.createCOMMON();
        }
        if (edmType instanceof EdmEntityType) {
            validateEdmPropertyOfStructuredType((EdmStructuralType) edmType, propertyExpressionImpl, token);
        } else {
            if (edmType instanceof EdmComplexType) {
                validateEdmPropertyOfStructuredType((EdmStructuralType) edmType, propertyExpressionImpl, token);
                return;
            }
            throw FilterParserExceptionImpl.createLEFT_SIDE_NOT_STRUCTURAL_TYPE(edmType, propertyExpressionImpl, token, this.curExpression);
        }
    }

    protected void validateEdmPropertyOfStructuredType(EdmStructuralType edmStructuralType, PropertyExpressionImpl propertyExpressionImpl, Token token) throws ExpressionParserInternalError, ExpressionParserException {
        try {
            String uriLiteral = propertyExpressionImpl.getUriLiteral();
            EdmTyped property = edmStructuralType.getProperty(uriLiteral);
            if (property != null) {
                propertyExpressionImpl.setEdmProperty(property);
                propertyExpressionImpl.setEdmType(property.getType());
                if (isLastFilterElement(uriLiteral) && property.getMultiplicity() == EdmMultiplicity.MANY) {
                    throw new ExpressionParserException(ExpressionParserException.INVALID_MULTIPLICITY.create().addContent(uriLiteral).addContent(Integer.valueOf(token.getPosition() + 1)));
                }
                return;
            }
            throw FilterParserExceptionImpl.createPROPERTY_NAME_NOT_FOUND_IN_TYPE(edmStructuralType, propertyExpressionImpl, token, this.curExpression);
        } catch (EdmException e) {
            throw ExpressionParserInternalError.createERROR_ACCESSING_EDM(e);
        }
    }

    private boolean isLastFilterElement(String str) {
        return this.curExpression.contains(str + " ");
    }

    protected void validateUnaryOperatorTypes(UnaryExpression unaryExpression) throws ExpressionParserInternalError {
        InfoUnaryOperator infoUnaryOperator = availableUnaryOperators.get(unaryExpression.getOperator().toUriLiteral());
        EdmType edmType = unaryExpression.getOperand().getEdmType();
        if (edmType == null && this.resourceEntityType == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(edmType);
        ParameterSet parameterSetValidateParameterSet = infoUnaryOperator.validateParameterSet(arrayList);
        if (parameterSetValidateParameterSet != null) {
            unaryExpression.setEdmType(parameterSetValidateParameterSet.getReturnType());
        }
    }

    protected void validateBinaryOperatorTypes(BinaryExpression binaryExpression) throws ExpressionParserInternalError, ExpressionParserException {
        InfoBinaryOperator infoBinaryOperator = availableBinaryOperators.get(binaryExpression.getOperator().toUriLiteral());
        ArrayList arrayList = new ArrayList();
        EdmType edmType = binaryExpression.getLeftOperand().getEdmType();
        if (edmType == null && this.resourceEntityType == null) {
            return;
        }
        arrayList.add(edmType);
        EdmType edmType2 = binaryExpression.getRightOperand().getEdmType();
        if (edmType2 == null && this.resourceEntityType == null) {
            return;
        }
        arrayList.add(edmType2);
        if ("Equality".equals(infoBinaryOperator.getCategory()) && ((edmType != null && edmType.getKind() == EdmTypeKind.ENTITY && edmType2 == EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Null)) || (edmType == EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Null) && edmType2 != null && edmType2.getKind() == EdmTypeKind.ENTITY))) {
            binaryExpression.setEdmType(EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Boolean));
            return;
        }
        ParameterSet parameterSetValidateParameterSet = infoBinaryOperator.validateParameterSet(arrayList);
        if (parameterSetValidateParameterSet == null) {
            throw FilterParserExceptionImpl.createINVALID_TYPES_FOR_BINARY_OPERATOR(binaryExpression.getOperator(), binaryExpression.getLeftOperand().getEdmType(), binaryExpression.getRightOperand().getEdmType(), ((BinaryExpressionImpl) binaryExpression).getToken(), this.curExpression);
        }
        binaryExpression.setEdmType(parameterSetValidateParameterSet.getReturnType());
    }

    protected void validateMethodTypes(MethodExpression methodExpression, Token token) throws ExpressionParserInternalError, ExpressionParserException {
        InfoMethod infoMethod = availableMethods.get(methodExpression.getUriLiteral());
        ArrayList arrayList = new ArrayList();
        if (methodExpression.getParameters().isEmpty()) {
            return;
        }
        for (CommonExpression commonExpression : methodExpression.getParameters()) {
            if (commonExpression.getEdmType() == null && this.resourceEntityType == null) {
                return;
            } else {
                arrayList.add(commonExpression.getEdmType());
            }
        }
        ParameterSet parameterSetValidateParameterSet = infoMethod.validateParameterSet(arrayList);
        if (parameterSetValidateParameterSet == null) {
            throw FilterParserExceptionImpl.createMETHOD_WRONG_INPUT_TYPE((MethodExpressionImpl) methodExpression, token, this.curExpression);
        }
        methodExpression.setEdmType(parameterSetValidateParameterSet.getReturnType());
    }

    static void initAvailTables() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        EdmSimpleType edmSimpleType = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Boolean);
        EdmSimpleType edmSimpleType2 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.SByte);
        EdmSimpleType edmSimpleType3 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Byte);
        EdmSimpleType edmSimpleType4 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Int16);
        EdmSimpleType edmSimpleType5 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Int32);
        EdmSimpleType edmSimpleType6 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Int64);
        EdmSimpleType edmSimpleType7 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Single);
        EdmSimpleType edmSimpleType8 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Double);
        EdmSimpleType edmSimpleType9 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Decimal);
        EdmSimpleType edmSimpleType10 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.String);
        EdmSimpleType edmSimpleType11 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Time);
        EdmSimpleType edmSimpleType12 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.DateTime);
        EdmSimpleType edmSimpleType13 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.DateTimeOffset);
        EdmSimpleType edmSimpleType14 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Guid);
        EdmSimpleType edmSimpleType15 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Binary);
        EdmSimpleType edmSimpleType16 = EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Null);
        map.put("/", new InfoBinaryOperator(BinaryOperator.PROPERTY_ACCESS, "Primary", 100, new ParameterSetCombination.PSCReturnTypeEqLastParameter()));
        ParameterSetCombination.PSCflex pSCflex = new ParameterSetCombination.PSCflex();
        pSCflex.add(new ParameterSet(edmSimpleType2, edmSimpleType2, edmSimpleType2));
        pSCflex.add(new ParameterSet(edmSimpleType3, edmSimpleType3, edmSimpleType3));
        pSCflex.add(new ParameterSet(edmSimpleType4, edmSimpleType4, edmSimpleType4));
        pSCflex.add(new ParameterSet(edmSimpleType5, edmSimpleType5, edmSimpleType5));
        pSCflex.add(new ParameterSet(edmSimpleType6, edmSimpleType6, edmSimpleType6));
        pSCflex.add(new ParameterSet(edmSimpleType7, edmSimpleType7, edmSimpleType7));
        pSCflex.add(new ParameterSet(edmSimpleType8, edmSimpleType8, edmSimpleType8));
        pSCflex.add(new ParameterSet(edmSimpleType9, edmSimpleType9, edmSimpleType9));
        pSCflex.add(new ParameterSet(edmSimpleType2, edmSimpleType2, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType2, edmSimpleType16, edmSimpleType2));
        pSCflex.add(new ParameterSet(edmSimpleType3, edmSimpleType3, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType3, edmSimpleType16, edmSimpleType3));
        pSCflex.add(new ParameterSet(edmSimpleType4, edmSimpleType4, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType4, edmSimpleType16, edmSimpleType4));
        pSCflex.add(new ParameterSet(edmSimpleType5, edmSimpleType5, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType5, edmSimpleType16, edmSimpleType5));
        pSCflex.add(new ParameterSet(edmSimpleType6, edmSimpleType6, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType6, edmSimpleType16, edmSimpleType6));
        pSCflex.add(new ParameterSet(edmSimpleType7, edmSimpleType7, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType7, edmSimpleType16, edmSimpleType7));
        pSCflex.add(new ParameterSet(edmSimpleType8, edmSimpleType8, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType8, edmSimpleType16, edmSimpleType8));
        pSCflex.add(new ParameterSet(edmSimpleType9, edmSimpleType9, edmSimpleType16));
        pSCflex.add(new ParameterSet(edmSimpleType9, edmSimpleType16, edmSimpleType9));
        map.put(BinaryOperator.MUL.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.MUL, "Multiplicative", 60, pSCflex));
        map.put(BinaryOperator.DIV.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.DIV, "Multiplicative", 60, pSCflex));
        map.put(BinaryOperator.MODULO.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.MODULO, "Multiplicative", 60, pSCflex));
        ParameterSetCombination.PSCflex pSCflex2 = new ParameterSetCombination.PSCflex();
        pSCflex2.add(new ParameterSet(edmSimpleType2, edmSimpleType2, edmSimpleType2));
        pSCflex2.add(new ParameterSet(edmSimpleType3, edmSimpleType3, edmSimpleType3));
        pSCflex2.add(new ParameterSet(edmSimpleType4, edmSimpleType4, edmSimpleType4));
        pSCflex2.add(new ParameterSet(edmSimpleType5, edmSimpleType5, edmSimpleType5));
        pSCflex2.add(new ParameterSet(edmSimpleType6, edmSimpleType6, edmSimpleType6));
        pSCflex2.add(new ParameterSet(edmSimpleType7, edmSimpleType7, edmSimpleType7));
        pSCflex2.add(new ParameterSet(edmSimpleType8, edmSimpleType8, edmSimpleType8));
        pSCflex2.add(new ParameterSet(edmSimpleType9, edmSimpleType9, edmSimpleType9));
        pSCflex2.add(new ParameterSet(edmSimpleType2, edmSimpleType2, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType2, edmSimpleType16, edmSimpleType2));
        pSCflex2.add(new ParameterSet(edmSimpleType3, edmSimpleType3, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType3, edmSimpleType16, edmSimpleType3));
        pSCflex2.add(new ParameterSet(edmSimpleType4, edmSimpleType4, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType4, edmSimpleType16, edmSimpleType4));
        pSCflex2.add(new ParameterSet(edmSimpleType5, edmSimpleType5, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType5, edmSimpleType16, edmSimpleType5));
        pSCflex2.add(new ParameterSet(edmSimpleType6, edmSimpleType6, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType6, edmSimpleType16, edmSimpleType6));
        pSCflex2.add(new ParameterSet(edmSimpleType7, edmSimpleType7, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType7, edmSimpleType16, edmSimpleType7));
        pSCflex2.add(new ParameterSet(edmSimpleType8, edmSimpleType8, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType8, edmSimpleType16, edmSimpleType8));
        pSCflex2.add(new ParameterSet(edmSimpleType9, edmSimpleType9, edmSimpleType16));
        pSCflex2.add(new ParameterSet(edmSimpleType9, edmSimpleType16, edmSimpleType9));
        map.put(BinaryOperator.ADD.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.ADD, "Additive", 50, pSCflex2));
        map.put(BinaryOperator.SUB.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.SUB, "Additive", 50, pSCflex2));
        ParameterSetCombination.PSCflex pSCflex3 = new ParameterSetCombination.PSCflex();
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType10, edmSimpleType10));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType11, edmSimpleType11));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType12, edmSimpleType12));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType13, edmSimpleType13));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType14, edmSimpleType14));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType2, edmSimpleType2));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType3, edmSimpleType3));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType4, edmSimpleType4));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType5, edmSimpleType5));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType6, edmSimpleType6));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType7, edmSimpleType7));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType8, edmSimpleType8));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType9, edmSimpleType9));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType15, edmSimpleType15));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType10, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType10));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType11, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType11));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType12, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType12));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType13, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType13));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType14, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType14));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType2, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType2));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType3, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType3));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType4, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType4));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType5, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType5));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType6, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType6));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType7, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType7));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType8, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType8));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType9, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType9));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType15, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType15));
        map.put(BinaryOperator.LT.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.LT, "Relational", 40, pSCflex3));
        map.put(BinaryOperator.GT.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.GT, "Relational", 40, pSCflex3));
        map.put(BinaryOperator.GE.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.GE, "Relational", 40, pSCflex3));
        map.put(BinaryOperator.LE.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.LE, "Relational", 40, pSCflex3));
        pSCflex3.addFirst(new ParameterSet(edmSimpleType, edmSimpleType, edmSimpleType));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType, edmSimpleType16));
        pSCflex3.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType));
        map.put(BinaryOperator.EQ.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.EQ, "Equality", 30, pSCflex3));
        map.put(BinaryOperator.NE.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.NE, "Equality", 30, pSCflex3));
        ParameterSetCombination.PSCflex pSCflex4 = new ParameterSetCombination.PSCflex();
        pSCflex4.add(new ParameterSet(edmSimpleType, edmSimpleType, edmSimpleType));
        pSCflex4.add(new ParameterSet(edmSimpleType, edmSimpleType, edmSimpleType16));
        pSCflex4.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType));
        map.put(BinaryOperator.AND.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.AND, "Conditional", 20, pSCflex4));
        ParameterSetCombination.PSCflex pSCflex5 = new ParameterSetCombination.PSCflex();
        pSCflex5.add(new ParameterSet(edmSimpleType, edmSimpleType, edmSimpleType));
        pSCflex5.add(new ParameterSet(edmSimpleType, edmSimpleType, edmSimpleType16));
        pSCflex5.add(new ParameterSet(edmSimpleType, edmSimpleType16, edmSimpleType));
        map.put(BinaryOperator.OR.toUriLiteral(), new InfoBinaryOperator(BinaryOperator.OR, "Conditional", 10, pSCflex5));
        ParameterSetCombination.PSCflex pSCflex6 = new ParameterSetCombination.PSCflex();
        pSCflex6.add(new ParameterSet(edmSimpleType, edmSimpleType10, edmSimpleType10));
        map2.put(MethodOperator.ENDSWITH.toUriLiteral(), new InfoMethod(MethodOperator.ENDSWITH, 2, 2, pSCflex6));
        ParameterSetCombination.PSCflex pSCflex7 = new ParameterSetCombination.PSCflex();
        pSCflex7.add(new ParameterSet(edmSimpleType5, edmSimpleType10, edmSimpleType10));
        map2.put(MethodOperator.INDEXOF.toUriLiteral(), new InfoMethod(MethodOperator.INDEXOF, 2, 2, pSCflex7));
        ParameterSetCombination.PSCflex pSCflex8 = new ParameterSetCombination.PSCflex();
        pSCflex8.add(new ParameterSet(edmSimpleType, edmSimpleType10, edmSimpleType10));
        map2.put(MethodOperator.STARTSWITH.toUriLiteral(), new InfoMethod(MethodOperator.STARTSWITH, 2, 2, pSCflex8));
        ParameterSetCombination.PSCflex pSCflex9 = new ParameterSetCombination.PSCflex();
        pSCflex9.add(new ParameterSet(edmSimpleType10, edmSimpleType10));
        map2.put(MethodOperator.TOLOWER.toUriLiteral(), new InfoMethod(MethodOperator.TOLOWER, pSCflex9));
        ParameterSetCombination.PSCflex pSCflex10 = new ParameterSetCombination.PSCflex();
        pSCflex10.add(new ParameterSet(edmSimpleType10, edmSimpleType10));
        map2.put(MethodOperator.TOUPPER.toUriLiteral(), new InfoMethod(MethodOperator.TOUPPER, pSCflex10));
        ParameterSetCombination.PSCflex pSCflex11 = new ParameterSetCombination.PSCflex();
        pSCflex11.add(new ParameterSet(edmSimpleType10, edmSimpleType10));
        map2.put(MethodOperator.TRIM.toUriLiteral(), new InfoMethod(MethodOperator.TRIM, pSCflex11));
        ParameterSetCombination.PSCflex pSCflex12 = new ParameterSetCombination.PSCflex();
        pSCflex12.add(new ParameterSet(edmSimpleType10, edmSimpleType10, edmSimpleType5));
        pSCflex12.add(new ParameterSet(edmSimpleType10, edmSimpleType10, edmSimpleType5, edmSimpleType5));
        map2.put(MethodOperator.SUBSTRING.toUriLiteral(), new InfoMethod(MethodOperator.SUBSTRING, 1, -1, pSCflex12));
        ParameterSetCombination.PSCflex pSCflex13 = new ParameterSetCombination.PSCflex();
        pSCflex13.add(new ParameterSet(edmSimpleType, edmSimpleType10, edmSimpleType10));
        map2.put(MethodOperator.SUBSTRINGOF.toUriLiteral(), new InfoMethod(MethodOperator.SUBSTRINGOF, 1, -1, pSCflex13));
        ParameterSetCombination.PSCflex pSCflex14 = new ParameterSetCombination.PSCflex();
        pSCflex14.add(new ParameterSet(edmSimpleType10, edmSimpleType10, edmSimpleType10).setFurtherType(edmSimpleType10));
        map2.put(MethodOperator.CONCAT.toUriLiteral(), new InfoMethod(MethodOperator.CONCAT, 2, -1, pSCflex14));
        ParameterSetCombination.PSCflex pSCflex15 = new ParameterSetCombination.PSCflex();
        pSCflex15.add(new ParameterSet(edmSimpleType5, edmSimpleType10));
        map2.put(MethodOperator.LENGTH.toUriLiteral(), new InfoMethod(MethodOperator.LENGTH, pSCflex15));
        ParameterSetCombination.PSCflex pSCflex16 = new ParameterSetCombination.PSCflex();
        pSCflex16.add(new ParameterSet(edmSimpleType5, edmSimpleType12));
        map2.put(MethodOperator.YEAR.toUriLiteral(), new InfoMethod(MethodOperator.YEAR, pSCflex16));
        ParameterSetCombination.PSCflex pSCflex17 = new ParameterSetCombination.PSCflex();
        pSCflex17.add(new ParameterSet(edmSimpleType5, edmSimpleType12));
        map2.put(MethodOperator.MONTH.toUriLiteral(), new InfoMethod(MethodOperator.MONTH, pSCflex17));
        ParameterSetCombination.PSCflex pSCflex18 = new ParameterSetCombination.PSCflex();
        pSCflex18.add(new ParameterSet(edmSimpleType5, edmSimpleType12));
        map2.put(MethodOperator.DAY.toUriLiteral(), new InfoMethod(MethodOperator.DAY, pSCflex18));
        ParameterSetCombination.PSCflex pSCflex19 = new ParameterSetCombination.PSCflex();
        pSCflex19.add(new ParameterSet(edmSimpleType5, edmSimpleType12));
        pSCflex19.add(new ParameterSet(edmSimpleType5, edmSimpleType11));
        pSCflex19.add(new ParameterSet(edmSimpleType5, edmSimpleType13));
        map2.put(MethodOperator.HOUR.toUriLiteral(), new InfoMethod(MethodOperator.HOUR, pSCflex19));
        ParameterSetCombination.PSCflex pSCflex20 = new ParameterSetCombination.PSCflex();
        pSCflex20.add(new ParameterSet(edmSimpleType5, edmSimpleType12));
        pSCflex20.add(new ParameterSet(edmSimpleType5, edmSimpleType11));
        pSCflex20.add(new ParameterSet(edmSimpleType5, edmSimpleType13));
        map2.put(MethodOperator.MINUTE.toUriLiteral(), new InfoMethod(MethodOperator.MINUTE, pSCflex20));
        ParameterSetCombination.PSCflex pSCflex21 = new ParameterSetCombination.PSCflex();
        pSCflex21.add(new ParameterSet(edmSimpleType5, edmSimpleType12));
        pSCflex21.add(new ParameterSet(edmSimpleType5, edmSimpleType11));
        pSCflex21.add(new ParameterSet(edmSimpleType5, edmSimpleType13));
        map2.put(MethodOperator.SECOND.toUriLiteral(), new InfoMethod(MethodOperator.SECOND, pSCflex21));
        ParameterSetCombination.PSCflex pSCflex22 = new ParameterSetCombination.PSCflex();
        pSCflex22.add(new ParameterSet(edmSimpleType9, edmSimpleType9));
        pSCflex22.add(new ParameterSet(edmSimpleType8, edmSimpleType8));
        map2.put(MethodOperator.ROUND.toUriLiteral(), new InfoMethod(MethodOperator.ROUND, pSCflex22));
        ParameterSetCombination.PSCflex pSCflex23 = new ParameterSetCombination.PSCflex();
        pSCflex23.add(new ParameterSet(edmSimpleType9, edmSimpleType9));
        pSCflex23.add(new ParameterSet(edmSimpleType8, edmSimpleType8));
        map2.put(MethodOperator.CEILING.toUriLiteral(), new InfoMethod(MethodOperator.CEILING, pSCflex23));
        ParameterSetCombination.PSCflex pSCflex24 = new ParameterSetCombination.PSCflex();
        pSCflex24.add(new ParameterSet(edmSimpleType9, edmSimpleType9));
        pSCflex24.add(new ParameterSet(edmSimpleType8, edmSimpleType8));
        map2.put(MethodOperator.FLOOR.toUriLiteral(), new InfoMethod(MethodOperator.FLOOR, pSCflex24));
        ParameterSetCombination.PSCflex pSCflex25 = new ParameterSetCombination.PSCflex();
        pSCflex25.add(new ParameterSet(edmSimpleType2, edmSimpleType2));
        pSCflex25.add(new ParameterSet(edmSimpleType3, edmSimpleType3));
        pSCflex25.add(new ParameterSet(edmSimpleType4, edmSimpleType4));
        pSCflex25.add(new ParameterSet(edmSimpleType5, edmSimpleType5));
        pSCflex25.add(new ParameterSet(edmSimpleType6, edmSimpleType6));
        pSCflex25.add(new ParameterSet(edmSimpleType7, edmSimpleType7));
        pSCflex25.add(new ParameterSet(edmSimpleType8, edmSimpleType8));
        pSCflex25.add(new ParameterSet(edmSimpleType9, edmSimpleType9));
        pSCflex25.add(new ParameterSet(edmSimpleType16, edmSimpleType16));
        map3.put(UnaryOperator.MINUS.toUriLiteral(), new InfoUnaryOperator(UnaryOperator.MINUS, "minus", pSCflex25));
        ParameterSetCombination.PSCflex pSCflex26 = new ParameterSetCombination.PSCflex();
        pSCflex26.add(new ParameterSet(edmSimpleType, edmSimpleType));
        pSCflex26.add(new ParameterSet(edmSimpleType16, edmSimpleType16));
        map3.put(UnaryOperator.NOT.toUriLiteral(), new InfoUnaryOperator(UnaryOperator.NOT, "not", pSCflex26));
        availableBinaryOperators = Collections.unmodifiableMap(map);
        availableMethods = Collections.unmodifiableMap(map2);
        availableUnaryOperators = Collections.unmodifiableMap(map3);
    }
}
