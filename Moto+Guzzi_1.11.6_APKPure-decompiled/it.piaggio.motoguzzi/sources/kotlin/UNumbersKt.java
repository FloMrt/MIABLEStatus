package kotlin;

/* JADX INFO: compiled from: UNumbers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\u0088\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0087\u0088\u0004¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0087\u0088\u0004¢\u0006\u0004\b\b\u0010\u0004\u001a\u0015\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004¢\u0006\u0004\b\n\u0010\u0004\u001a\u0015\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0087\u0088\u0004¢\u0006\u0004\b\f\u0010\u0004\u001a\u001d\u0010\r\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0013H\u0087\u0088\u0004¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u0013H\u0087\u0088\u0004¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u0013H\u0087\u0088\u0004¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u0015\u0010\t\u001a\u00020\u0013*\u00020\u0013H\u0087\u0088\u0004¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0015\u0010\u000b\u001a\u00020\u0013*\u00020\u0013H\u0087\u0088\u0004¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001d\u0010\r\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u0011\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u001eH\u0087\u0088\u0004¢\u0006\u0004\b\u001f\u0010 \u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u001eH\u0087\u0088\u0004¢\u0006\u0004\b!\u0010 \u001a\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u001eH\u0087\u0088\u0004¢\u0006\u0004\b\"\u0010 \u001a\u0015\u0010\t\u001a\u00020\u001e*\u00020\u001eH\u0087\u0088\u0004¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010\u000b\u001a\u00020\u001e*\u00020\u001eH\u0087\u0088\u0004¢\u0006\u0004\b%\u0010$\u001a\u001d\u0010\r\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b&\u0010'\u001a\u001d\u0010\u0011\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b(\u0010'\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020)H\u0087\u0088\u0004¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u00020)H\u0087\u0088\u0004¢\u0006\u0004\b,\u0010+\u001a\u0015\u0010\u0007\u001a\u00020\u0001*\u00020)H\u0087\u0088\u0004¢\u0006\u0004\b-\u0010+\u001a\u0015\u0010\t\u001a\u00020)*\u00020)H\u0087\u0088\u0004¢\u0006\u0004\b.\u0010/\u001a\u0015\u0010\u000b\u001a\u00020)*\u00020)H\u0087\u0088\u0004¢\u0006\u0004\b0\u0010/\u001a\u001d\u0010\r\u001a\u00020)*\u00020)2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b1\u00102\u001a\u001d\u0010\u0011\u001a\u00020)*\u00020)2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\u0088\u0004¢\u0006\u0004\b3\u00102¨\u00064"}, d2 = {"countOneBits", "", "Lkotlin/UInt;", "countOneBits-WZ4Q5Ns", "(I)I", "countLeadingZeroBits", "countLeadingZeroBits-WZ4Q5Ns", "countTrailingZeroBits", "countTrailingZeroBits-WZ4Q5Ns", "takeHighestOneBit", "takeHighestOneBit-WZ4Q5Ns", "takeLowestOneBit", "takeLowestOneBit-WZ4Q5Ns", "rotateLeft", "bitCount", "rotateLeft-V7xB4Y4", "(II)I", "rotateRight", "rotateRight-V7xB4Y4", "Lkotlin/ULong;", "countOneBits-VKZWuLQ", "(J)I", "countLeadingZeroBits-VKZWuLQ", "countTrailingZeroBits-VKZWuLQ", "takeHighestOneBit-VKZWuLQ", "(J)J", "takeLowestOneBit-VKZWuLQ", "rotateLeft-JSWoG40", "(JI)J", "rotateRight-JSWoG40", "Lkotlin/UByte;", "countOneBits-7apg3OU", "(B)I", "countLeadingZeroBits-7apg3OU", "countTrailingZeroBits-7apg3OU", "takeHighestOneBit-7apg3OU", "(B)B", "takeLowestOneBit-7apg3OU", "rotateLeft-LxnNnR4", "(BI)B", "rotateRight-LxnNnR4", "Lkotlin/UShort;", "countOneBits-xj2QHRw", "(S)I", "countLeadingZeroBits-xj2QHRw", "countTrailingZeroBits-xj2QHRw", "takeHighestOneBit-xj2QHRw", "(S)S", "takeLowestOneBit-xj2QHRw", "rotateLeft-olVBNx4", "(SI)S", "rotateRight-olVBNx4", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UNumbersKt {
    /* JADX INFO: renamed from: countOneBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m1625countOneBitsWZ4Q5Ns(int i) {
        return Integer.bitCount(i);
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m1621countLeadingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m1629countTrailingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-WZ4Q5Ns, reason: not valid java name */
    private static final int m1641takeHighestOneBitWZ4Q5Ns(int i) {
        return UInt.m1468constructorimpl(Integer.highestOneBit(i));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-WZ4Q5Ns, reason: not valid java name */
    private static final int m1645takeLowestOneBitWZ4Q5Ns(int i) {
        return UInt.m1468constructorimpl(Integer.lowestOneBit(i));
    }

    /* JADX INFO: renamed from: rotateLeft-V7xB4Y4, reason: not valid java name */
    private static final int m1633rotateLeftV7xB4Y4(int i, int i2) {
        return UInt.m1468constructorimpl(Integer.rotateLeft(i, i2));
    }

    /* JADX INFO: renamed from: rotateRight-V7xB4Y4, reason: not valid java name */
    private static final int m1637rotateRightV7xB4Y4(int i, int i2) {
        return UInt.m1468constructorimpl(Integer.rotateRight(i, i2));
    }

    /* JADX INFO: renamed from: countOneBits-VKZWuLQ, reason: not valid java name */
    private static final int m1624countOneBitsVKZWuLQ(long j) {
        return Long.bitCount(j);
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-VKZWuLQ, reason: not valid java name */
    private static final int m1620countLeadingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-VKZWuLQ, reason: not valid java name */
    private static final int m1628countTrailingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-VKZWuLQ, reason: not valid java name */
    private static final long m1640takeHighestOneBitVKZWuLQ(long j) {
        return ULong.m1547constructorimpl(Long.highestOneBit(j));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-VKZWuLQ, reason: not valid java name */
    private static final long m1644takeLowestOneBitVKZWuLQ(long j) {
        return ULong.m1547constructorimpl(Long.lowestOneBit(j));
    }

    /* JADX INFO: renamed from: rotateLeft-JSWoG40, reason: not valid java name */
    private static final long m1631rotateLeftJSWoG40(long j, int i) {
        return ULong.m1547constructorimpl(Long.rotateLeft(j, i));
    }

    /* JADX INFO: renamed from: rotateRight-JSWoG40, reason: not valid java name */
    private static final long m1635rotateRightJSWoG40(long j, int i) {
        return ULong.m1547constructorimpl(Long.rotateRight(j, i));
    }

    /* JADX INFO: renamed from: countOneBits-7apg3OU, reason: not valid java name */
    private static final int m1623countOneBits7apg3OU(byte b) {
        return Integer.bitCount(UInt.m1468constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-7apg3OU, reason: not valid java name */
    private static final int m1619countLeadingZeroBits7apg3OU(byte b) {
        return Integer.numberOfLeadingZeros(b & 255) - 24;
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-7apg3OU, reason: not valid java name */
    private static final int m1627countTrailingZeroBits7apg3OU(byte b) {
        return Integer.numberOfTrailingZeros(b | 256);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-7apg3OU, reason: not valid java name */
    private static final byte m1639takeHighestOneBit7apg3OU(byte b) {
        return UByte.m1391constructorimpl((byte) Integer.highestOneBit(b & 255));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-7apg3OU, reason: not valid java name */
    private static final byte m1643takeLowestOneBit7apg3OU(byte b) {
        return UByte.m1391constructorimpl((byte) Integer.lowestOneBit(b & 255));
    }

    /* JADX INFO: renamed from: rotateLeft-LxnNnR4, reason: not valid java name */
    private static final byte m1632rotateLeftLxnNnR4(byte b, int i) {
        return UByte.m1391constructorimpl(NumbersKt.rotateLeft(b, i));
    }

    /* JADX INFO: renamed from: rotateRight-LxnNnR4, reason: not valid java name */
    private static final byte m1636rotateRightLxnNnR4(byte b, int i) {
        return UByte.m1391constructorimpl(NumbersKt.rotateRight(b, i));
    }

    /* JADX INFO: renamed from: countOneBits-xj2QHRw, reason: not valid java name */
    private static final int m1626countOneBitsxj2QHRw(short s) {
        return Integer.bitCount(UInt.m1468constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: countLeadingZeroBits-xj2QHRw, reason: not valid java name */
    private static final int m1622countLeadingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfLeadingZeros(s & UShort.MAX_VALUE) - 16;
    }

    /* JADX INFO: renamed from: countTrailingZeroBits-xj2QHRw, reason: not valid java name */
    private static final int m1630countTrailingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfTrailingZeros(s | 65536);
    }

    /* JADX INFO: renamed from: takeHighestOneBit-xj2QHRw, reason: not valid java name */
    private static final short m1642takeHighestOneBitxj2QHRw(short s) {
        return UShort.m1654constructorimpl((short) Integer.highestOneBit(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: takeLowestOneBit-xj2QHRw, reason: not valid java name */
    private static final short m1646takeLowestOneBitxj2QHRw(short s) {
        return UShort.m1654constructorimpl((short) Integer.lowestOneBit(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: rotateLeft-olVBNx4, reason: not valid java name */
    private static final short m1634rotateLeftolVBNx4(short s, int i) {
        return UShort.m1654constructorimpl(NumbersKt.rotateLeft(s, i));
    }

    /* JADX INFO: renamed from: rotateRight-olVBNx4, reason: not valid java name */
    private static final short m1638rotateRightolVBNx4(short s, int i) {
        return UShort.m1654constructorimpl(NumbersKt.rotateRight(s, i));
    }
}
