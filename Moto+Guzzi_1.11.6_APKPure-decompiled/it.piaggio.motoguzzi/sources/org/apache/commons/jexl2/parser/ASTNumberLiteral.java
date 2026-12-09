package org.apache.commons.jexl2.parser;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class ASTNumberLiteral extends JexlNode implements JexlNode.Literal<Number> {
    Class<?> clazz;
    Number literal;

    @Override // org.apache.commons.jexl2.parser.JexlNode
    protected boolean isConstant(boolean z) {
        return true;
    }

    public ASTNumberLiteral(int i) {
        super(i);
        this.literal = null;
        this.clazz = null;
    }

    public ASTNumberLiteral(Parser parser, int i) {
        super(parser, i);
        this.literal = null;
        this.clazz = null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.apache.commons.jexl2.parser.JexlNode.Literal
    public Number getLiteral() {
        return this.literal;
    }

    @Override // org.apache.commons.jexl2.parser.SimpleNode, org.apache.commons.jexl2.parser.Node
    public Object jjtAccept(ParserVisitor parserVisitor, Object obj) {
        return parserVisitor.visit(this, obj);
    }

    public Class<?> getLiteralClass() {
        return this.clazz;
    }

    public boolean isInteger() {
        return Integer.class.equals(this.clazz);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    public void setNatural(String str) {
        int i;
        Class<Integer> cls;
        Number bigInteger;
        if (str.charAt(0) != '0') {
            i = 10;
        } else if (str.length() <= 1 || !(str.charAt(1) == 'x' || str.charAt(1) == 'X')) {
            i = 8;
        } else {
            str = str.substring(2);
            i = 16;
        }
        int length = str.length() - 1;
        char cCharAt = str.charAt(length);
        if (cCharAt == 'H') {
            cls = BigInteger.class;
            bigInteger = new BigInteger(str.substring(0, length), i);
        } else if (cCharAt == 'L') {
            bigInteger = Long.valueOf(str.substring(0, length), i);
            cls = Long.class;
        } else if (cCharAt == 'h') {
            cls = BigInteger.class;
            bigInteger = new BigInteger(str.substring(0, length), i);
        } else if (cCharAt == 'l') {
            bigInteger = Long.valueOf(str.substring(0, length), i);
            cls = Long.class;
        } else {
            cls = Integer.class;
            try {
                try {
                    bigInteger = Integer.valueOf(str, i);
                } catch (NumberFormatException unused) {
                    bigInteger = new BigInteger(str, i);
                }
            } catch (NumberFormatException unused2) {
                bigInteger = Long.valueOf(str, i);
            }
        }
        this.literal = bigInteger;
        this.clazz = cls;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    public void setReal(String str) {
        BigDecimal bigDecimal;
        Class<?> cls;
        Number numberValueOf;
        int length = str.length() - 1;
        char cCharAt = str.charAt(length);
        if (cCharAt == 'B') {
            bigDecimal = new BigDecimal(str.substring(0, length));
            cls = BigDecimal.class;
            numberValueOf = bigDecimal;
        } else if (cCharAt == 'D') {
            cls = Double.class;
            numberValueOf = Double.valueOf(str);
        } else {
            if (cCharAt == 'b') {
                bigDecimal = new BigDecimal(str.substring(0, length));
                cls = BigDecimal.class;
            } else if (cCharAt == 'd') {
                cls = Double.class;
                numberValueOf = Double.valueOf(str);
            } else {
                cls = Float.class;
                try {
                    try {
                        numberValueOf = Float.valueOf(str);
                    } catch (NumberFormatException unused) {
                        bigDecimal = new BigDecimal(str);
                        numberValueOf = bigDecimal;
                    }
                } catch (NumberFormatException unused2) {
                    numberValueOf = Double.valueOf(str);
                }
            }
            numberValueOf = bigDecimal;
        }
        this.literal = numberValueOf;
        this.clazz = cls;
    }
}
