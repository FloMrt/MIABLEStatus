package org.apache.commons.jexl2.parser;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import com.facebook.internal.security.CertificateUtil;
import com.gigya.android.sdk.GigyaDefinitions;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import com.yalantis.ucrop.UCrop;
import java.io.IOException;
import java.io.PrintStream;
import javax.ws.rs.core.MediaType;
import kotlin.text.Typography;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.codec.binary.BaseNCodec;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.CharUtils;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: loaded from: classes5.dex */
public class ParserTokenManager implements ParserConstants {
    protected char curChar;
    int curLexState;
    public PrintStream debugStream;
    int defaultLexState;
    protected SimpleCharStream input_stream;
    int jjmatchedKind;
    int jjmatchedPos;
    int jjnewStateCnt;
    int jjround;
    private final int[] jjrounds;
    private final int[] jjstateSet;
    static final long[] jjbitVec0 = {-2, -1, -1, -1};
    static final long[] jjbitVec2 = {0, 0, -1, -1};
    static final long[] jjbitVec3 = {-4294967298L, -1, -1, -1};
    static final long[] jjbitVec4 = {-3298534883329L, -1, -1, -1};
    static final int[] jjnextStates = {63, 69, 54, 55, 57, 49, 50, 52, 59, 60, 40, 1, 2, 4, 43, 44, 47, 65, 66, 68, 70, 71, 73, 82, 83, 79, 80, 75, 77, 45, 46, 65, 71, 56, 57, 59, 51, 52, 54, 61, 62, 42, 45, 46, 49, 67, 68, 70, 72, 73, 75, 84, 85, 81, 82, 77, 79, 47, 48};
    public static final String[] jjstrLiteralImages = {"", null, null, null, null, null, null, null, null, "if", "else", "for", "foreach", "while", "new", "var", "empty", "size", "null", "true", "false", "return", "in", Constants.INITIALIZER, Constants.CLOSER, "{", "}", "[", "]", ";", CertificateUtil.DELIMITER, ",", Edm.DELIMITER, "?", "?:", null, null, null, null, "=~", "!~", null, null, null, null, Constants.compare, null, null, null, "+", "-", MediaType.MEDIA_TYPE_WILDCARD, "~", "&", "|", "^", null, null, null, null, null, null, null};
    public static final String[] lexStateNames = {"REGISTERS", "FOR_EACH_IN", GigyaDefinitions.SessionEncryption.DEFAULT};
    public static final int[] jjnewLexState = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    static final long[] jjtoToken = {8791026472627207681L};
    static final long[] jjtoSkip = {510};

    public void setDebugStream(PrintStream printStream) {
        this.debugStream = printStream;
    }

    private final int jjStopStringLiteralDfa_2(int i, long j) {
        if (i == 0) {
            if ((3848704 & j) != 0) {
                this.jjmatchedKind = 56;
                return 37;
            }
            if ((9007199254740992L & j) != 0) {
                return 6;
            }
            if ((278528 & j) != 0) {
                this.jjmatchedKind = 56;
                return 75;
            }
            if ((18014398509481984L & j) != 0) {
                return 11;
            }
            if ((FileUtils.ONE_TB & j) != 0) {
                this.jjmatchedKind = 48;
                return 19;
            }
            if ((35734127902720L & j) != 0) {
                return 15;
            }
            if ((j & 66560) == 0) {
                return -1;
            }
            this.jjmatchedKind = 56;
            return 17;
        }
        if (i == 1) {
            if ((16384 & j) != 0) {
                this.jjmatchedKind = 38;
                this.jjmatchedPos = 1;
                return 37;
            }
            if ((4176896 & j) == 0) {
                return (512 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 1;
            return 37;
        }
        if (i == 2) {
            if ((55296 & j) != 0) {
                return 37;
            }
            if ((j & 4137984) == 0) {
                return -1;
            }
            if (this.jjmatchedPos != 2) {
                this.jjmatchedKind = 56;
                this.jjmatchedPos = 2;
            }
            return 37;
        }
        if (i == 3) {
            if ((3223552 & j) == 0) {
                return (918528 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 3;
            return 37;
        }
        if (i == 4) {
            if ((2101248 & j) == 0) {
                return (1122304 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 4;
            return 37;
        }
        if (i != 5) {
            return -1;
        }
        if ((4096 & j) == 0) {
            return (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE & j) != 0 ? 37 : -1;
        }
        this.jjmatchedKind = 56;
        this.jjmatchedPos = 5;
        return 37;
    }

    private final int jjStartNfa_2(int i, long j) {
        return jjMoveNfa_2(jjStopStringLiteralDfa_2(i, j), i + 1);
    }

    private int jjStopAtPos(int i, int i2) {
        this.jjmatchedKind = i2;
        this.jjmatchedPos = i;
        return i + 1;
    }

    private int jjMoveStringLiteralDfa0_2() {
        char c = this.curChar;
        if (c == '!') {
            return jjMoveStringLiteralDfa1_2(FileUtils.ONE_TB);
        }
        if (c == '&') {
            return jjStartNfaWithStates_2(0, 53, 6);
        }
        if (c == '=') {
            this.jjmatchedKind = 45;
            return jjMoveStringLiteralDfa1_2(549755813888L);
        }
        if (c == '?') {
            this.jjmatchedKind = 33;
            return jjMoveStringLiteralDfa1_2(17179869184L);
        }
        if (c == '[') {
            return jjStopAtPos(0, 27);
        }
        if (c == 'i') {
            return jjMoveStringLiteralDfa1_2(512L);
        }
        if (c == 'n') {
            return jjMoveStringLiteralDfa1_2(278528L);
        }
        if (c == ':') {
            return jjStopAtPos(0, 30);
        }
        if (c == ';') {
            return jjStopAtPos(0, 29);
        }
        if (c == ']') {
            return jjStopAtPos(0, 28);
        }
        if (c == '^') {
            return jjStopAtPos(0, 55);
        }
        if (c == 'e') {
            return jjMoveStringLiteralDfa1_2(66560L);
        }
        if (c == 'f') {
            return jjMoveStringLiteralDfa1_2(1054720L);
        }
        if (c == 'v') {
            return jjMoveStringLiteralDfa1_2(32768L);
        }
        if (c != 'w') {
            switch (c) {
                case '(':
                    return jjStopAtPos(0, 23);
                case ')':
                    return jjStopAtPos(0, 24);
                case '*':
                    return jjStopAtPos(0, 51);
                case '+':
                    return jjStopAtPos(0, 49);
                case ',':
                    return jjStopAtPos(0, 31);
                case '-':
                    return jjStopAtPos(0, 50);
                case '.':
                    return jjStopAtPos(0, 32);
                default:
                    switch (c) {
                        case 'r':
                            return jjMoveStringLiteralDfa1_2(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                        case ModuleDescriptor.MODULE_VERSION /* 115 */:
                            return jjMoveStringLiteralDfa1_2(PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
                        case 't':
                            return jjMoveStringLiteralDfa1_2(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                        default:
                            switch (c) {
                                case '{':
                                    return jjStopAtPos(0, 25);
                                case '|':
                                    return jjStartNfaWithStates_2(0, 54, 11);
                                case '}':
                                    return jjStopAtPos(0, 26);
                                case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                    return jjStopAtPos(0, 52);
                                default:
                                    return jjMoveNfa_2(5, 0);
                            }
                    }
            }
        }
        return jjMoveStringLiteralDfa1_2(8192L);
    }

    private int jjMoveStringLiteralDfa1_2(long j) {
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c != ':') {
                if (c == 'a') {
                    return jjMoveStringLiteralDfa2_2(j, 1081344L);
                }
                if (c == 'o') {
                    return jjMoveStringLiteralDfa2_2(j, 6144L);
                }
                if (c == 'r') {
                    return jjMoveStringLiteralDfa2_2(j, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                }
                if (c == 'u') {
                    return jjMoveStringLiteralDfa2_2(j, PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                }
                if (c != '~') {
                    if (c == 'e') {
                        return jjMoveStringLiteralDfa2_2(j, 2113536L);
                    }
                    if (c != 'f') {
                        if (c == 'h') {
                            return jjMoveStringLiteralDfa2_2(j, 8192L);
                        }
                        if (c == 'i') {
                            return jjMoveStringLiteralDfa2_2(j, PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
                        }
                        if (c == 'l') {
                            return jjMoveStringLiteralDfa2_2(j, 1024L);
                        }
                        if (c == 'm') {
                            return jjMoveStringLiteralDfa2_2(j, 65536L);
                        }
                    } else if ((512 & j) != 0) {
                        return jjStartNfaWithStates_2(1, 9, 37);
                    }
                } else {
                    if ((549755813888L & j) != 0) {
                        return jjStopAtPos(1, 39);
                    }
                    if ((FileUtils.ONE_TB & j) != 0) {
                        return jjStopAtPos(1, 40);
                    }
                }
            } else if ((17179869184L & j) != 0) {
                return jjStopAtPos(1, 34);
            }
            return jjStartNfa_2(0, j);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_2(0, j);
            return 1;
        }
    }

    private int jjMoveStringLiteralDfa2_2(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_2(0, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'i') {
                return jjMoveStringLiteralDfa3_2(j3, 8192L);
            }
            if (c == 'l') {
                return jjMoveStringLiteralDfa3_2(j3, 1310720L);
            }
            if (c == 'p') {
                return jjMoveStringLiteralDfa3_2(j3, 65536L);
            }
            if (c != 'w') {
                if (c != 'z') {
                    switch (c) {
                        case 'r':
                            if ((2048 & j3) != 0) {
                                this.jjmatchedKind = 11;
                                this.jjmatchedPos = 2;
                            } else if ((32768 & j3) != 0) {
                                return jjStartNfaWithStates_2(2, 15, 37);
                            }
                            return jjMoveStringLiteralDfa3_2(j3, 4096L);
                        case ModuleDescriptor.MODULE_VERSION /* 115 */:
                            return jjMoveStringLiteralDfa3_2(j3, 1024L);
                        case 't':
                            return jjMoveStringLiteralDfa3_2(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                        case 'u':
                            return jjMoveStringLiteralDfa3_2(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                    }
                }
                return jjMoveStringLiteralDfa3_2(j3, PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
            }
            if ((16384 & j3) != 0) {
                return jjStartNfaWithStates_2(2, 14, 37);
            }
            return jjStartNfa_2(1, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_2(1, j3);
            return 2;
        }
    }

    private int jjMoveStringLiteralDfa3_2(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_2(1, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'e') {
                if ((1024 & j3) != 0) {
                    return jjStartNfaWithStates_2(3, 10, 37);
                }
                if ((PlaybackStateCompat.ACTION_PREPARE_FROM_URI & j3) != 0) {
                    return jjStartNfaWithStates_2(3, 17, 37);
                }
                if ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED & j3) != 0) {
                    return jjStartNfaWithStates_2(3, 19, 37);
                }
                return jjMoveStringLiteralDfa4_2(j3, 4096L);
            }
            if (c == 'l') {
                if ((PlaybackStateCompat.ACTION_SET_REPEAT_MODE & j3) != 0) {
                    return jjStartNfaWithStates_2(3, 18, 37);
                }
                return jjMoveStringLiteralDfa4_2(j3, 8192L);
            }
            switch (c) {
                case ModuleDescriptor.MODULE_VERSION /* 115 */:
                    return jjMoveStringLiteralDfa4_2(j3, 1048576L);
                case 't':
                    return jjMoveStringLiteralDfa4_2(j3, 65536L);
                case 'u':
                    return jjMoveStringLiteralDfa4_2(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                default:
                    return jjStartNfa_2(2, j3);
            }
        } catch (IOException unused) {
            jjStopStringLiteralDfa_2(2, j3);
            return 3;
        }
    }

    private int jjMoveStringLiteralDfa4_2(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_2(2, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'a') {
                return jjMoveStringLiteralDfa5_2(j3, 4096L);
            }
            if (c != 'e') {
                if (c == 'r') {
                    return jjMoveStringLiteralDfa5_2(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                }
                if (c == 'y' && (65536 & j3) != 0) {
                    return jjStartNfaWithStates_2(4, 16, 37);
                }
            } else {
                if ((8192 & j3) != 0) {
                    return jjStartNfaWithStates_2(4, 13, 37);
                }
                if ((1048576 & j3) != 0) {
                    return jjStartNfaWithStates_2(4, 20, 37);
                }
            }
            return jjStartNfa_2(3, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_2(3, j3);
            return 4;
        }
    }

    private int jjMoveStringLiteralDfa5_2(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_2(3, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'c') {
                return jjMoveStringLiteralDfa6_2(j3, 4096L);
            }
            if (c == 'n' && (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE & j3) != 0) {
                return jjStartNfaWithStates_2(5, 21, 37);
            }
            return jjStartNfa_2(4, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_2(4, j3);
            return 5;
        }
    }

    private int jjMoveStringLiteralDfa6_2(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_2(4, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'h' && (4096 & j3) != 0) {
                return jjStartNfaWithStates_2(6, 12, 37);
            }
            return jjStartNfa_2(5, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_2(5, j3);
            return 6;
        }
    }

    private int jjStartNfaWithStates_2(int i, int i2, int i3) {
        this.jjmatchedKind = i2;
        this.jjmatchedPos = i;
        try {
            this.curChar = this.input_stream.readChar();
            return jjMoveNfa_2(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:159:0x0271  */
    /* JADX WARN: Code duplicated, block: B:177:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:189:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:219:0x0344 A[PHI: r2
      0x0344: PHI (r2v151 int) = (r2v102 int), (r2v120 int), (r2v86 int), (r2v86 int) binds: [B:218:0x0342, B:172:0x029c, B:97:0x018b, B:84:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:299:0x0459 A[PHI: r6
      0x0459: PHI (r6v105 int) = (r6v104 int), (r6v107 int) binds: [B:298:0x0457, B:294:0x044b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:374:0x056e A[PHI: r4
      0x056e: PHI (r4v10 int) = 
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v23 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v24 int)
      (r4v9 int)
      (r4v26 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v29 int)
      (r4v9 int)
      (r4v9 int)
      (r4v31 int)
      (r4v31 int)
      (r4v31 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v34 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v35 int)
      (r4v9 int)
      (r4v9 int)
      (r4v36 int)
      (r4v9 int)
      (r4v9 int)
      (r4v37 int)
      (r4v9 int)
      (r4v9 int)
     binds: [B:320:0x04a3, B:445:0x06cb, B:442:0x06b9, B:443:0x06bb, B:439:0x06a7, B:440:0x06a9, B:435:0x069c, B:436:0x069e, B:437:0x06a0, B:432:0x068a, B:433:0x068c, B:429:0x0678, B:430:0x067a, B:423:0x0666, B:427:0x066d, B:417:0x064d, B:421:0x0654, B:412:0x0637, B:414:0x063b, B:409:0x0621, B:410:0x0623, B:404:0x060d, B:406:0x0611, B:401:0x05fb, B:402:0x05fd, B:398:0x05e6, B:399:0x05e8, B:396:0x05dc, B:394:0x05d4, B:395:0x05d6, B:391:0x05c2, B:392:0x05c4, B:389:0x05b4, B:387:0x05ae, B:388:0x05b0, B:378:0x058d, B:376:0x057a, B:375:0x0572, B:373:0x0567, B:368:0x0558, B:369:0x055a, B:364:0x054c, B:365:0x054e, B:362:0x0539, B:351:0x0518, B:353:0x051c, B:348:0x0507, B:349:0x0509, B:345:0x04f6, B:346:0x04f8, B:415:0x063d, B:340:0x04e6, B:342:0x04ea, B:336:0x04d9, B:337:0x04db, B:338:0x04dd, B:333:0x04c8, B:334:0x04ca, B:407:0x0613, B:328:0x04ba, B:330:0x04be, B:385:0x059f, B:323:0x04ac, B:325:0x04b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:407:0x0613 A[PHI: r13
      0x0613: PHI (r13v67 int) = (r13v37 int), (r13v54 int), (r13v58 int), (r13v68 int) binds: [B:406:0x0611, B:365:0x054e, B:353:0x051c, B:330:0x04be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:415:0x063d A[PHI: r6
      0x063d: PHI (r6v93 int) = (r6v69 int), (r6v95 int) binds: [B:414:0x063b, B:342:0x04ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:579:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:587:0x0905 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0910 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0724, code lost:
    
        if (r4 > 36) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x0745, code lost:
    
        if (r4 > 36) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0747, code lost:
    
        r2 = 36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int jjMoveNfa_2(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.jjnewStateCnt = 84;
        this.jjstateSet[0] = i;
        int i9 = 1;
        int i10 = 1;
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        int i13 = i2;
        while (true) {
            int i14 = this.jjround + i9;
            this.jjround = i14;
            if (i14 == Integer.MAX_VALUE) {
                ReInitRounds();
            }
            char c = this.curChar;
            int i15 = 64;
            char c2 = CharUtils.CR;
            int i16 = 2;
            int i17 = 47;
            if (c >= '@') {
                if (c < 128) {
                    long j = 1 << (c & '?');
                    while (true) {
                        int[] iArr = this.jjstateSet;
                        i10--;
                        switch (iArr[i10]) {
                            case 1:
                                if (i11 > 1) {
                                    i11 = 1;
                                }
                                jjAddStates(11, 13);
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 6:
                            case 7:
                            case 15:
                            case 16:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 31:
                            case 35:
                            case 38:
                            case 39:
                            case 41:
                            case 42:
                            case 43:
                            case 45:
                            case 46:
                            case 48:
                            case 52:
                            case 53:
                            case ParserConstants.LETTER /* 57 */:
                            case ParserConstants.DIGIT /* 58 */:
                            case ParserConstants.REGISTER /* 59 */:
                            case ParserConstants.STRING_LITERAL /* 62 */:
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                            case 68:
                            case UCrop.REQUEST_CROP /* 69 */:
                            case 71:
                            case 72:
                            case 73:
                            default:
                                break;
                            case 5:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                } else if (this.curChar == '|') {
                                    int i18 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i18 + 1;
                                    iArr[i18] = 11;
                                }
                                char c3 = this.curChar;
                                if (c3 == 'l') {
                                    jjAddStates(23, 24);
                                } else if (c3 == 'g') {
                                    jjAddStates(25, 26);
                                } else if (c3 == 'n') {
                                    jjAddStates(27, 28);
                                } else if (c3 == 'd') {
                                    int[] iArr2 = this.jjstateSet;
                                    int i19 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i19 + 1;
                                    iArr2[i19] = 33;
                                } else if (c3 == 'm') {
                                    int[] iArr3 = this.jjstateSet;
                                    int i20 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i20 + 1;
                                    iArr3[i20] = 29;
                                } else if (c3 == 'e') {
                                    int[] iArr4 = this.jjstateSet;
                                    int i21 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i21 + 1;
                                    iArr4[i21] = 17;
                                } else if (c3 == 'o') {
                                    int[] iArr5 = this.jjstateSet;
                                    int i22 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i22 + 1;
                                    iArr5[i22] = 13;
                                } else if (c3 == 'a') {
                                    int[] iArr6 = this.jjstateSet;
                                    int i23 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i23 + 1;
                                    iArr6[i23] = 9;
                                }
                                break;
                            case 8:
                                if (this.curChar == 'd' && i11 > 35) {
                                    int i24 = 35;
                                    i11 = i24;
                                }
                                break;
                            case 9:
                                if (this.curChar == 'n') {
                                    int i25 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i25 + 1;
                                    iArr[i25] = 8;
                                }
                                break;
                            case 10:
                                if (this.curChar == 'a') {
                                    int i26 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i26 + 1;
                                    iArr[i26] = 9;
                                }
                                break;
                            case 11:
                                if (this.curChar == '|') {
                                }
                                break;
                            case 12:
                                if (this.curChar == '|') {
                                    int i27 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i27 + 1;
                                    iArr[i27] = 11;
                                }
                                break;
                            case 13:
                                if (this.curChar == 'r') {
                                }
                                break;
                            case 14:
                                if (this.curChar == 'o') {
                                    int i28 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i28 + 1;
                                    iArr[i28] = 13;
                                }
                                break;
                            case 17:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                if (this.curChar == 'q' && i11 > 37) {
                                    i11 = 37;
                                }
                                break;
                            case 18:
                                if (this.curChar == 'e') {
                                    int i29 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i29 + 1;
                                    iArr[i29] = 17;
                                }
                                break;
                            case 28:
                                if (this.curChar == 'd') {
                                    if (i11 > 46) {
                                        i11 = 46;
                                    }
                                }
                                break;
                            case 29:
                                if (this.curChar == 'o') {
                                    int i30 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i30 + 1;
                                    iArr[i30] = 28;
                                }
                                break;
                            case 30:
                                if (this.curChar == 'm') {
                                    int i31 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i31 + 1;
                                    iArr[i31] = 29;
                                }
                                break;
                            case 32:
                                if (this.curChar == 'v' && i11 > i17) {
                                    i11 = i17;
                                }
                                break;
                            case 33:
                                if (this.curChar == 'i') {
                                    int i32 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i32 + 1;
                                    iArr[i32] = 32;
                                }
                                break;
                            case 34:
                                if (this.curChar == 'd') {
                                    int i33 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i33 + 1;
                                    iArr[i33] = 33;
                                }
                                break;
                            case 36:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                break;
                            case 37:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                break;
                            case 40:
                                if ((j & 18691697676544L) != 0) {
                                    i4 = 60;
                                    if (i11 > 60) {
                                        i11 = i4;
                                    }
                                }
                                break;
                            case 44:
                                if ((j & 137438953504L) != 0) {
                                    jjAddStates(29, 30);
                                }
                                break;
                            case 47:
                                if ((j & 360777252948L) != 0) {
                                    i5 = 61;
                                    if (i11 > 61) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case 49:
                                if ((j & (-268435457)) != 0) {
                                    jjCheckNAddStates(5, 7);
                                }
                                break;
                            case 50:
                                if (this.curChar == '\\') {
                                    int i34 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i34 + 1;
                                    iArr[i34] = 51;
                                }
                                break;
                            case 51:
                                jjCheckNAddStates(5, 7);
                                break;
                            case 54:
                                if ((j & (-268435457)) != 0) {
                                    jjCheckNAddStates(2, 4);
                                }
                                break;
                            case 55:
                                if (this.curChar == '\\') {
                                    int i35 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i35 + 1;
                                    iArr[i35] = 56;
                                }
                                break;
                            case ParserConstants.IDENTIFIER /* 56 */:
                                jjCheckNAddStates(2, 4);
                                break;
                            case 60:
                                if ((j & 72057594054705152L) != 0) {
                                    jjCheckNAdd(61);
                                }
                                break;
                            case 61:
                                if ((j & 541165879422L) != 0) {
                                    i6 = i11 > 60 ? 60 : i11;
                                    jjCheckNAddTwoStates(61, 40);
                                    i11 = i6;
                                }
                                break;
                            case 64:
                                jjCheckNAddTwoStates(64, 65);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                jjCheckNAddTwoStates(67, 65);
                                break;
                            case 70:
                                if (i11 > 3) {
                                    i11 = 3;
                                }
                                jjAddStates(20, 22);
                                break;
                            case 74:
                                if (this.curChar == 'n') {
                                    jjAddStates(27, 28);
                                }
                                break;
                            case 75:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                char c4 = this.curChar;
                                if (c4 == 'o') {
                                    int[] iArr7 = this.jjstateSet;
                                    int i36 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i36 + 1;
                                    iArr7[i36] = 76;
                                } else {
                                    i5 = 38;
                                    if (c4 == 'e' && i11 > 38) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                                if (this.curChar == 't') {
                                    i5 = 48;
                                    if (i11 > 48) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case 77:
                                if (this.curChar == 'o') {
                                    int i37 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i37 + 1;
                                    iArr[i37] = 76;
                                }
                                break;
                            case 78:
                                if (this.curChar == 'g') {
                                    jjAddStates(25, 26);
                                }
                                break;
                            case 79:
                                if (this.curChar == 't') {
                                    i4 = 41;
                                    if (i11 > 41) {
                                        i11 = i4;
                                    }
                                }
                                break;
                            case 80:
                                if (this.curChar == 'e' && i11 > 42) {
                                    i11 = 42;
                                }
                                break;
                            case 81:
                                if (this.curChar == 'l') {
                                    jjAddStates(23, 24);
                                }
                                break;
                            case 82:
                                if (this.curChar == 't') {
                                    i5 = 43;
                                    if (i11 > 43) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case 83:
                                if (this.curChar == 'e' && i11 > 44) {
                                    i6 = 44;
                                    i11 = i6;
                                }
                                break;
                        }
                        if (i10 != i12) {
                            i17 = 47;
                        }
                    }
                } else {
                    int i38 = c >> '\b';
                    int i39 = c >> 14;
                    long j2 = 1 << (i38 & 63);
                    int i40 = (c & 255) >> 6;
                    long j3 = 1 << (c & '?');
                    do {
                        i10--;
                        int i41 = this.jjstateSet[i10];
                        if (i41 != 1) {
                            if (i41 == 49 || i41 == 51) {
                                if (jjCanMove_1(i38, i39, i40, j2, j3)) {
                                    jjCheckNAddStates(5, 7);
                                }
                            } else if (i41 == 54 || i41 == 56) {
                                if (jjCanMove_1(i38, i39, i40, j2, j3)) {
                                    jjCheckNAddStates(2, 4);
                                }
                            } else if (i41 != 64) {
                                if (i41 != 70) {
                                    if ((i41 == 66 || i41 == 67) && jjCanMove_0(i38, i39, i40, j2, j3)) {
                                        jjCheckNAddTwoStates(67, 65);
                                    }
                                } else if (jjCanMove_0(i38, i39, i40, j2, j3)) {
                                    if (i11 > 3) {
                                        i11 = 3;
                                    }
                                    jjAddStates(20, 22);
                                    i3 = 1;
                                }
                            } else if (jjCanMove_0(i38, i39, i40, j2, j3)) {
                                jjCheckNAddTwoStates(64, 65);
                            }
                        } else if (jjCanMove_0(i38, i39, i40, j2, j3)) {
                            i3 = 1;
                            if (i11 > 1) {
                                i11 = 1;
                            }
                            jjAddStates(11, 13);
                        }
                        i3 = 1;
                    } while (i10 != i12);
                }
                if (i11 != Integer.MAX_VALUE) {
                    this.jjmatchedKind = i11;
                    this.jjmatchedPos = i13;
                    i11 = Integer.MAX_VALUE;
                }
                i13++;
                i10 = this.jjnewStateCnt;
                this.jjnewStateCnt = i12;
                i12 = 84 - i12;
                if (i10 == i12) {
                    try {
                        this.curChar = this.input_stream.readChar();
                        i9 = i3;
                    } catch (IOException unused) {
                    }
                }
                return i13;
            }
            long j4 = 1 << c;
            while (true) {
                int[] iArr8 = this.jjstateSet;
                i10--;
                int i42 = 62;
                switch (iArr8[i10]) {
                    case 0:
                        char c5 = c2;
                        if (this.curChar == '#') {
                            if (i11 > 1) {
                                i11 = 1;
                            }
                            jjCheckNAddStates(11, c5);
                        }
                        break;
                    case 1:
                        if ((j4 & (-9217)) != 0) {
                            int i43 = i11 > 1 ? 1 : i11;
                            jjCheckNAddStates(11, 13);
                            i11 = i43;
                        }
                        break;
                    case 2:
                        i7 = 1;
                        if ((j4 & 9216) != 0 && i11 > 1) {
                            i11 = i7;
                        }
                        break;
                    case 3:
                        if (this.curChar == '\n') {
                            i7 = 1;
                            if (i11 > 1) {
                                i11 = i7;
                            }
                        }
                        break;
                    case 4:
                        if (this.curChar == '\r') {
                            int i44 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i44 + 1;
                            iArr8[i44] = 3;
                        }
                        break;
                    case 5:
                        if ((j4 & 287948901175001088L) != 0) {
                            jjCheckNAddTwoStates(41, 42);
                        } else {
                            char c6 = this.curChar;
                            if (c6 == '/') {
                                jjAddStates(0, 1);
                            } else if (c6 == '\'') {
                                jjCheckNAddStates(i16, 4);
                            } else if (c6 == '\"') {
                                jjCheckNAddStates(5, 7);
                            } else if (c6 == '$') {
                                if (i11 > 56) {
                                    i11 = 56;
                                }
                                jjCheckNAdd(37);
                            } else if (c6 == '!') {
                                if (i11 > 48) {
                                    i11 = 48;
                                }
                            } else if (c6 == '%') {
                                if (i11 > 46) {
                                    i11 = 46;
                                }
                            } else if (c6 == '<') {
                                int i45 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i45 + 1;
                                iArr8[i45] = 25;
                            } else if (c6 == '>') {
                                int i46 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i46 + 1;
                                iArr8[i46] = 22;
                            } else if (c6 == '=') {
                                int i47 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i47 + 1;
                                iArr8[i47] = 15;
                            } else if (c6 == '&') {
                                int i48 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i48 + 1;
                                iArr8[i48] = 6;
                            } else if (c6 == '#') {
                                int i49 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i49 + 1;
                                iArr8[i49] = 0;
                            }
                        }
                        if ((j4 & 287667426198290432L) != 0) {
                            i8 = i11 > 60 ? 60 : i11;
                            jjCheckNAddTwoStates(39, 40);
                        } else {
                            char c7 = this.curChar;
                            if (c7 == '0') {
                                i8 = i11 > 60 ? 60 : i11;
                                jjCheckNAddStates(8, 10);
                            } else if (c7 != '/') {
                                if (c7 != '<') {
                                    if (c7 != '>') {
                                        if (c7 == '!') {
                                            int[] iArr9 = this.jjstateSet;
                                            int i50 = this.jjnewStateCnt;
                                            this.jjnewStateCnt = i50 + 1;
                                            iArr9[i50] = 19;
                                        }
                                    } else if (i11 > 41) {
                                        i11 = 41;
                                    }
                                } else if (i11 > 43) {
                                    i11 = 43;
                                }
                            } else if (i11 > 47) {
                                i11 = 47;
                            }
                        }
                        i11 = i8;
                        break;
                    case 6:
                        if (this.curChar == '&' && i11 > 35) {
                            i42 = 35;
                            i11 = i42;
                        }
                        break;
                    case 7:
                        if (this.curChar == '&') {
                            int i51 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i51 + 1;
                            iArr8[i51] = 6;
                        }
                        break;
                    case 15:
                        if (this.curChar == '=' && i11 > 37) {
                            i11 = 37;
                        }
                        break;
                    case 16:
                        if (this.curChar == '=') {
                            int i52 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i52 + 1;
                            iArr8[i52] = 15;
                        }
                        break;
                    case 17:
                    case 37:
                        if ((j4 & 287948969894477824L) != 0) {
                            if (i11 > 56) {
                                i11 = 56;
                            }
                            jjCheckNAdd(37);
                        }
                        break;
                    case 19:
                        if (this.curChar == '=' && i11 > 38) {
                            i11 = 38;
                        }
                        break;
                    case 20:
                        if (this.curChar == '!') {
                            int i53 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i53 + 1;
                            iArr8[i53] = 19;
                        }
                        break;
                    case 21:
                        if (this.curChar == '>' && i11 > 41) {
                            i11 = 41;
                        }
                        break;
                    case 22:
                        if (this.curChar == '=' && i11 > 42) {
                            i11 = 42;
                        }
                        break;
                    case 23:
                        if (this.curChar == '>') {
                            int i54 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i54 + 1;
                            iArr8[i54] = 22;
                        }
                        break;
                    case 24:
                        if (this.curChar == '<' && i11 > 43) {
                            i11 = 43;
                        }
                        break;
                    case 25:
                        if (this.curChar == '=' && i11 > 44) {
                            i42 = 44;
                            i11 = i42;
                        }
                        break;
                    case 26:
                        if (this.curChar == '<') {
                            int i55 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i55 + 1;
                            iArr8[i55] = 25;
                        }
                        break;
                    case 27:
                        if (this.curChar == '%' && i11 > 46) {
                            i11 = 46;
                        }
                        break;
                    case 31:
                        if (this.curChar == '/' && i11 > 47) {
                            i11 = 47;
                        }
                        break;
                    case 35:
                        if (this.curChar == '!' && i11 > 48) {
                            i11 = 48;
                        }
                        break;
                    case 36:
                        if (this.curChar == '$') {
                            if (i11 > 56) {
                                i11 = 56;
                            }
                            jjCheckNAdd(37);
                        }
                        break;
                    case 38:
                        if ((j4 & 287667426198290432L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(39, 40);
                        }
                        break;
                    case 39:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(39, 40);
                        }
                        break;
                    case 41:
                        if ((j4 & 287948901175001088L) != 0) {
                            jjCheckNAddTwoStates(41, 42);
                        }
                        break;
                    case 42:
                        if (this.curChar == '.') {
                            jjCheckNAdd(43);
                        }
                        break;
                    case 43:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 61) {
                                i11 = 61;
                            }
                            jjCheckNAddStates(14, 16);
                        }
                        break;
                    case 45:
                        if ((j4 & 43980465111040L) != 0) {
                            jjCheckNAdd(46);
                        }
                        break;
                    case 46:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 61) {
                                i11 = 61;
                            }
                            jjCheckNAddTwoStates(46, 47);
                        }
                        break;
                    case 48:
                        if (this.curChar == '\"') {
                            jjCheckNAddStates(5, 7);
                        }
                        break;
                    case 49:
                        if ((j4 & (-17179878401L)) != 0) {
                            jjCheckNAddStates(5, 7);
                        }
                        break;
                    case 51:
                        if ((j4 & (-9217)) != 0) {
                            jjCheckNAddStates(5, 7);
                        }
                        break;
                    case 52:
                        if (this.curChar == '\"' && i11 > 62) {
                            i11 = i42;
                        }
                        break;
                    case 53:
                        if (this.curChar == '\'') {
                            jjCheckNAddStates(i16, 4);
                        }
                        break;
                    case 54:
                        if ((j4 & (-549755823105L)) != 0) {
                            jjCheckNAddStates(i16, 4);
                        }
                        break;
                    case ParserConstants.IDENTIFIER /* 56 */:
                        if ((j4 & (-9217)) != 0) {
                            jjCheckNAddStates(i16, 4);
                        }
                        break;
                    case ParserConstants.LETTER /* 57 */:
                        if (this.curChar == '\'' && i11 > 62) {
                            i11 = i42;
                        }
                        break;
                    case ParserConstants.DIGIT /* 58 */:
                        if (this.curChar == '0') {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddStates(8, 10);
                        }
                        break;
                    case ParserConstants.REGISTER /* 59 */:
                        if ((j4 & 71776119061217280L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(59, 40);
                        }
                        break;
                    case 61:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(61, 40);
                        }
                        break;
                    case ParserConstants.STRING_LITERAL /* 62 */:
                        if (this.curChar == '/') {
                            jjAddStates(0, 1);
                        }
                        break;
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                        if (this.curChar == '*') {
                            jjCheckNAddTwoStates(i15, 65);
                        }
                        break;
                    case 64:
                        if ((j4 & (-4398046511105L)) != 0) {
                            jjCheckNAddTwoStates(i15, 65);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                        if (this.curChar == '*') {
                            jjCheckNAddStates(17, 19);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                        if ((j4 & (-145135534866433L)) != 0) {
                            jjCheckNAddTwoStates(67, 65);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                        if ((j4 & (-4398046511105L)) != 0) {
                            jjCheckNAddTwoStates(67, 65);
                        }
                        break;
                    case 68:
                        if (this.curChar == '/' && i11 > i16) {
                            i11 = i16;
                        }
                        break;
                    case UCrop.REQUEST_CROP /* 69 */:
                        if (this.curChar == '/') {
                            if (i11 > 3) {
                                i11 = 3;
                            }
                            jjCheckNAddStates(20, 22);
                        }
                        break;
                    case 70:
                        if ((j4 & (-9217)) != 0) {
                            if (i11 > 3) {
                                i11 = 3;
                            }
                            jjCheckNAddStates(20, 22);
                        }
                        break;
                    case 71:
                        if ((j4 & 9216) != 0 && i11 > 3) {
                            i11 = 3;
                        }
                        break;
                    case 72:
                        if (this.curChar == '\n' && i11 > 3) {
                            i11 = 3;
                        }
                        break;
                    case 73:
                        if (this.curChar == c2) {
                            int i56 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i56 + 1;
                            iArr8[i56] = 72;
                        }
                        break;
                    case 75:
                        if ((j4 & 287948969894477824L) != 0) {
                            if (i11 > 56) {
                                i11 = 56;
                            }
                            jjCheckNAdd(37);
                        }
                        break;
                }
                if (i10 != i12) {
                    i15 = 64;
                    i16 = 2;
                    c2 = CharUtils.CR;
                }
            }
            i3 = 1;
            if (i11 != Integer.MAX_VALUE) {
                this.jjmatchedKind = i11;
                this.jjmatchedPos = i13;
                i11 = Integer.MAX_VALUE;
            }
            i13++;
            i10 = this.jjnewStateCnt;
            this.jjnewStateCnt = i12;
            i12 = 84 - i12;
            if (i10 == i12) {
                this.curChar = this.input_stream.readChar();
                i9 = i3;
            }
            return i13;
        }
    }

    private final int jjStopStringLiteralDfa_1(int i, long j) {
        if (i == 0) {
            if ((8043008 & j) != 0) {
                this.jjmatchedKind = 56;
                return 37;
            }
            if ((9007199254740992L & j) != 0) {
                return 6;
            }
            if ((278528 & j) != 0) {
                this.jjmatchedKind = 56;
                return 75;
            }
            if ((18014398509481984L & j) != 0) {
                return 11;
            }
            if ((FileUtils.ONE_TB & j) != 0) {
                this.jjmatchedKind = 48;
                return 19;
            }
            if ((35734127902720L & j) != 0) {
                return 15;
            }
            if ((j & 66560) == 0) {
                return -1;
            }
            this.jjmatchedKind = 56;
            return 17;
        }
        if (i == 1) {
            if ((16384 & j) != 0) {
                this.jjmatchedKind = 38;
                this.jjmatchedPos = 1;
                return 37;
            }
            if ((4176896 & j) == 0) {
                return (4194816 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 1;
            return 37;
        }
        if (i == 2) {
            if ((55296 & j) != 0) {
                return 37;
            }
            if ((j & 4137984) == 0) {
                return -1;
            }
            if (this.jjmatchedPos != 2) {
                this.jjmatchedKind = 56;
                this.jjmatchedPos = 2;
            }
            return 37;
        }
        if (i == 3) {
            if ((3223552 & j) == 0) {
                return (918528 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 3;
            return 37;
        }
        if (i == 4) {
            if ((2101248 & j) == 0) {
                return (1122304 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 4;
            return 37;
        }
        if (i != 5) {
            return -1;
        }
        if ((4096 & j) == 0) {
            return (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE & j) != 0 ? 37 : -1;
        }
        this.jjmatchedKind = 56;
        this.jjmatchedPos = 5;
        return 37;
    }

    private final int jjStartNfa_1(int i, long j) {
        return jjMoveNfa_1(jjStopStringLiteralDfa_1(i, j), i + 1);
    }

    private int jjMoveStringLiteralDfa0_1() {
        char c = this.curChar;
        if (c == '!') {
            return jjMoveStringLiteralDfa1_1(FileUtils.ONE_TB);
        }
        if (c == '&') {
            return jjStartNfaWithStates_1(0, 53, 6);
        }
        if (c == '=') {
            this.jjmatchedKind = 45;
            return jjMoveStringLiteralDfa1_1(549755813888L);
        }
        if (c == '?') {
            this.jjmatchedKind = 33;
            return jjMoveStringLiteralDfa1_1(17179869184L);
        }
        if (c == '[') {
            return jjStopAtPos(0, 27);
        }
        if (c == 'i') {
            return jjMoveStringLiteralDfa1_1(4194816L);
        }
        if (c == 'n') {
            return jjMoveStringLiteralDfa1_1(278528L);
        }
        if (c == ':') {
            return jjStopAtPos(0, 30);
        }
        if (c == ';') {
            return jjStopAtPos(0, 29);
        }
        if (c == ']') {
            return jjStopAtPos(0, 28);
        }
        if (c == '^') {
            return jjStopAtPos(0, 55);
        }
        if (c == 'e') {
            return jjMoveStringLiteralDfa1_1(66560L);
        }
        if (c == 'f') {
            return jjMoveStringLiteralDfa1_1(1054720L);
        }
        if (c == 'v') {
            return jjMoveStringLiteralDfa1_1(32768L);
        }
        if (c != 'w') {
            switch (c) {
                case '(':
                    return jjStopAtPos(0, 23);
                case ')':
                    return jjStopAtPos(0, 24);
                case '*':
                    return jjStopAtPos(0, 51);
                case '+':
                    return jjStopAtPos(0, 49);
                case ',':
                    return jjStopAtPos(0, 31);
                case '-':
                    return jjStopAtPos(0, 50);
                case '.':
                    return jjStopAtPos(0, 32);
                default:
                    switch (c) {
                        case 'r':
                            return jjMoveStringLiteralDfa1_1(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                        case ModuleDescriptor.MODULE_VERSION /* 115 */:
                            return jjMoveStringLiteralDfa1_1(PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
                        case 't':
                            return jjMoveStringLiteralDfa1_1(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                        default:
                            switch (c) {
                                case '{':
                                    return jjStopAtPos(0, 25);
                                case '|':
                                    return jjStartNfaWithStates_1(0, 54, 11);
                                case '}':
                                    return jjStopAtPos(0, 26);
                                case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                    return jjStopAtPos(0, 52);
                                default:
                                    return jjMoveNfa_1(5, 0);
                            }
                    }
            }
        }
        return jjMoveStringLiteralDfa1_1(8192L);
    }

    private int jjMoveStringLiteralDfa1_1(long j) {
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c != ':') {
                if (c == 'a') {
                    return jjMoveStringLiteralDfa2_1(j, 1081344L);
                }
                if (c == 'r') {
                    return jjMoveStringLiteralDfa2_1(j, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                }
                if (c == 'u') {
                    return jjMoveStringLiteralDfa2_1(j, PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                }
                if (c != '~') {
                    if (c == 'e') {
                        return jjMoveStringLiteralDfa2_1(j, 2113536L);
                    }
                    if (c != 'f') {
                        if (c == 'h') {
                            return jjMoveStringLiteralDfa2_1(j, 8192L);
                        }
                        if (c == 'i') {
                            return jjMoveStringLiteralDfa2_1(j, PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
                        }
                        switch (c) {
                            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                                return jjMoveStringLiteralDfa2_1(j, 1024L);
                            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                                return jjMoveStringLiteralDfa2_1(j, 65536L);
                            case 'n':
                                if ((4194304 & j) != 0) {
                                    return jjStartNfaWithStates_1(1, 22, 37);
                                }
                                break;
                            case 'o':
                                return jjMoveStringLiteralDfa2_1(j, 6144L);
                        }
                    } else if ((512 & j) != 0) {
                        return jjStartNfaWithStates_1(1, 9, 37);
                    }
                } else {
                    if ((549755813888L & j) != 0) {
                        return jjStopAtPos(1, 39);
                    }
                    if ((FileUtils.ONE_TB & j) != 0) {
                        return jjStopAtPos(1, 40);
                    }
                }
            } else if ((17179869184L & j) != 0) {
                return jjStopAtPos(1, 34);
            }
            return jjStartNfa_1(0, j);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_1(0, j);
            return 1;
        }
    }

    private int jjMoveStringLiteralDfa2_1(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_1(0, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'i') {
                return jjMoveStringLiteralDfa3_1(j3, 8192L);
            }
            if (c == 'l') {
                return jjMoveStringLiteralDfa3_1(j3, 1310720L);
            }
            if (c == 'p') {
                return jjMoveStringLiteralDfa3_1(j3, 65536L);
            }
            if (c != 'w') {
                if (c != 'z') {
                    switch (c) {
                        case 'r':
                            if ((2048 & j3) != 0) {
                                this.jjmatchedKind = 11;
                                this.jjmatchedPos = 2;
                            } else if ((32768 & j3) != 0) {
                                return jjStartNfaWithStates_1(2, 15, 37);
                            }
                            return jjMoveStringLiteralDfa3_1(j3, 4096L);
                        case ModuleDescriptor.MODULE_VERSION /* 115 */:
                            return jjMoveStringLiteralDfa3_1(j3, 1024L);
                        case 't':
                            return jjMoveStringLiteralDfa3_1(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                        case 'u':
                            return jjMoveStringLiteralDfa3_1(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                    }
                }
                return jjMoveStringLiteralDfa3_1(j3, PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
            }
            if ((16384 & j3) != 0) {
                return jjStartNfaWithStates_1(2, 14, 37);
            }
            return jjStartNfa_1(1, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_1(1, j3);
            return 2;
        }
    }

    private int jjMoveStringLiteralDfa3_1(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_1(1, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'e') {
                if ((1024 & j3) != 0) {
                    return jjStartNfaWithStates_1(3, 10, 37);
                }
                if ((PlaybackStateCompat.ACTION_PREPARE_FROM_URI & j3) != 0) {
                    return jjStartNfaWithStates_1(3, 17, 37);
                }
                if ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED & j3) != 0) {
                    return jjStartNfaWithStates_1(3, 19, 37);
                }
                return jjMoveStringLiteralDfa4_1(j3, 4096L);
            }
            if (c == 'l') {
                if ((PlaybackStateCompat.ACTION_SET_REPEAT_MODE & j3) != 0) {
                    return jjStartNfaWithStates_1(3, 18, 37);
                }
                return jjMoveStringLiteralDfa4_1(j3, 8192L);
            }
            switch (c) {
                case ModuleDescriptor.MODULE_VERSION /* 115 */:
                    return jjMoveStringLiteralDfa4_1(j3, 1048576L);
                case 't':
                    return jjMoveStringLiteralDfa4_1(j3, 65536L);
                case 'u':
                    return jjMoveStringLiteralDfa4_1(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                default:
                    return jjStartNfa_1(2, j3);
            }
        } catch (IOException unused) {
            jjStopStringLiteralDfa_1(2, j3);
            return 3;
        }
    }

    private int jjMoveStringLiteralDfa4_1(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_1(2, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'a') {
                return jjMoveStringLiteralDfa5_1(j3, 4096L);
            }
            if (c != 'e') {
                if (c == 'r') {
                    return jjMoveStringLiteralDfa5_1(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                }
                if (c == 'y' && (65536 & j3) != 0) {
                    return jjStartNfaWithStates_1(4, 16, 37);
                }
            } else {
                if ((8192 & j3) != 0) {
                    return jjStartNfaWithStates_1(4, 13, 37);
                }
                if ((1048576 & j3) != 0) {
                    return jjStartNfaWithStates_1(4, 20, 37);
                }
            }
            return jjStartNfa_1(3, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_1(3, j3);
            return 4;
        }
    }

    private int jjMoveStringLiteralDfa5_1(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_1(3, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'c') {
                return jjMoveStringLiteralDfa6_1(j3, 4096L);
            }
            if (c == 'n' && (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE & j3) != 0) {
                return jjStartNfaWithStates_1(5, 21, 37);
            }
            return jjStartNfa_1(4, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_1(4, j3);
            return 5;
        }
    }

    private int jjMoveStringLiteralDfa6_1(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_1(4, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'h' && (4096 & j3) != 0) {
                return jjStartNfaWithStates_1(6, 12, 37);
            }
            return jjStartNfa_1(5, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_1(5, j3);
            return 6;
        }
    }

    private int jjStartNfaWithStates_1(int i, int i2, int i3) {
        this.jjmatchedKind = i2;
        this.jjmatchedPos = i;
        try {
            this.curChar = this.input_stream.readChar();
            return jjMoveNfa_1(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:159:0x0271  */
    /* JADX WARN: Code duplicated, block: B:177:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:189:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:219:0x0344 A[PHI: r2
      0x0344: PHI (r2v151 int) = (r2v102 int), (r2v120 int), (r2v86 int), (r2v86 int) binds: [B:218:0x0342, B:172:0x029c, B:97:0x018b, B:84:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:299:0x0459 A[PHI: r6
      0x0459: PHI (r6v105 int) = (r6v104 int), (r6v107 int) binds: [B:298:0x0457, B:294:0x044b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:374:0x056e A[PHI: r4
      0x056e: PHI (r4v10 int) = 
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v23 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v24 int)
      (r4v9 int)
      (r4v26 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v29 int)
      (r4v9 int)
      (r4v9 int)
      (r4v31 int)
      (r4v31 int)
      (r4v31 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v34 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v9 int)
      (r4v35 int)
      (r4v9 int)
      (r4v9 int)
      (r4v36 int)
      (r4v9 int)
      (r4v9 int)
      (r4v37 int)
      (r4v9 int)
      (r4v9 int)
     binds: [B:320:0x04a3, B:445:0x06cb, B:442:0x06b9, B:443:0x06bb, B:439:0x06a7, B:440:0x06a9, B:435:0x069c, B:436:0x069e, B:437:0x06a0, B:432:0x068a, B:433:0x068c, B:429:0x0678, B:430:0x067a, B:423:0x0666, B:427:0x066d, B:417:0x064d, B:421:0x0654, B:412:0x0637, B:414:0x063b, B:409:0x0621, B:410:0x0623, B:404:0x060d, B:406:0x0611, B:401:0x05fb, B:402:0x05fd, B:398:0x05e6, B:399:0x05e8, B:396:0x05dc, B:394:0x05d4, B:395:0x05d6, B:391:0x05c2, B:392:0x05c4, B:389:0x05b4, B:387:0x05ae, B:388:0x05b0, B:378:0x058d, B:376:0x057a, B:375:0x0572, B:373:0x0567, B:368:0x0558, B:369:0x055a, B:364:0x054c, B:365:0x054e, B:362:0x0539, B:351:0x0518, B:353:0x051c, B:348:0x0507, B:349:0x0509, B:345:0x04f6, B:346:0x04f8, B:415:0x063d, B:340:0x04e6, B:342:0x04ea, B:336:0x04d9, B:337:0x04db, B:338:0x04dd, B:333:0x04c8, B:334:0x04ca, B:407:0x0613, B:328:0x04ba, B:330:0x04be, B:385:0x059f, B:323:0x04ac, B:325:0x04b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:407:0x0613 A[PHI: r13
      0x0613: PHI (r13v67 int) = (r13v37 int), (r13v54 int), (r13v58 int), (r13v68 int) binds: [B:406:0x0611, B:365:0x054e, B:353:0x051c, B:330:0x04be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:415:0x063d A[PHI: r6
      0x063d: PHI (r6v93 int) = (r6v69 int), (r6v95 int) binds: [B:414:0x063b, B:342:0x04ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:579:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:587:0x0905 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0910 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0724, code lost:
    
        if (r4 > 36) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x0745, code lost:
    
        if (r4 > 36) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0747, code lost:
    
        r2 = 36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int jjMoveNfa_1(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.jjnewStateCnt = 84;
        this.jjstateSet[0] = i;
        int i9 = 1;
        int i10 = 1;
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        int i13 = i2;
        while (true) {
            int i14 = this.jjround + i9;
            this.jjround = i14;
            if (i14 == Integer.MAX_VALUE) {
                ReInitRounds();
            }
            char c = this.curChar;
            int i15 = 64;
            char c2 = CharUtils.CR;
            int i16 = 2;
            int i17 = 47;
            if (c >= '@') {
                if (c < 128) {
                    long j = 1 << (c & '?');
                    while (true) {
                        int[] iArr = this.jjstateSet;
                        i10--;
                        switch (iArr[i10]) {
                            case 1:
                                if (i11 > 1) {
                                    i11 = 1;
                                }
                                jjAddStates(11, 13);
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 6:
                            case 7:
                            case 15:
                            case 16:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 31:
                            case 35:
                            case 38:
                            case 39:
                            case 41:
                            case 42:
                            case 43:
                            case 45:
                            case 46:
                            case 48:
                            case 52:
                            case 53:
                            case ParserConstants.LETTER /* 57 */:
                            case ParserConstants.DIGIT /* 58 */:
                            case ParserConstants.REGISTER /* 59 */:
                            case ParserConstants.STRING_LITERAL /* 62 */:
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                            case 68:
                            case UCrop.REQUEST_CROP /* 69 */:
                            case 71:
                            case 72:
                            case 73:
                            default:
                                break;
                            case 5:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                } else if (this.curChar == '|') {
                                    int i18 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i18 + 1;
                                    iArr[i18] = 11;
                                }
                                char c3 = this.curChar;
                                if (c3 == 'l') {
                                    jjAddStates(23, 24);
                                } else if (c3 == 'g') {
                                    jjAddStates(25, 26);
                                } else if (c3 == 'n') {
                                    jjAddStates(27, 28);
                                } else if (c3 == 'd') {
                                    int[] iArr2 = this.jjstateSet;
                                    int i19 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i19 + 1;
                                    iArr2[i19] = 33;
                                } else if (c3 == 'm') {
                                    int[] iArr3 = this.jjstateSet;
                                    int i20 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i20 + 1;
                                    iArr3[i20] = 29;
                                } else if (c3 == 'e') {
                                    int[] iArr4 = this.jjstateSet;
                                    int i21 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i21 + 1;
                                    iArr4[i21] = 17;
                                } else if (c3 == 'o') {
                                    int[] iArr5 = this.jjstateSet;
                                    int i22 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i22 + 1;
                                    iArr5[i22] = 13;
                                } else if (c3 == 'a') {
                                    int[] iArr6 = this.jjstateSet;
                                    int i23 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i23 + 1;
                                    iArr6[i23] = 9;
                                }
                                break;
                            case 8:
                                if (this.curChar == 'd' && i11 > 35) {
                                    int i24 = 35;
                                    i11 = i24;
                                }
                                break;
                            case 9:
                                if (this.curChar == 'n') {
                                    int i25 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i25 + 1;
                                    iArr[i25] = 8;
                                }
                                break;
                            case 10:
                                if (this.curChar == 'a') {
                                    int i26 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i26 + 1;
                                    iArr[i26] = 9;
                                }
                                break;
                            case 11:
                                if (this.curChar == '|') {
                                }
                                break;
                            case 12:
                                if (this.curChar == '|') {
                                    int i27 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i27 + 1;
                                    iArr[i27] = 11;
                                }
                                break;
                            case 13:
                                if (this.curChar == 'r') {
                                }
                                break;
                            case 14:
                                if (this.curChar == 'o') {
                                    int i28 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i28 + 1;
                                    iArr[i28] = 13;
                                }
                                break;
                            case 17:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                if (this.curChar == 'q' && i11 > 37) {
                                    i11 = 37;
                                }
                                break;
                            case 18:
                                if (this.curChar == 'e') {
                                    int i29 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i29 + 1;
                                    iArr[i29] = 17;
                                }
                                break;
                            case 28:
                                if (this.curChar == 'd') {
                                    if (i11 > 46) {
                                        i11 = 46;
                                    }
                                }
                                break;
                            case 29:
                                if (this.curChar == 'o') {
                                    int i30 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i30 + 1;
                                    iArr[i30] = 28;
                                }
                                break;
                            case 30:
                                if (this.curChar == 'm') {
                                    int i31 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i31 + 1;
                                    iArr[i31] = 29;
                                }
                                break;
                            case 32:
                                if (this.curChar == 'v' && i11 > i17) {
                                    i11 = i17;
                                }
                                break;
                            case 33:
                                if (this.curChar == 'i') {
                                    int i32 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i32 + 1;
                                    iArr[i32] = 32;
                                }
                                break;
                            case 34:
                                if (this.curChar == 'd') {
                                    int i33 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i33 + 1;
                                    iArr[i33] = 33;
                                }
                                break;
                            case 36:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                break;
                            case 37:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                break;
                            case 40:
                                if ((j & 18691697676544L) != 0) {
                                    i4 = 60;
                                    if (i11 > 60) {
                                        i11 = i4;
                                    }
                                }
                                break;
                            case 44:
                                if ((j & 137438953504L) != 0) {
                                    jjAddStates(29, 30);
                                }
                                break;
                            case 47:
                                if ((j & 360777252948L) != 0) {
                                    i5 = 61;
                                    if (i11 > 61) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case 49:
                                if ((j & (-268435457)) != 0) {
                                    jjCheckNAddStates(5, 7);
                                }
                                break;
                            case 50:
                                if (this.curChar == '\\') {
                                    int i34 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i34 + 1;
                                    iArr[i34] = 51;
                                }
                                break;
                            case 51:
                                jjCheckNAddStates(5, 7);
                                break;
                            case 54:
                                if ((j & (-268435457)) != 0) {
                                    jjCheckNAddStates(2, 4);
                                }
                                break;
                            case 55:
                                if (this.curChar == '\\') {
                                    int i35 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i35 + 1;
                                    iArr[i35] = 56;
                                }
                                break;
                            case ParserConstants.IDENTIFIER /* 56 */:
                                jjCheckNAddStates(2, 4);
                                break;
                            case 60:
                                if ((j & 72057594054705152L) != 0) {
                                    jjCheckNAdd(61);
                                }
                                break;
                            case 61:
                                if ((j & 541165879422L) != 0) {
                                    i6 = i11 > 60 ? 60 : i11;
                                    jjCheckNAddTwoStates(61, 40);
                                    i11 = i6;
                                }
                                break;
                            case 64:
                                jjCheckNAddTwoStates(64, 65);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                jjCheckNAddTwoStates(67, 65);
                                break;
                            case 70:
                                if (i11 > 3) {
                                    i11 = 3;
                                }
                                jjAddStates(20, 22);
                                break;
                            case 74:
                                if (this.curChar == 'n') {
                                    jjAddStates(27, 28);
                                }
                                break;
                            case 75:
                                if ((j & 576460745995190271L) != 0) {
                                    if (i11 > 56) {
                                        i11 = 56;
                                    }
                                    jjCheckNAdd(37);
                                }
                                char c4 = this.curChar;
                                if (c4 == 'o') {
                                    int[] iArr7 = this.jjstateSet;
                                    int i36 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i36 + 1;
                                    iArr7[i36] = 76;
                                } else {
                                    i5 = 38;
                                    if (c4 == 'e' && i11 > 38) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                                if (this.curChar == 't') {
                                    i5 = 48;
                                    if (i11 > 48) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case 77:
                                if (this.curChar == 'o') {
                                    int i37 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i37 + 1;
                                    iArr[i37] = 76;
                                }
                                break;
                            case 78:
                                if (this.curChar == 'g') {
                                    jjAddStates(25, 26);
                                }
                                break;
                            case 79:
                                if (this.curChar == 't') {
                                    i4 = 41;
                                    if (i11 > 41) {
                                        i11 = i4;
                                    }
                                }
                                break;
                            case 80:
                                if (this.curChar == 'e' && i11 > 42) {
                                    i11 = 42;
                                }
                                break;
                            case 81:
                                if (this.curChar == 'l') {
                                    jjAddStates(23, 24);
                                }
                                break;
                            case 82:
                                if (this.curChar == 't') {
                                    i5 = 43;
                                    if (i11 > 43) {
                                        i11 = i5;
                                    }
                                }
                                break;
                            case 83:
                                if (this.curChar == 'e' && i11 > 44) {
                                    i6 = 44;
                                    i11 = i6;
                                }
                                break;
                        }
                        if (i10 != i12) {
                            i17 = 47;
                        }
                    }
                } else {
                    int i38 = c >> '\b';
                    int i39 = c >> 14;
                    long j2 = 1 << (i38 & 63);
                    int i40 = (c & 255) >> 6;
                    long j3 = 1 << (c & '?');
                    do {
                        i10--;
                        int i41 = this.jjstateSet[i10];
                        if (i41 != 1) {
                            if (i41 == 49 || i41 == 51) {
                                if (jjCanMove_1(i38, i39, i40, j2, j3)) {
                                    jjCheckNAddStates(5, 7);
                                }
                            } else if (i41 == 54 || i41 == 56) {
                                if (jjCanMove_1(i38, i39, i40, j2, j3)) {
                                    jjCheckNAddStates(2, 4);
                                }
                            } else if (i41 != 64) {
                                if (i41 != 70) {
                                    if ((i41 == 66 || i41 == 67) && jjCanMove_0(i38, i39, i40, j2, j3)) {
                                        jjCheckNAddTwoStates(67, 65);
                                    }
                                } else if (jjCanMove_0(i38, i39, i40, j2, j3)) {
                                    if (i11 > 3) {
                                        i11 = 3;
                                    }
                                    jjAddStates(20, 22);
                                    i3 = 1;
                                }
                            } else if (jjCanMove_0(i38, i39, i40, j2, j3)) {
                                jjCheckNAddTwoStates(64, 65);
                            }
                        } else if (jjCanMove_0(i38, i39, i40, j2, j3)) {
                            i3 = 1;
                            if (i11 > 1) {
                                i11 = 1;
                            }
                            jjAddStates(11, 13);
                        }
                        i3 = 1;
                    } while (i10 != i12);
                }
                if (i11 != Integer.MAX_VALUE) {
                    this.jjmatchedKind = i11;
                    this.jjmatchedPos = i13;
                    i11 = Integer.MAX_VALUE;
                }
                i13++;
                i10 = this.jjnewStateCnt;
                this.jjnewStateCnt = i12;
                i12 = 84 - i12;
                if (i10 == i12) {
                    try {
                        this.curChar = this.input_stream.readChar();
                        i9 = i3;
                    } catch (IOException unused) {
                    }
                }
                return i13;
            }
            long j4 = 1 << c;
            while (true) {
                int[] iArr8 = this.jjstateSet;
                i10--;
                int i42 = 62;
                switch (iArr8[i10]) {
                    case 0:
                        char c5 = c2;
                        if (this.curChar == '#') {
                            if (i11 > 1) {
                                i11 = 1;
                            }
                            jjCheckNAddStates(11, c5);
                        }
                        break;
                    case 1:
                        if ((j4 & (-9217)) != 0) {
                            int i43 = i11 > 1 ? 1 : i11;
                            jjCheckNAddStates(11, 13);
                            i11 = i43;
                        }
                        break;
                    case 2:
                        i7 = 1;
                        if ((j4 & 9216) != 0 && i11 > 1) {
                            i11 = i7;
                        }
                        break;
                    case 3:
                        if (this.curChar == '\n') {
                            i7 = 1;
                            if (i11 > 1) {
                                i11 = i7;
                            }
                        }
                        break;
                    case 4:
                        if (this.curChar == '\r') {
                            int i44 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i44 + 1;
                            iArr8[i44] = 3;
                        }
                        break;
                    case 5:
                        if ((j4 & 287948901175001088L) != 0) {
                            jjCheckNAddTwoStates(41, 42);
                        } else {
                            char c6 = this.curChar;
                            if (c6 == '/') {
                                jjAddStates(0, 1);
                            } else if (c6 == '\'') {
                                jjCheckNAddStates(i16, 4);
                            } else if (c6 == '\"') {
                                jjCheckNAddStates(5, 7);
                            } else if (c6 == '$') {
                                if (i11 > 56) {
                                    i11 = 56;
                                }
                                jjCheckNAdd(37);
                            } else if (c6 == '!') {
                                if (i11 > 48) {
                                    i11 = 48;
                                }
                            } else if (c6 == '%') {
                                if (i11 > 46) {
                                    i11 = 46;
                                }
                            } else if (c6 == '<') {
                                int i45 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i45 + 1;
                                iArr8[i45] = 25;
                            } else if (c6 == '>') {
                                int i46 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i46 + 1;
                                iArr8[i46] = 22;
                            } else if (c6 == '=') {
                                int i47 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i47 + 1;
                                iArr8[i47] = 15;
                            } else if (c6 == '&') {
                                int i48 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i48 + 1;
                                iArr8[i48] = 6;
                            } else if (c6 == '#') {
                                int i49 = this.jjnewStateCnt;
                                this.jjnewStateCnt = i49 + 1;
                                iArr8[i49] = 0;
                            }
                        }
                        if ((j4 & 287667426198290432L) != 0) {
                            i8 = i11 > 60 ? 60 : i11;
                            jjCheckNAddTwoStates(39, 40);
                        } else {
                            char c7 = this.curChar;
                            if (c7 == '0') {
                                i8 = i11 > 60 ? 60 : i11;
                                jjCheckNAddStates(8, 10);
                            } else if (c7 != '/') {
                                if (c7 != '<') {
                                    if (c7 != '>') {
                                        if (c7 == '!') {
                                            int[] iArr9 = this.jjstateSet;
                                            int i50 = this.jjnewStateCnt;
                                            this.jjnewStateCnt = i50 + 1;
                                            iArr9[i50] = 19;
                                        }
                                    } else if (i11 > 41) {
                                        i11 = 41;
                                    }
                                } else if (i11 > 43) {
                                    i11 = 43;
                                }
                            } else if (i11 > 47) {
                                i11 = 47;
                            }
                        }
                        i11 = i8;
                        break;
                    case 6:
                        if (this.curChar == '&' && i11 > 35) {
                            i42 = 35;
                            i11 = i42;
                        }
                        break;
                    case 7:
                        if (this.curChar == '&') {
                            int i51 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i51 + 1;
                            iArr8[i51] = 6;
                        }
                        break;
                    case 15:
                        if (this.curChar == '=' && i11 > 37) {
                            i11 = 37;
                        }
                        break;
                    case 16:
                        if (this.curChar == '=') {
                            int i52 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i52 + 1;
                            iArr8[i52] = 15;
                        }
                        break;
                    case 17:
                    case 37:
                        if ((j4 & 287948969894477824L) != 0) {
                            if (i11 > 56) {
                                i11 = 56;
                            }
                            jjCheckNAdd(37);
                        }
                        break;
                    case 19:
                        if (this.curChar == '=' && i11 > 38) {
                            i11 = 38;
                        }
                        break;
                    case 20:
                        if (this.curChar == '!') {
                            int i53 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i53 + 1;
                            iArr8[i53] = 19;
                        }
                        break;
                    case 21:
                        if (this.curChar == '>' && i11 > 41) {
                            i11 = 41;
                        }
                        break;
                    case 22:
                        if (this.curChar == '=' && i11 > 42) {
                            i11 = 42;
                        }
                        break;
                    case 23:
                        if (this.curChar == '>') {
                            int i54 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i54 + 1;
                            iArr8[i54] = 22;
                        }
                        break;
                    case 24:
                        if (this.curChar == '<' && i11 > 43) {
                            i11 = 43;
                        }
                        break;
                    case 25:
                        if (this.curChar == '=' && i11 > 44) {
                            i42 = 44;
                            i11 = i42;
                        }
                        break;
                    case 26:
                        if (this.curChar == '<') {
                            int i55 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i55 + 1;
                            iArr8[i55] = 25;
                        }
                        break;
                    case 27:
                        if (this.curChar == '%' && i11 > 46) {
                            i11 = 46;
                        }
                        break;
                    case 31:
                        if (this.curChar == '/' && i11 > 47) {
                            i11 = 47;
                        }
                        break;
                    case 35:
                        if (this.curChar == '!' && i11 > 48) {
                            i11 = 48;
                        }
                        break;
                    case 36:
                        if (this.curChar == '$') {
                            if (i11 > 56) {
                                i11 = 56;
                            }
                            jjCheckNAdd(37);
                        }
                        break;
                    case 38:
                        if ((j4 & 287667426198290432L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(39, 40);
                        }
                        break;
                    case 39:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(39, 40);
                        }
                        break;
                    case 41:
                        if ((j4 & 287948901175001088L) != 0) {
                            jjCheckNAddTwoStates(41, 42);
                        }
                        break;
                    case 42:
                        if (this.curChar == '.') {
                            jjCheckNAdd(43);
                        }
                        break;
                    case 43:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 61) {
                                i11 = 61;
                            }
                            jjCheckNAddStates(14, 16);
                        }
                        break;
                    case 45:
                        if ((j4 & 43980465111040L) != 0) {
                            jjCheckNAdd(46);
                        }
                        break;
                    case 46:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 61) {
                                i11 = 61;
                            }
                            jjCheckNAddTwoStates(46, 47);
                        }
                        break;
                    case 48:
                        if (this.curChar == '\"') {
                            jjCheckNAddStates(5, 7);
                        }
                        break;
                    case 49:
                        if ((j4 & (-17179878401L)) != 0) {
                            jjCheckNAddStates(5, 7);
                        }
                        break;
                    case 51:
                        if ((j4 & (-9217)) != 0) {
                            jjCheckNAddStates(5, 7);
                        }
                        break;
                    case 52:
                        if (this.curChar == '\"' && i11 > 62) {
                            i11 = i42;
                        }
                        break;
                    case 53:
                        if (this.curChar == '\'') {
                            jjCheckNAddStates(i16, 4);
                        }
                        break;
                    case 54:
                        if ((j4 & (-549755823105L)) != 0) {
                            jjCheckNAddStates(i16, 4);
                        }
                        break;
                    case ParserConstants.IDENTIFIER /* 56 */:
                        if ((j4 & (-9217)) != 0) {
                            jjCheckNAddStates(i16, 4);
                        }
                        break;
                    case ParserConstants.LETTER /* 57 */:
                        if (this.curChar == '\'' && i11 > 62) {
                            i11 = i42;
                        }
                        break;
                    case ParserConstants.DIGIT /* 58 */:
                        if (this.curChar == '0') {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddStates(8, 10);
                        }
                        break;
                    case ParserConstants.REGISTER /* 59 */:
                        if ((j4 & 71776119061217280L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(59, 40);
                        }
                        break;
                    case 61:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (i11 > 60) {
                                i11 = 60;
                            }
                            jjCheckNAddTwoStates(61, 40);
                        }
                        break;
                    case ParserConstants.STRING_LITERAL /* 62 */:
                        if (this.curChar == '/') {
                            jjAddStates(0, 1);
                        }
                        break;
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                        if (this.curChar == '*') {
                            jjCheckNAddTwoStates(i15, 65);
                        }
                        break;
                    case 64:
                        if ((j4 & (-4398046511105L)) != 0) {
                            jjCheckNAddTwoStates(i15, 65);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                        if (this.curChar == '*') {
                            jjCheckNAddStates(17, 19);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                        if ((j4 & (-145135534866433L)) != 0) {
                            jjCheckNAddTwoStates(67, 65);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                        if ((j4 & (-4398046511105L)) != 0) {
                            jjCheckNAddTwoStates(67, 65);
                        }
                        break;
                    case 68:
                        if (this.curChar == '/' && i11 > i16) {
                            i11 = i16;
                        }
                        break;
                    case UCrop.REQUEST_CROP /* 69 */:
                        if (this.curChar == '/') {
                            if (i11 > 3) {
                                i11 = 3;
                            }
                            jjCheckNAddStates(20, 22);
                        }
                        break;
                    case 70:
                        if ((j4 & (-9217)) != 0) {
                            if (i11 > 3) {
                                i11 = 3;
                            }
                            jjCheckNAddStates(20, 22);
                        }
                        break;
                    case 71:
                        if ((j4 & 9216) != 0 && i11 > 3) {
                            i11 = 3;
                        }
                        break;
                    case 72:
                        if (this.curChar == '\n' && i11 > 3) {
                            i11 = 3;
                        }
                        break;
                    case 73:
                        if (this.curChar == c2) {
                            int i56 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i56 + 1;
                            iArr8[i56] = 72;
                        }
                        break;
                    case 75:
                        if ((j4 & 287948969894477824L) != 0) {
                            if (i11 > 56) {
                                i11 = 56;
                            }
                            jjCheckNAdd(37);
                        }
                        break;
                }
                if (i10 != i12) {
                    i15 = 64;
                    i16 = 2;
                    c2 = CharUtils.CR;
                }
            }
            i3 = 1;
            if (i11 != Integer.MAX_VALUE) {
                this.jjmatchedKind = i11;
                this.jjmatchedPos = i13;
                i11 = Integer.MAX_VALUE;
            }
            i13++;
            i10 = this.jjnewStateCnt;
            this.jjnewStateCnt = i12;
            i12 = 84 - i12;
            if (i10 == i12) {
                this.curChar = this.input_stream.readChar();
                i9 = i3;
            }
            return i13;
        }
    }

    private final int jjStopStringLiteralDfa_0(int i, long j) {
        if (i == 0) {
            if ((3848704 & j) != 0) {
                this.jjmatchedKind = 56;
                return 37;
            }
            if ((9007199254740992L & j) != 0) {
                return 6;
            }
            if ((278528 & j) != 0) {
                this.jjmatchedKind = 56;
                return 77;
            }
            if ((18014398509481984L & j) != 0) {
                return 11;
            }
            if ((FileUtils.ONE_TB & j) != 0) {
                this.jjmatchedKind = 48;
                return 19;
            }
            if ((35734127902720L & j) != 0) {
                return 15;
            }
            if ((j & 66560) == 0) {
                return -1;
            }
            this.jjmatchedKind = 56;
            return 17;
        }
        if (i == 1) {
            if ((16384 & j) != 0) {
                this.jjmatchedKind = 38;
                this.jjmatchedPos = 1;
                return 37;
            }
            if ((4176896 & j) == 0) {
                return (512 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 1;
            return 37;
        }
        if (i == 2) {
            if ((55296 & j) != 0) {
                return 37;
            }
            if ((j & 4137984) == 0) {
                return -1;
            }
            if (this.jjmatchedPos != 2) {
                this.jjmatchedKind = 56;
                this.jjmatchedPos = 2;
            }
            return 37;
        }
        if (i == 3) {
            if ((3223552 & j) == 0) {
                return (918528 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 3;
            return 37;
        }
        if (i == 4) {
            if ((2101248 & j) == 0) {
                return (1122304 & j) != 0 ? 37 : -1;
            }
            this.jjmatchedKind = 56;
            this.jjmatchedPos = 4;
            return 37;
        }
        if (i != 5) {
            return -1;
        }
        if ((4096 & j) == 0) {
            return (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE & j) != 0 ? 37 : -1;
        }
        this.jjmatchedKind = 56;
        this.jjmatchedPos = 5;
        return 37;
    }

    private final int jjStartNfa_0(int i, long j) {
        return jjMoveNfa_0(jjStopStringLiteralDfa_0(i, j), i + 1);
    }

    private int jjMoveStringLiteralDfa0_0() {
        char c = this.curChar;
        if (c == '!') {
            return jjMoveStringLiteralDfa1_0(FileUtils.ONE_TB);
        }
        if (c == '&') {
            return jjStartNfaWithStates_0(0, 53, 6);
        }
        if (c == '=') {
            this.jjmatchedKind = 45;
            return jjMoveStringLiteralDfa1_0(549755813888L);
        }
        if (c == '?') {
            this.jjmatchedKind = 33;
            return jjMoveStringLiteralDfa1_0(17179869184L);
        }
        if (c == '[') {
            return jjStopAtPos(0, 27);
        }
        if (c == 'i') {
            return jjMoveStringLiteralDfa1_0(512L);
        }
        if (c == 'n') {
            return jjMoveStringLiteralDfa1_0(278528L);
        }
        if (c == ':') {
            return jjStopAtPos(0, 30);
        }
        if (c == ';') {
            return jjStopAtPos(0, 29);
        }
        if (c == ']') {
            return jjStopAtPos(0, 28);
        }
        if (c == '^') {
            return jjStopAtPos(0, 55);
        }
        if (c == 'e') {
            return jjMoveStringLiteralDfa1_0(66560L);
        }
        if (c == 'f') {
            return jjMoveStringLiteralDfa1_0(1054720L);
        }
        if (c == 'v') {
            return jjMoveStringLiteralDfa1_0(32768L);
        }
        if (c != 'w') {
            switch (c) {
                case '(':
                    return jjStopAtPos(0, 23);
                case ')':
                    return jjStopAtPos(0, 24);
                case '*':
                    return jjStopAtPos(0, 51);
                case '+':
                    return jjStopAtPos(0, 49);
                case ',':
                    return jjStopAtPos(0, 31);
                case '-':
                    return jjStopAtPos(0, 50);
                case '.':
                    return jjStopAtPos(0, 32);
                default:
                    switch (c) {
                        case 'r':
                            return jjMoveStringLiteralDfa1_0(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                        case ModuleDescriptor.MODULE_VERSION /* 115 */:
                            return jjMoveStringLiteralDfa1_0(PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
                        case 't':
                            return jjMoveStringLiteralDfa1_0(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                        default:
                            switch (c) {
                                case '{':
                                    return jjStopAtPos(0, 25);
                                case '|':
                                    return jjStartNfaWithStates_0(0, 54, 11);
                                case '}':
                                    return jjStopAtPos(0, 26);
                                case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                    return jjStopAtPos(0, 52);
                                default:
                                    return jjMoveNfa_0(5, 0);
                            }
                    }
            }
        }
        return jjMoveStringLiteralDfa1_0(8192L);
    }

    private int jjMoveStringLiteralDfa1_0(long j) {
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c != ':') {
                if (c == 'a') {
                    return jjMoveStringLiteralDfa2_0(j, 1081344L);
                }
                if (c == 'o') {
                    return jjMoveStringLiteralDfa2_0(j, 6144L);
                }
                if (c == 'r') {
                    return jjMoveStringLiteralDfa2_0(j, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                }
                if (c == 'u') {
                    return jjMoveStringLiteralDfa2_0(j, PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                }
                if (c != '~') {
                    if (c == 'e') {
                        return jjMoveStringLiteralDfa2_0(j, 2113536L);
                    }
                    if (c != 'f') {
                        if (c == 'h') {
                            return jjMoveStringLiteralDfa2_0(j, 8192L);
                        }
                        if (c == 'i') {
                            return jjMoveStringLiteralDfa2_0(j, PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
                        }
                        if (c == 'l') {
                            return jjMoveStringLiteralDfa2_0(j, 1024L);
                        }
                        if (c == 'm') {
                            return jjMoveStringLiteralDfa2_0(j, 65536L);
                        }
                    } else if ((512 & j) != 0) {
                        return jjStartNfaWithStates_0(1, 9, 37);
                    }
                } else {
                    if ((549755813888L & j) != 0) {
                        return jjStopAtPos(1, 39);
                    }
                    if ((FileUtils.ONE_TB & j) != 0) {
                        return jjStopAtPos(1, 40);
                    }
                }
            } else if ((17179869184L & j) != 0) {
                return jjStopAtPos(1, 34);
            }
            return jjStartNfa_0(0, j);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_0(0, j);
            return 1;
        }
    }

    private int jjMoveStringLiteralDfa2_0(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_0(0, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'i') {
                return jjMoveStringLiteralDfa3_0(j3, 8192L);
            }
            if (c == 'l') {
                return jjMoveStringLiteralDfa3_0(j3, 1310720L);
            }
            if (c == 'p') {
                return jjMoveStringLiteralDfa3_0(j3, 65536L);
            }
            if (c != 'w') {
                if (c != 'z') {
                    switch (c) {
                        case 'r':
                            if ((2048 & j3) != 0) {
                                this.jjmatchedKind = 11;
                                this.jjmatchedPos = 2;
                            } else if ((32768 & j3) != 0) {
                                return jjStartNfaWithStates_0(2, 15, 37);
                            }
                            return jjMoveStringLiteralDfa3_0(j3, 4096L);
                        case ModuleDescriptor.MODULE_VERSION /* 115 */:
                            return jjMoveStringLiteralDfa3_0(j3, 1024L);
                        case 't':
                            return jjMoveStringLiteralDfa3_0(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                        case 'u':
                            return jjMoveStringLiteralDfa3_0(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
                    }
                }
                return jjMoveStringLiteralDfa3_0(j3, PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
            }
            if ((16384 & j3) != 0) {
                return jjStartNfaWithStates_0(2, 14, 37);
            }
            return jjStartNfa_0(1, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_0(1, j3);
            return 2;
        }
    }

    private int jjMoveStringLiteralDfa3_0(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_0(1, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'e') {
                if ((1024 & j3) != 0) {
                    return jjStartNfaWithStates_0(3, 10, 37);
                }
                if ((PlaybackStateCompat.ACTION_PREPARE_FROM_URI & j3) != 0) {
                    return jjStartNfaWithStates_0(3, 17, 37);
                }
                if ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED & j3) != 0) {
                    return jjStartNfaWithStates_0(3, 19, 37);
                }
                return jjMoveStringLiteralDfa4_0(j3, 4096L);
            }
            if (c == 'l') {
                if ((PlaybackStateCompat.ACTION_SET_REPEAT_MODE & j3) != 0) {
                    return jjStartNfaWithStates_0(3, 18, 37);
                }
                return jjMoveStringLiteralDfa4_0(j3, 8192L);
            }
            switch (c) {
                case ModuleDescriptor.MODULE_VERSION /* 115 */:
                    return jjMoveStringLiteralDfa4_0(j3, 1048576L);
                case 't':
                    return jjMoveStringLiteralDfa4_0(j3, 65536L);
                case 'u':
                    return jjMoveStringLiteralDfa4_0(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                default:
                    return jjStartNfa_0(2, j3);
            }
        } catch (IOException unused) {
            jjStopStringLiteralDfa_0(2, j3);
            return 3;
        }
    }

    private int jjMoveStringLiteralDfa4_0(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_0(2, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'a') {
                return jjMoveStringLiteralDfa5_0(j3, 4096L);
            }
            if (c != 'e') {
                if (c == 'r') {
                    return jjMoveStringLiteralDfa5_0(j3, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
                }
                if (c == 'y' && (65536 & j3) != 0) {
                    return jjStartNfaWithStates_0(4, 16, 37);
                }
            } else {
                if ((8192 & j3) != 0) {
                    return jjStartNfaWithStates_0(4, 13, 37);
                }
                if ((1048576 & j3) != 0) {
                    return jjStartNfaWithStates_0(4, 20, 37);
                }
            }
            return jjStartNfa_0(3, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_0(3, j3);
            return 4;
        }
    }

    private int jjMoveStringLiteralDfa5_0(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_0(3, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'c') {
                return jjMoveStringLiteralDfa6_0(j3, 4096L);
            }
            if (c == 'n' && (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE & j3) != 0) {
                return jjStartNfaWithStates_0(5, 21, 37);
            }
            return jjStartNfa_0(4, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_0(4, j3);
            return 5;
        }
    }

    private int jjMoveStringLiteralDfa6_0(long j, long j2) {
        long j3 = j2 & j;
        if (j3 == 0) {
            return jjStartNfa_0(4, j);
        }
        try {
            char c = this.input_stream.readChar();
            this.curChar = c;
            if (c == 'h' && (4096 & j3) != 0) {
                return jjStartNfaWithStates_0(6, 12, 37);
            }
            return jjStartNfa_0(5, j3);
        } catch (IOException unused) {
            jjStopStringLiteralDfa_0(5, j3);
            return 6;
        }
    }

    private int jjStartNfaWithStates_0(int i, int i2, int i3) {
        this.jjmatchedKind = i2;
        this.jjmatchedPos = i;
        try {
            this.curChar = this.input_stream.readChar();
            return jjMoveNfa_0(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:187:0x02cb A[PHI: r21
      0x02cb: PHI (r21v21 char) = (r21v14 char), (r21v22 char) binds: [B:290:0x0440, B:186:0x02c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:200:0x02f6 A[PHI: r21
      0x02f6: PHI (r21v18 char) = (r21v14 char), (r21v19 char) binds: [B:293:0x0446, B:199:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:222:0x0349 A[PHI: r4
      0x0349: PHI (r4v48 char) = 
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v62 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v63 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v69 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v71 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v73 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v75 char)
      (r4v47 char)
      (r4v77 char)
      (r4v47 char)
      (r4v79 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v81 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v83 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v85 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v86 char)
      (r4v47 char)
      (r4v88 char)
      (r4v47 char)
      (r4v90 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v92 char)
      (r4v47 char)
      (r4v93 char)
      (r4v47 char)
      (r4v95 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v47 char)
      (r4v99 char)
     binds: [B:10:0x0047, B:227:0x0361, B:229:0x0365, B:224:0x0351, B:225:0x0353, B:219:0x0344, B:220:0x0346, B:221:0x0348, B:216:0x0333, B:217:0x0335, B:210:0x0324, B:214:0x032b, B:205:0x030f, B:207:0x0313, B:202:0x02fe, B:203:0x0300, B:196:0x02ee, B:198:0x02f2, B:192:0x02e3, B:193:0x02e5, B:189:0x02d1, B:190:0x02d3, B:183:0x02c3, B:185:0x02c7, B:178:0x02b5, B:180:0x02b9, B:181:0x02bb, B:175:0x02a3, B:176:0x02a5, B:170:0x0293, B:172:0x0297, B:166:0x028a, B:167:0x028c, B:168:0x028e, B:162:0x027f, B:163:0x0281, B:156:0x026f, B:160:0x0276, B:153:0x0264, B:154:0x0266, B:146:0x024d, B:151:0x0257, B:140:0x023c, B:144:0x0244, B:133:0x0222, B:138:0x022b, B:130:0x0213, B:131:0x0215, B:127:0x0206, B:128:0x0208, B:120:0x01f1, B:125:0x01fb, B:117:0x01e6, B:118:0x01e8, B:110:0x01cc, B:115:0x01d6, B:107:0x01c1, B:108:0x01c3, B:104:0x01b2, B:105:0x01b4, B:101:0x019a, B:102:0x019c, B:97:0x018d, B:98:0x018f, B:94:0x0182, B:95:0x0184, B:91:0x0173, B:92:0x0175, B:88:0x015b, B:89:0x015d, B:99:0x0191, B:84:0x0150, B:85:0x0152, B:78:0x013b, B:82:0x0143, B:72:0x0129, B:76:0x0130, B:65:0x0111, B:70:0x011a, B:62:0x0102, B:63:0x0104, B:59:0x00f7, B:60:0x00f9, B:56:0x00ec, B:57:0x00ee, B:53:0x00da, B:54:0x00dc, B:50:0x00cf, B:51:0x00d1, B:47:0x00bd, B:48:0x00bf, B:42:0x00ac, B:44:0x00af, B:45:0x00b1, B:36:0x009d, B:40:0x00a3, B:30:0x008e, B:34:0x0094, B:26:0x007f, B:27:0x0081, B:22:0x0074, B:23:0x0076, B:19:0x0062, B:20:0x0064, B:13:0x0055, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:272:0x040b  */
    /* JADX WARN: Code duplicated, block: B:274:0x040f  */
    /* JADX WARN: Code duplicated, block: B:275:0x0412  */
    /* JADX WARN: Code duplicated, block: B:278:0x041d  */
    /* JADX WARN: Code duplicated, block: B:280:0x0425 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:281:0x0427  */
    /* JADX WARN: Code duplicated, block: B:282:0x042a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0432  */
    /* JADX WARN: Code duplicated, block: B:286:0x0436 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x0438  */
    /* JADX WARN: Code duplicated, block: B:288:0x043c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:289:0x043e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:292:0x0444 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:293:0x0446 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x044a  */
    /* JADX WARN: Code duplicated, block: B:297:0x044e  */
    /* JADX WARN: Code duplicated, block: B:298:0x045c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0460  */
    /* JADX WARN: Code duplicated, block: B:312:0x0496 A[PHI: r2 r21
      0x0496: PHI (r2v88 char) = (r2v87 char), (r2v90 char) binds: [B:311:0x0494, B:307:0x0486] A[DONT_GENERATE, DONT_INLINE]
      0x0496: PHI (r21v8 char) = (r21v7 char), (r21v9 char) binds: [B:311:0x0494, B:307:0x0486] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:351:0x051c A[PHI: r4
      0x051c: PHI (r4v10 char) = 
      (r4v9 char)
      (r4v9 char)
      (r4v9 char)
      (r4v9 char)
      (r4v40 char)
      (r4v9 char)
      (r4v9 char)
      (r4v9 char)
      (r4v9 char)
      (r4v41 char)
      (r4v9 char)
      (r4v9 char)
      (r4v42 char)
     binds: [B:332:0x04e3, B:353:0x0526, B:348:0x0517, B:349:0x0519, B:350:0x051b, B:345:0x0507, B:346:0x0509, B:340:0x04f9, B:342:0x04fd, B:343:0x04ff, B:335:0x04eb, B:337:0x04ef, B:338:0x04f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:461:0x0771 A[PHI: r10
      0x0771: PHI (r10v41 char) = (r10v33 char), (r10v42 char) binds: [B:460:0x076f, B:449:0x0732] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:489:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:593:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:601:0x09dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x09e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    private int jjMoveNfa_0(int i, int i2) {
        int i3;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        this.jjnewStateCnt = 86;
        this.jjstateSet[0] = i;
        int i4 = 1;
        int i5 = 1;
        char c6 = 65535;
        int i6 = 0;
        int i7 = i2;
        while (true) {
            int i8 = this.jjround + i4;
            this.jjround = i8;
            if (i8 == Integer.MAX_VALUE) {
                ReInitRounds();
            }
            char c7 = this.curChar;
            int i9 = 67;
            char c8 = CharUtils.CR;
            char c9 = 3;
            char c10 = IOUtils.DIR_SEPARATOR_UNIX;
            if (c7 >= '@') {
                char c11 = 3;
                if (c7 < 128) {
                    long j = 1 << (c7 & '?');
                    while (true) {
                        int[] iArr = this.jjstateSet;
                        i5--;
                        switch (iArr[i5]) {
                            case 1:
                                if (c6 > 1) {
                                    c6 = 1;
                                }
                                jjAddStates(11, 13);
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 6:
                            case 7:
                            case 15:
                            case 16:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 31:
                            case 35:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 43:
                            case 44:
                            case 45:
                            case 47:
                            case 48:
                            case 50:
                            case 54:
                            case 55:
                            case ParserConstants.REGISTER /* 59 */:
                            case 60:
                            case 61:
                            case 64:
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                            case 70:
                            case 71:
                            case 73:
                            case 74:
                            case 75:
                            default:
                                break;
                            case 5:
                                if ((j & 576460745995190271L) != 0) {
                                    if (c6 > '8') {
                                        c6 = '8';
                                    }
                                    jjCheckNAdd(37);
                                } else if (this.curChar == '|') {
                                    int i10 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i10 + 1;
                                    iArr[i10] = 11;
                                }
                                char c12 = this.curChar;
                                if (c12 == 'l') {
                                    jjAddStates(51, 52);
                                } else if (c12 == 'g') {
                                    jjAddStates(53, 54);
                                } else if (c12 == 'n') {
                                    jjAddStates(55, 56);
                                } else if (c12 == 'd') {
                                    int[] iArr2 = this.jjstateSet;
                                    int i11 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i11 + 1;
                                    iArr2[i11] = 33;
                                } else if (c12 == 'm') {
                                    int[] iArr3 = this.jjstateSet;
                                    int i12 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i12 + 1;
                                    iArr3[i12] = 29;
                                } else if (c12 == 'e') {
                                    int[] iArr4 = this.jjstateSet;
                                    int i13 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i13 + 1;
                                    iArr4[i13] = 17;
                                } else if (c12 == 'o') {
                                    int[] iArr5 = this.jjstateSet;
                                    int i14 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i14 + 1;
                                    iArr5[i14] = 13;
                                } else if (c12 == 'a') {
                                    int[] iArr6 = this.jjstateSet;
                                    int i15 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i15 + 1;
                                    iArr6[i15] = 9;
                                }
                                break;
                            case 8:
                                if (this.curChar == 'd' && c6 > '#') {
                                    c6 = '#';
                                }
                                break;
                            case 9:
                                if (this.curChar == 'n') {
                                    int i16 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i16 + 1;
                                    iArr[i16] = 8;
                                }
                                break;
                            case 10:
                                if (this.curChar == 'a') {
                                    int i17 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i17 + 1;
                                    iArr[i17] = 9;
                                }
                                break;
                            case 11:
                                if (this.curChar == '|' && c6 > '$') {
                                    c6 = '$';
                                }
                                break;
                            case 12:
                                if (this.curChar == '|') {
                                    int i18 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i18 + 1;
                                    iArr[i18] = 11;
                                }
                                break;
                            case 13:
                                if (this.curChar == 'r' && c6 > '$') {
                                    c6 = '$';
                                }
                                break;
                            case 14:
                                if (this.curChar == 'o') {
                                    int i19 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i19 + 1;
                                    iArr[i19] = 13;
                                }
                                break;
                            case 17:
                                if ((j & 576460745995190271L) != 0) {
                                    if (c6 > '8') {
                                        c6 = '8';
                                    }
                                    jjCheckNAdd(37);
                                }
                                if (this.curChar == 'q' && c6 > '%') {
                                    c6 = '%';
                                }
                                break;
                            case 18:
                                if (this.curChar == 'e') {
                                    int i20 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i20 + 1;
                                    iArr[i20] = 17;
                                }
                                break;
                            case 28:
                                if (this.curChar == 'd') {
                                    c = '.';
                                    if (c6 > '.') {
                                        c6 = c;
                                    }
                                }
                                break;
                            case 29:
                                if (this.curChar == 'o') {
                                    int i21 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i21 + 1;
                                    iArr[i21] = 28;
                                }
                                break;
                            case 30:
                                if (this.curChar == 'm') {
                                    int i22 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i22 + 1;
                                    iArr[i22] = 29;
                                }
                                break;
                            case 32:
                                if (this.curChar == 'v') {
                                    c = IOUtils.DIR_SEPARATOR_UNIX;
                                    if (c6 > '/') {
                                        c6 = c;
                                    }
                                }
                                break;
                            case 33:
                                if (this.curChar == 'i') {
                                    int i23 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i23 + 1;
                                    iArr[i23] = 32;
                                }
                                break;
                            case 34:
                                if (this.curChar == 'd') {
                                    int i24 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i24 + 1;
                                    iArr[i24] = 33;
                                }
                                break;
                            case 36:
                                if ((j & 576460745995190271L) != 0) {
                                    if (c6 > '8') {
                                        c6 = '8';
                                    }
                                    jjCheckNAdd(37);
                                }
                                break;
                            case 37:
                                if ((j & 576460745995190271L) != 0) {
                                    if (c6 > '8') {
                                        c6 = '8';
                                    }
                                    jjCheckNAdd(37);
                                }
                                break;
                            case 42:
                                if ((j & 18691697676544L) != 0 && c6 > '<') {
                                    c6 = '<';
                                }
                                break;
                            case 46:
                                if ((j & 137438953504L) != 0) {
                                    jjAddStates(57, 58);
                                }
                                break;
                            case 49:
                                if ((j & 360777252948L) != 0) {
                                    if (c6 > '=') {
                                        c6 = '=';
                                    }
                                }
                                break;
                            case 51:
                                if ((j & (-268435457)) != 0) {
                                    jjCheckNAddStates(36, 38);
                                }
                                break;
                            case 52:
                                if (this.curChar == '\\') {
                                    int i25 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i25 + 1;
                                    iArr[i25] = 53;
                                }
                                break;
                            case 53:
                                jjCheckNAddStates(36, 38);
                                break;
                            case ParserConstants.IDENTIFIER /* 56 */:
                                if ((j & (-268435457)) != 0) {
                                    jjCheckNAddStates(33, 35);
                                }
                                break;
                            case ParserConstants.LETTER /* 57 */:
                                if (this.curChar == '\\') {
                                    int i26 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i26 + 1;
                                    iArr[i26] = 58;
                                }
                                break;
                            case ParserConstants.DIGIT /* 58 */:
                                jjCheckNAddStates(33, 35);
                                break;
                            case ParserConstants.STRING_LITERAL /* 62 */:
                                if ((j & 72057594054705152L) != 0) {
                                    jjCheckNAdd(63);
                                }
                                break;
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                if ((j & 541165879422L) != 0) {
                                    char c13 = c6 > '<' ? Typography.less : c6;
                                    jjCheckNAddTwoStates(63, 42);
                                    c6 = c13;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                jjCheckNAddTwoStates(66, 67);
                                break;
                            case 68:
                            case UCrop.REQUEST_CROP /* 69 */:
                                jjCheckNAddTwoStates(69, 67);
                                break;
                            case 72:
                                if (c6 > c11) {
                                    c6 = 3;
                                }
                                jjAddStates(48, 50);
                                break;
                            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                                if (this.curChar == 'n') {
                                    jjAddStates(55, 56);
                                }
                                break;
                            case 77:
                                if ((j & 576460745995190271L) != 0) {
                                    if (c6 > '8') {
                                        c6 = '8';
                                    }
                                    jjCheckNAdd(37);
                                }
                                char c14 = this.curChar;
                                if (c14 == 'o') {
                                    int[] iArr7 = this.jjstateSet;
                                    int i27 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i27 + 1;
                                    iArr7[i27] = 78;
                                } else if (c14 == 'e' && c6 > '&') {
                                    c6 = Typography.amp;
                                }
                                break;
                            case 78:
                                if (this.curChar == 't' && c6 > '0') {
                                    c6 = '0';
                                }
                                break;
                            case 79:
                                if (this.curChar == 'o') {
                                    int i28 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i28 + 1;
                                    iArr[i28] = 78;
                                }
                                break;
                            case 80:
                                if (this.curChar == 'g') {
                                    jjAddStates(53, 54);
                                }
                                break;
                            case 81:
                                if (this.curChar == 't') {
                                    if (c6 > ')') {
                                        c6 = ')';
                                    }
                                }
                                break;
                            case 82:
                                if (this.curChar == 'e' && c6 > '*') {
                                    c6 = '*';
                                }
                                break;
                            case 83:
                                if (this.curChar == 'l') {
                                    jjAddStates(51, 52);
                                }
                                break;
                            case 84:
                                if (this.curChar == 't' && c6 > '+') {
                                    c6 = '+';
                                }
                                break;
                            case 85:
                                if (this.curChar == 'e' && c6 > ',') {
                                    c6 = ',';
                                }
                                break;
                        }
                        if (i5 != i6) {
                            c11 = 3;
                        }
                    }
                } else {
                    int i29 = c7 >> '\b';
                    int i30 = c7 >> 14;
                    long j2 = 1 << (i29 & 63);
                    int i31 = (c7 & 255) >> 6;
                    long j3 = 1 << (c7 & '?');
                    do {
                        i5--;
                        int i32 = this.jjstateSet[i5];
                        if (i32 != 1) {
                            if (i32 == 51 || i32 == 53) {
                                if (jjCanMove_1(i29, i30, i31, j2, j3)) {
                                    jjCheckNAddStates(36, 38);
                                }
                            } else if (i32 == 56 || i32 == 58) {
                                if (jjCanMove_1(i29, i30, i31, j2, j3)) {
                                    jjCheckNAddStates(33, 35);
                                }
                            } else if (i32 != 66) {
                                if (i32 != 72) {
                                    if ((i32 == 68 || i32 == 69) && jjCanMove_0(i29, i30, i31, j2, j3)) {
                                        jjCheckNAddTwoStates(69, 67);
                                    }
                                } else if (jjCanMove_0(i29, i30, i31, j2, j3)) {
                                    if (c6 > 3) {
                                        c6 = 3;
                                    }
                                    jjAddStates(48, 50);
                                    i3 = 1;
                                }
                            } else if (jjCanMove_0(i29, i30, i31, j2, j3)) {
                                jjCheckNAddTwoStates(66, 67);
                            }
                        } else if (jjCanMove_0(i29, i30, i31, j2, j3)) {
                            i3 = 1;
                            if (c6 > 1) {
                                c6 = 1;
                            }
                            jjAddStates(11, 13);
                        }
                        i3 = 1;
                    } while (i5 != i6);
                }
                if (c6 != 65535) {
                    this.jjmatchedKind = c6;
                    this.jjmatchedPos = i7;
                    c6 = 65535;
                }
                i7++;
                i5 = this.jjnewStateCnt;
                this.jjnewStateCnt = i6;
                i6 = 86 - i6;
                if (i5 == i6) {
                    try {
                        this.curChar = this.input_stream.readChar();
                        i4 = i3;
                    } catch (IOException unused) {
                    }
                }
                return i7;
            }
            long j4 = 1 << c7;
            while (true) {
                int[] iArr8 = this.jjstateSet;
                i5--;
                switch (iArr8[i5]) {
                    case 0:
                        char c15 = c8;
                        c2 = c9;
                        if (this.curChar == '#') {
                            if (c6 > 1) {
                                c6 = 1;
                            }
                            jjCheckNAddStates(11, c15);
                        }
                        break;
                    case 1:
                        c2 = c9;
                        if ((j4 & (-9217)) != 0) {
                            if (c6 > 1) {
                                c6 = 1;
                            }
                            jjCheckNAddStates(11, 13);
                        }
                        break;
                    case 2:
                        c2 = c9;
                        c3 = 1;
                        if ((j4 & 9216) != 0 && c6 > 1) {
                            c6 = c3;
                        }
                        break;
                    case 3:
                        c2 = c9;
                        if (this.curChar == '\n') {
                            c3 = 1;
                            if (c6 > 1) {
                                c6 = c3;
                            }
                        }
                        break;
                    case 4:
                        c2 = c9;
                        if (this.curChar == '\r') {
                            int i33 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i33 + 1;
                            iArr8[i33] = c2;
                        }
                        break;
                    case 5:
                        if ((j4 & 287948901175001088L) != 0) {
                            jjCheckNAddTwoStates(43, 44);
                        } else {
                            char c16 = this.curChar;
                            if (c16 == c10) {
                                jjAddStates(31, 32);
                            } else if (c16 == '\'') {
                                c2 = c9;
                                jjCheckNAddStates(33, 35);
                            } else {
                                c2 = c9;
                                if (c16 == '\"') {
                                    jjCheckNAddStates(36, 38);
                                } else if (c16 == '#') {
                                    jjCheckNAdd(39);
                                } else if (c16 == '$') {
                                    if (c6 > '8') {
                                        c6 = '8';
                                    }
                                    jjCheckNAdd(37);
                                } else if (c16 == '!') {
                                    if (c6 > '0') {
                                        c6 = '0';
                                    }
                                } else if (c16 == '%') {
                                    if (c6 > '.') {
                                        c6 = '.';
                                    }
                                } else if (c16 == '<') {
                                    int i34 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i34 + 1;
                                    iArr8[i34] = 25;
                                } else if (c16 == '>') {
                                    int i35 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i35 + 1;
                                    iArr8[i35] = 22;
                                } else if (c16 == '=') {
                                    int i36 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i36 + 1;
                                    iArr8[i36] = 15;
                                } else if (c16 == '&') {
                                    int i37 = this.jjnewStateCnt;
                                    this.jjnewStateCnt = i37 + 1;
                                    iArr8[i37] = 6;
                                }
                            }
                            if ((j4 & 287667426198290432L) != 0) {
                                if (c6 > '<') {
                                    c5 = '<';
                                } else {
                                    c5 = c6;
                                }
                                jjCheckNAddTwoStates(41, 42);
                            } else {
                                c4 = this.curChar;
                                if (c4 == '0') {
                                    if (c6 > '<') {
                                        c5 = '<';
                                    } else {
                                        c5 = c6;
                                    }
                                    jjCheckNAddStates(39, 41);
                                } else if (c4 == '/') {
                                    if (c4 == '<') {
                                        if (c4 == '>') {
                                            if (c4 == '!') {
                                                int[] iArr9 = this.jjstateSet;
                                                int i38 = this.jjnewStateCnt;
                                                this.jjnewStateCnt = i38 + 1;
                                                iArr9[i38] = 19;
                                            } else if (c4 == '#') {
                                                int[] iArr10 = this.jjstateSet;
                                                int i39 = this.jjnewStateCnt;
                                                this.jjnewStateCnt = i39 + 1;
                                                iArr10[i39] = 0;
                                            }
                                        } else if (c6 > ')') {
                                            c6 = ')';
                                        }
                                    } else if (c6 > '+') {
                                        c6 = '+';
                                    }
                                } else if (c6 > '/') {
                                    c6 = IOUtils.DIR_SEPARATOR_UNIX;
                                }
                            }
                            c6 = c5;
                        }
                        c2 = c9;
                        if ((j4 & 287667426198290432L) != 0) {
                            if (c6 > '<') {
                                c5 = '<';
                            } else {
                                c5 = c6;
                            }
                            jjCheckNAddTwoStates(41, 42);
                        } else {
                            c4 = this.curChar;
                            if (c4 == '0') {
                                if (c6 > '<') {
                                    c5 = '<';
                                } else {
                                    c5 = c6;
                                }
                                jjCheckNAddStates(39, 41);
                            } else if (c4 == '/') {
                                if (c4 == '<') {
                                    if (c4 == '>') {
                                        if (c4 == '!') {
                                            int[] iArr11 = this.jjstateSet;
                                            int i310 = this.jjnewStateCnt;
                                            this.jjnewStateCnt = i310 + 1;
                                            iArr11[i310] = 19;
                                        } else if (c4 == '#') {
                                            int[] iArr12 = this.jjstateSet;
                                            int i311 = this.jjnewStateCnt;
                                            this.jjnewStateCnt = i311 + 1;
                                            iArr12[i311] = 0;
                                        }
                                    } else if (c6 > ')') {
                                        c6 = ')';
                                    }
                                } else if (c6 > '+') {
                                    c6 = '+';
                                }
                            } else if (c6 > '/') {
                                c6 = IOUtils.DIR_SEPARATOR_UNIX;
                            }
                        }
                        c6 = c5;
                        break;
                    case 6:
                        if (this.curChar == '&' && c6 > '#') {
                            c2 = c9;
                            c6 = '#';
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 7:
                        if (this.curChar == '&') {
                            int i40 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i40 + 1;
                            iArr8[i40] = 6;
                        }
                        c2 = c9;
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 18:
                    case 28:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 34:
                    case 42:
                    case 46:
                    case 49:
                    case 52:
                    case ParserConstants.LETTER /* 57 */:
                    case ParserConstants.STRING_LITERAL /* 62 */:
                    case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                    default:
                        c2 = c9;
                        break;
                    case 15:
                        if (this.curChar == '=' && c6 > '%') {
                            c6 = '%';
                        }
                        c2 = c9;
                        break;
                    case 16:
                        if (this.curChar == '=') {
                            int i41 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i41 + 1;
                            iArr8[i41] = 15;
                        }
                        c2 = c9;
                        break;
                    case 17:
                    case 37:
                        if ((j4 & 287948969894477824L) != 0) {
                            if (c6 > '8') {
                                c6 = '8';
                            }
                            jjCheckNAdd(37);
                        }
                        c2 = c9;
                        break;
                    case 19:
                        if (this.curChar == '=' && c6 > '&') {
                            c2 = c9;
                            c6 = Typography.amp;
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 20:
                        if (this.curChar == '!') {
                            int i42 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i42 + 1;
                            iArr8[i42] = 19;
                        }
                        c2 = c9;
                        break;
                    case 21:
                        if (this.curChar == '>' && c6 > ')') {
                            c2 = c9;
                            c6 = ')';
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 22:
                        if (this.curChar == '=' && c6 > '*') {
                            c2 = c9;
                            c6 = '*';
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 23:
                        if (this.curChar == '>') {
                            int i43 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i43 + 1;
                            iArr8[i43] = 22;
                        }
                        c2 = c9;
                        break;
                    case 24:
                        if (this.curChar == '<' && c6 > '+') {
                            c2 = c9;
                            c6 = '+';
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 25:
                        if (this.curChar == '=' && c6 > ',') {
                            c6 = ',';
                        }
                        c2 = c9;
                        break;
                    case 26:
                        if (this.curChar == '<') {
                            int i44 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i44 + 1;
                            iArr8[i44] = 25;
                        }
                        c2 = c9;
                        break;
                    case 27:
                        if (this.curChar == '%' && c6 > '.') {
                            c2 = c9;
                            c6 = '.';
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 31:
                        if (this.curChar == c10 && c6 > c10) {
                            c6 = c10;
                        }
                        c2 = c9;
                        break;
                    case 35:
                        if (this.curChar == '!' && c6 > '0') {
                            c2 = c9;
                            c6 = '0';
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 36:
                        if (this.curChar == '$') {
                            if (c6 > '8') {
                                c6 = '8';
                            }
                            jjCheckNAdd(37);
                        }
                        c2 = c9;
                        break;
                    case 38:
                        if (this.curChar == '#') {
                            jjCheckNAdd(39);
                        }
                        c2 = c9;
                        break;
                    case 39:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (c6 > ';') {
                                c6 = ';';
                            }
                            jjCheckNAdd(39);
                        }
                        c2 = c9;
                        break;
                    case 40:
                        if ((j4 & 287667426198290432L) != 0) {
                            if (c6 > '<') {
                                c6 = Typography.less;
                            }
                            jjCheckNAddTwoStates(41, 42);
                        }
                        c2 = c9;
                        break;
                    case 41:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (c6 > '<') {
                                c6 = '<';
                            }
                            jjCheckNAddTwoStates(41, 42);
                        }
                        c2 = c9;
                        break;
                    case 43:
                        if ((j4 & 287948901175001088L) != 0) {
                            jjCheckNAddTwoStates(43, 44);
                        }
                        c2 = c9;
                        break;
                    case 44:
                        if (this.curChar == '.') {
                            jjCheckNAdd(45);
                        }
                        c2 = c9;
                        break;
                    case 45:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (c6 > '=') {
                                c6 = '=';
                            }
                            jjCheckNAddStates(42, 44);
                        }
                        c2 = c9;
                        break;
                    case 47:
                        if ((j4 & 43980465111040L) != 0) {
                            jjCheckNAdd(48);
                        }
                        c2 = c9;
                        break;
                    case 48:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (c6 > '=') {
                                c6 = '=';
                            }
                            jjCheckNAddTwoStates(48, 49);
                        }
                        c2 = c9;
                        break;
                    case 50:
                        if (this.curChar == '\"') {
                            jjCheckNAddStates(36, 38);
                        }
                        c2 = c9;
                        break;
                    case 51:
                        if ((j4 & (-17179878401L)) != 0) {
                            jjCheckNAddStates(36, 38);
                        }
                        c2 = c9;
                        break;
                    case 53:
                        if ((j4 & (-9217)) != 0) {
                            jjCheckNAddStates(36, 38);
                        }
                        c2 = c9;
                        break;
                    case 54:
                        if (this.curChar == '\"' && c6 > '>') {
                            c6 = '>';
                        }
                        c2 = c9;
                        break;
                    case 55:
                        if (this.curChar == '\'') {
                            jjCheckNAddStates(33, 35);
                        }
                        c2 = c9;
                        break;
                    case ParserConstants.IDENTIFIER /* 56 */:
                        if ((j4 & (-549755823105L)) != 0) {
                            jjCheckNAddStates(33, 35);
                        }
                        c2 = c9;
                        break;
                    case ParserConstants.DIGIT /* 58 */:
                        if ((j4 & (-9217)) != 0) {
                            jjCheckNAddStates(33, 35);
                        }
                        c2 = c9;
                        break;
                    case ParserConstants.REGISTER /* 59 */:
                        if (this.curChar == '\'' && c6 > '>') {
                            c6 = '>';
                        }
                        c2 = c9;
                        break;
                    case 60:
                        if (this.curChar == '0') {
                            if (c6 > '<') {
                                c6 = Typography.less;
                            }
                            jjCheckNAddStates(39, 41);
                        }
                        c2 = c9;
                        break;
                    case 61:
                        if ((j4 & 71776119061217280L) != 0) {
                            if (c6 > '<') {
                                c6 = '<';
                            }
                            jjCheckNAddTwoStates(61, 42);
                        }
                        c2 = c9;
                        break;
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                        if ((j4 & 287948901175001088L) != 0) {
                            if (c6 > '<') {
                                c6 = '<';
                            }
                            jjCheckNAddTwoStates(63, 42);
                        }
                        c2 = c9;
                        break;
                    case 64:
                        if (this.curChar == c10) {
                            jjAddStates(31, 32);
                        }
                        c2 = c9;
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                        if (this.curChar == '*') {
                            jjCheckNAddTwoStates(66, i9);
                        }
                        c2 = c9;
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                        if ((j4 & (-4398046511105L)) != 0) {
                            jjCheckNAddTwoStates(66, i9);
                        }
                        c2 = c9;
                        break;
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                        if (this.curChar == '*') {
                            jjCheckNAddStates(45, c10);
                        }
                        c2 = c9;
                        break;
                    case 68:
                        if ((j4 & (-145135534866433L)) != 0) {
                            jjCheckNAddTwoStates(69, i9);
                        }
                        c2 = c9;
                        break;
                    case UCrop.REQUEST_CROP /* 69 */:
                        if ((j4 & (-4398046511105L)) != 0) {
                            jjCheckNAddTwoStates(69, i9);
                        }
                        c2 = c9;
                        break;
                    case 70:
                        if (this.curChar == c10 && c6 > 2) {
                            c6 = 2;
                        }
                        c2 = c9;
                        break;
                    case 71:
                        if (this.curChar == c10) {
                            if (c6 > c9) {
                                c6 = c9;
                            }
                            jjCheckNAddStates(48, 50);
                        }
                        c2 = c9;
                        break;
                    case 72:
                        if ((j4 & (-9217)) != 0) {
                            if (c6 > c9) {
                                c6 = c9;
                            }
                            jjCheckNAddStates(48, 50);
                        }
                        c2 = c9;
                        break;
                    case 73:
                        if ((j4 & 9216) != 0 && c6 > c9) {
                            c6 = c9;
                            c2 = c6;
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 74:
                        if (this.curChar == '\n' && c6 > c9) {
                            c6 = c9;
                            c2 = c6;
                        } else {
                            c2 = c9;
                        }
                        break;
                    case 75:
                        if (this.curChar == c8) {
                            int i45 = this.jjnewStateCnt;
                            this.jjnewStateCnt = i45 + 1;
                            iArr8[i45] = 74;
                        }
                        c2 = c9;
                        break;
                    case 77:
                        if ((j4 & 287948969894477824L) != 0) {
                            if (c6 > '8') {
                                c6 = '8';
                            }
                            jjCheckNAdd(37);
                        }
                        c2 = c9;
                        break;
                }
                if (i5 != i6) {
                    c9 = c2;
                    c10 = IOUtils.DIR_SEPARATOR_UNIX;
                    i9 = 67;
                    c8 = CharUtils.CR;
                }
            }
            i3 = 1;
            if (c6 != 65535) {
                this.jjmatchedKind = c6;
                this.jjmatchedPos = i7;
                c6 = 65535;
            }
            i7++;
            i5 = this.jjnewStateCnt;
            this.jjnewStateCnt = i6;
            i6 = 86 - i6;
            if (i5 == i6) {
                this.curChar = this.input_stream.readChar();
                i4 = i3;
            }
            return i7;
        }
    }

    private static final boolean jjCanMove_0(int i, int i2, int i3, long j, long j2) {
        if (i != 0) {
            return (jjbitVec0[i2] & j) != 0;
        }
        return (jjbitVec2[i3] & j2) != 0;
    }

    private static final boolean jjCanMove_1(int i, int i2, int i3, long j, long j2) {
        if (i == 0) {
            return (jjbitVec2[i3] & j2) != 0;
        }
        if (i != 32) {
            return (jjbitVec3[i2] & j) != 0;
        }
        return (jjbitVec4[i3] & j2) != 0;
    }

    public ParserTokenManager(SimpleCharStream simpleCharStream) {
        this.debugStream = System.out;
        this.jjrounds = new int[86];
        this.jjstateSet = new int[172];
        this.curLexState = 2;
        this.defaultLexState = 2;
        this.input_stream = simpleCharStream;
    }

    public ParserTokenManager(SimpleCharStream simpleCharStream, int i) {
        this(simpleCharStream);
        SwitchTo(i);
    }

    public void ReInit(SimpleCharStream simpleCharStream) {
        this.jjnewStateCnt = 0;
        this.jjmatchedPos = 0;
        this.curLexState = this.defaultLexState;
        this.input_stream = simpleCharStream;
        ReInitRounds();
    }

    private void ReInitRounds() {
        this.jjround = -2147483647;
        int i = 86;
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            this.jjrounds[i2] = Integer.MIN_VALUE;
            i = i2;
        }
    }

    public void ReInit(SimpleCharStream simpleCharStream, int i) {
        ReInit(simpleCharStream);
        SwitchTo(i);
    }

    public void SwitchTo(int i) {
        if (i >= 3 || i < 0) {
            throw new TokenMgrError("Error: Ignoring invalid lexical state : " + i + ". State unchanged.", 2);
        }
        this.curLexState = i;
    }

    protected Token jjFillToken() {
        String strGetImage = jjstrLiteralImages[this.jjmatchedKind];
        if (strGetImage == null) {
            strGetImage = this.input_stream.GetImage();
        }
        int beginLine = this.input_stream.getBeginLine();
        int beginColumn = this.input_stream.getBeginColumn();
        int endLine = this.input_stream.getEndLine();
        int endColumn = this.input_stream.getEndColumn();
        Token tokenNewToken = Token.newToken(this.jjmatchedKind, strGetImage);
        tokenNewToken.beginLine = beginLine;
        tokenNewToken.endLine = endLine;
        tokenNewToken.beginColumn = beginColumn;
        tokenNewToken.endColumn = endColumn;
        return tokenNewToken;
    }

    public Token getNextToken() {
        String strGetImage;
        int i;
        int i2;
        boolean z;
        String str;
        String strGetImage2 = "";
        int i3 = 0;
        int iJjMoveStringLiteralDfa0_0 = 0;
        while (true) {
            try {
                this.curChar = this.input_stream.BeginToken();
                int i4 = this.curLexState;
                if (i4 == 0) {
                    this.input_stream.backup(0);
                    while (true) {
                        char c = this.curChar;
                        if (c > ' ' || ((1 << c) & 4294981120L) == 0) {
                            break;
                        }
                        this.curChar = this.input_stream.BeginToken();
                    }
                    this.jjmatchedKind = Integer.MAX_VALUE;
                    this.jjmatchedPos = 0;
                    iJjMoveStringLiteralDfa0_0 = jjMoveStringLiteralDfa0_0();
                } else if (i4 == 1) {
                    this.input_stream.backup(0);
                    while (true) {
                        char c2 = this.curChar;
                        if (c2 > ' ' || ((1 << c2) & 4294981120L) == 0) {
                            break;
                        }
                        this.curChar = this.input_stream.BeginToken();
                    }
                    this.jjmatchedKind = Integer.MAX_VALUE;
                    this.jjmatchedPos = 0;
                    iJjMoveStringLiteralDfa0_0 = jjMoveStringLiteralDfa0_1();
                } else if (i4 == 2) {
                    try {
                        this.input_stream.backup(0);
                        while (true) {
                            char c3 = this.curChar;
                            if (c3 > ' ' || ((1 << c3) & 4294981120L) == 0) {
                                break;
                            }
                            this.curChar = this.input_stream.BeginToken();
                        }
                        this.jjmatchedKind = Integer.MAX_VALUE;
                        this.jjmatchedPos = 0;
                        iJjMoveStringLiteralDfa0_0 = jjMoveStringLiteralDfa0_2();
                    } catch (IOException unused) {
                        continue;
                    }
                }
                if (this.jjmatchedKind != Integer.MAX_VALUE) {
                    int i5 = this.jjmatchedPos;
                    if (i5 + 1 < iJjMoveStringLiteralDfa0_0) {
                        this.input_stream.backup((iJjMoveStringLiteralDfa0_0 - i5) - 1);
                    }
                    long[] jArr = jjtoToken;
                    int i6 = this.jjmatchedKind;
                    if ((jArr[i6 >> 6] & (1 << (i6 & 63))) != 0) {
                        Token tokenJjFillToken = jjFillToken();
                        int i7 = jjnewLexState[this.jjmatchedKind];
                        if (i7 != -1) {
                            this.curLexState = i7;
                        }
                        return tokenJjFillToken;
                    }
                    int i8 = jjnewLexState[i6];
                    if (i8 != -1) {
                        this.curLexState = i8;
                    }
                } else {
                    int endLine = this.input_stream.getEndLine();
                    int endColumn = this.input_stream.getEndColumn();
                    try {
                        this.input_stream.readChar();
                        this.input_stream.backup(1);
                        strGetImage = null;
                        z = false;
                        i2 = endLine;
                        i = endColumn;
                    } catch (IOException unused2) {
                        if (iJjMoveStringLiteralDfa0_0 <= 1) {
                            strGetImage = "";
                        } else {
                            strGetImage = this.input_stream.GetImage();
                        }
                        char c4 = this.curChar;
                        if (c4 == '\n' || c4 == '\r') {
                            endLine++;
                        } else {
                            i3 = endColumn + 1;
                        }
                        i = i3;
                        i2 = endLine;
                        z = true;
                    }
                    if (z) {
                        str = strGetImage;
                    } else {
                        this.input_stream.backup(1);
                        if (iJjMoveStringLiteralDfa0_0 > 1) {
                            strGetImage2 = this.input_stream.GetImage();
                        }
                        str = strGetImage2;
                    }
                    throw new TokenMgrError(z, this.curLexState, i2, i, str, this.curChar, 0);
                }
            } catch (IOException unused3) {
                this.jjmatchedKind = 0;
                return jjFillToken();
            }
        }
    }

    private void jjCheckNAdd(int i) {
        int[] iArr = this.jjrounds;
        int i2 = iArr[i];
        int i3 = this.jjround;
        if (i2 != i3) {
            int[] iArr2 = this.jjstateSet;
            int i4 = this.jjnewStateCnt;
            this.jjnewStateCnt = i4 + 1;
            iArr2[i4] = i;
            iArr[i] = i3;
        }
    }

    private void jjAddStates(int i, int i2) {
        while (true) {
            int[] iArr = this.jjstateSet;
            int i3 = this.jjnewStateCnt;
            this.jjnewStateCnt = i3 + 1;
            iArr[i3] = jjnextStates[i];
            int i4 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i4;
            }
        }
    }

    private void jjCheckNAddTwoStates(int i, int i2) {
        jjCheckNAdd(i);
        jjCheckNAdd(i2);
    }

    private void jjCheckNAddStates(int i, int i2) {
        while (true) {
            jjCheckNAdd(jjnextStates[i]);
            int i3 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i3;
            }
        }
    }
}
