package com.piaggio.bike.data.vehicle;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.dquid.sdk.core.DQData;
import com.dquid.sdk.core.DQProperty;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.google.common.base.Ascii;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.here.posclient.PositionEstimate;
import com.here.sdk.search.Place;
import com.onesignal.inAppMessages.internal.InAppMessagePage;
import com.onesignal.notifications.internal.bundle.impl.NotificationBundleProcessor;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.pmp4.PMP4Data;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.core.extension.CommonExt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.manager.FeatureStatusCacheManager;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.ui.navigator.OpenMode;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
import com.piaggio.bike.ui.sos.exception.VehicleDisconnectException;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import it.dtales.aprilia.navigator.NavigationData;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.places.SearchPlaceManager;
import it.dtales.aprilia.navigator.places.model.SavedRoute;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import timber.log.Timber;

/* JADX INFO: compiled from: BaseVehicleData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0005\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0011\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 Ì\u00022\u00020\u0001:\fË\u0002Ì\u0002Í\u0002Î\u0002Ï\u0002Ð\u0002B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010p\u001a\u00020q2\u0018\u0010r\u001a\u0014\u0012\u0004\u0012\u00020t\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0\u00050sH\u0016J\u0017\u0010p\u001a\u00020q2\u0006\u0010v\u001a\u00020wH\u0016¢\u0006\u0004\bx\u0010yJ\u0010\u0010p\u001a\u00020q2\u0006\u0010v\u001a\u00020zH\u0016J\b\u0010{\u001a\u00020qH\u0016J\u0006\u0010|\u001a\u00020qJ\b\u0010}\u001a\u00020qH\u0002J\b\u0010~\u001a\u00020qH\u0002J\b\u0010\u007f\u001a\u00020qH\u0002J\t\u0010\u0080\u0001\u001a\u00020qH\u0002J\t\u0010\u0081\u0001\u001a\u00020qH\u0002J\u0012\u0010\u0082\u0001\u001a\u00020q2\u0007\u0010\u0083\u0001\u001a\u00020hH\u0002J\u0013\u0010\u0084\u0001\u001a\u00020q2\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0002J\u0019\u0010\u0087\u0001\u001a\u00020q2\u0006\u0010v\u001a\u00020wH\u0016¢\u0006\u0005\b\u0088\u0001\u0010yJ\u001a\u0010\u0089\u0001\u001a\u00020\n2\u0006\u0010v\u001a\u00020wH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0019\u0010\u008c\u0001\u001a\u00020q2\u0006\u0010v\u001a\u00020wH\u0002¢\u0006\u0005\b\u008d\u0001\u0010yJ\u0019\u0010\u008e\u0001\u001a\u00020q2\u0006\u0010v\u001a\u00020wH\u0002¢\u0006\u0005\b\u008f\u0001\u0010yJ\u0019\u0010\u0090\u0001\u001a\u00020q2\u0006\u0010v\u001a\u00020wH\u0002¢\u0006\u0005\b\u0091\u0001\u0010yJ\u0019\u0010\u0092\u0001\u001a\u00020q2\u0006\u0010v\u001a\u00020wH\u0002¢\u0006\u0005\b\u0093\u0001\u0010yJ4\u0010\u0094\u0001\u001a\u00020q2\u0006\u0010v\u001a\u00020w2\b\u0010\u0095\u0001\u001a\u00030\u0086\u00012\u000e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020q0\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0012\u0010\u009a\u0001\u001a\u00020q2\u0007\u0010\u009b\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u009c\u0001\u001a\u00020q2\u0007\u0010\u009d\u0001\u001a\u00020\u0006H\u0002J\u001d\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u009f\u0001\u001a\u00020wH\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001d\u0010¢\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010\u009f\u0001\u001a\u00020wH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0010\u0010¥\u0001\u001a\u00020q2\u0007\u0010\u009b\u0001\u001a\u00020\u000fJ\u001d\u0010¦\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u009f\u0001\u001a\u00020wH\u0002¢\u0006\u0006\b§\u0001\u0010¡\u0001J\u0016\u0010¨\u0001\u001a\u00020\u0006*\u00020wH\u0002¢\u0006\u0006\b©\u0001\u0010¡\u0001J\u001d\u0010ª\u0001\u001a\u0004\u0018\u00010\u000f2\u0007\u0010\u009f\u0001\u001a\u00020wH\u0002¢\u0006\u0006\b«\u0001\u0010¤\u0001J\u0012\u0010¬\u0001\u001a\u00020\r2\u0007\u0010\u00ad\u0001\u001a\u00020\u0006H\u0002J\b\u0010p\u001a\u00020qH\u0002J#\u0010®\u0001\u001a\u00020q2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010sH\u0010¢\u0006\u0003\b¯\u0001J\t\u0010°\u0001\u001a\u00020qH\u0014J\u0007\u0010±\u0001\u001a\u00020qJ\t\u0010²\u0001\u001a\u00020qH\u0002J\t\u0010³\u0001\u001a\u00020qH\u0002J3\u0010¾\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060¿\u00012\u0007\u0010À\u0001\u001a\u00020\u00062\u0007\u0010Á\u0001\u001a\u00020\u00062\t\b\u0002\u0010Â\u0001\u001a\u00020\u000fH\u0002J*\u0010Ã\u0001\u001a\u00020q2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\n\b\u0002\u0010v\u001a\u0004\u0018\u00010\r2\u000b\b\u0002\u0010Ä\u0001\u001a\u0004\u0018\u00010\rJ\u001f\u0010Å\u0001\u001a\t\u0012\u0004\u0012\u00020q0Æ\u00012\u0006\u0010v\u001a\u00020\r¢\u0006\u0006\bÇ\u0001\u0010È\u0001J.\u0010É\u0001\u001a\u00020q2\n\u0010Ê\u0001\u001a\u0005\u0018\u00010Ë\u00012\u0007\u0010Ì\u0001\u001a\u00020\n2\u0007\u0010Í\u0001\u001a\u00020\u00062\u0007\u0010Î\u0001\u001a\u00020\u0006J%\u0010Ï\u0001\u001a\u00020\u00062\b\u0010Ê\u0001\u001a\u00030Ë\u00012\u0007\u0010Á\u0001\u001a\u00020\u00062\u0007\u0010Ð\u0001\u001a\u00020\nH\u0002J\u001e\u0010Ñ\u0001\u001a\u00020\u00062\b\u0010Ê\u0001\u001a\u00030Ë\u00012\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010Ò\u0001\u001a\u00020\u00062\u0007\u0010Ó\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010Ô\u0001\u001a\u00020\u00062\u0007\u0010Õ\u0001\u001a\u00020\u000fH\u0002J-\u0010Ö\u0001\u001a\u00020q2\u0007\u0010×\u0001\u001a\u00020\u000f2\u0007\u0010Ø\u0001\u001a\u00020\u000f2\u0007\u0010Ù\u0001\u001a\u00020\u000f2\u0007\u0010Ú\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010Û\u0001\u001a\u00020q2\u0007\u0010Ü\u0001\u001a\u00020\u000fH\u0002J$\u0010Ý\u0001\u001a\u00020q2\u0007\u0010Þ\u0001\u001a\u00020\u000f2\u0007\u0010ß\u0001\u001a\u00020\u000f2\u0007\u0010à\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010á\u0001\u001a\u00020\r2\u0007\u0010â\u0001\u001a\u00020\u0006H\u0002J\u001d\u0010ã\u0001\u001a\u00020q2\b\u0010v\u001a\u0004\u0018\u00010\r2\b\u0010ä\u0001\u001a\u00030å\u0001H\u0002J\u001d\u0010æ\u0001\u001a\u00020\r2\u0007\u0010â\u0001\u001a\u00020\u00062\t\b\u0002\u0010ç\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010è\u0001\u001a\u00020q2\u0007\u0010Á\u0001\u001a\u00020\u0006H\u0002J\u0014\u0010é\u0001\u001a\u00020q2\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010ê\u0001\u001a\u00020q2\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u0006H\u0002J\u001f\u0010ë\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060¿\u00012\u0007\u0010Á\u0001\u001a\u00020\u0006H\u0002J\u001f\u0010ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060¿\u00012\u0007\u0010Á\u0001\u001a\u00020\u0006H\u0002J\u001f\u0010í\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060¿\u00012\u0007\u0010Á\u0001\u001a\u00020\u0006H\u0002J\t\u0010î\u0001\u001a\u00020qH\u0002J\t\u0010ï\u0001\u001a\u00020qH\u0002J\u0012\u0010ð\u0001\u001a\u00020q2\u0007\u0010ñ\u0001\u001a\u00020\u000fH\u0002J\u001b\u0010ò\u0001\u001a\u00020q2\u0007\u0010ó\u0001\u001a\u00020\u00062\u0007\u0010ô\u0001\u001a\u00020\u0006H\u0002J\u001b\u0010õ\u0001\u001a\u00020q2\u0007\u0010ó\u0001\u001a\u00020\u00062\u0007\u0010ô\u0001\u001a\u00020\u0006H\u0002J\u0007\u0010ö\u0001\u001a\u00020qJ\u0012\u0010ù\u0001\u001a\u00020q2\t\b\u0002\u0010ú\u0001\u001a\u00020\nJ\u001b\u0010û\u0001\u001a\u00020q2\u0007\u0010ü\u0001\u001a\u00020\u000f2\u0007\u0010Õ\u0001\u001a\u00020\u000fH\u0002J\t\u0010ý\u0001\u001a\u00020qH\u0002J\u0011\u0010\u008a\u0002\u001a\u00020q2\b\u0010\u008b\u0002\u001a\u00030\u008c\u0002J\b\u0010\u008d\u0002\u001a\u00030\u008c\u0002J\t\u0010\u008e\u0002\u001a\u00020qH\u0004J\t\u0010\u008f\u0002\u001a\u00020qH\u0004J\u0012\u0010\u0092\u0002\u001a\u00020q2\u0007\u0010\u0093\u0002\u001a\u00020\u000fH\u0004J\t\u0010\u0094\u0002\u001a\u00020qH\u0004J\t\u0010\u0095\u0002\u001a\u00020qH\u0004J\u0007\u0010\u0096\u0002\u001a\u00020qJ\u0007\u0010\u0097\u0002\u001a\u00020qJ\u0007\u0010\u0098\u0002\u001a\u00020qJ\u0010\u0010\u0099\u0002\u001a\u00020q2\u0007\u0010\u0093\u0002\u001a\u00020\u000fJ\u0007\u0010\u009a\u0002\u001a\u00020qJ\u0010\u0010\u009b\u0002\u001a\u00020q2\u0007\u0010\u0093\u0002\u001a\u00020\u000fJ\u0007\u0010\u009c\u0002\u001a\u00020qJ\u0018\u0010\u009d\u0002\u001a\u00020q2\u0007\u0010\u009e\u0002\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0007\u0010\u009f\u0002\u001a\u00020qJ\u0007\u0010 \u0002\u001a\u00020qJ\u001d\u0010¶\u0002\u001a\u00020q2\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010·\u0002\u001a\u00020\nH\u0002J\u001d\u0010¸\u0002\u001a\u00020q2\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010·\u0002\u001a\u00020\nH\u0002J\u001d\u0010¹\u0002\u001a\u00020q2\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010·\u0002\u001a\u00020\nH\u0002J\u001d\u0010º\u0002\u001a\u00020q2\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010·\u0002\u001a\u00020\nH\u0002J\u0013\u0010»\u0002\u001a\u00020\n2\n\u0010Ê\u0001\u001a\u0005\u0018\u00010Ë\u0001J\t\u0010¼\u0002\u001a\u00020\nH\u0002JF\u0010½\u0002\u001a\u00020\u001c2\u0007\u0010¾\u0002\u001a\u00020\u001c2\u0007\u0010¿\u0002\u001a\u00020\u001c2\u000f\u0010À\u0002\u001a\n\u0012\u0005\u0012\u00030Â\u00020Á\u00022\b\u0010Ã\u0002\u001a\u00030Â\u00022\b\u0010Ä\u0002\u001a\u00030Â\u0002H\u0004¢\u0006\u0003\u0010Å\u0002J*\u0010Æ\u0002\u001a\n\u0012\u0005\u0012\u00030Â\u00020Á\u00022\b\u0010Ç\u0002\u001a\u00030È\u00022\u0007\u0010É\u0002\u001a\u00020\u0006H\u0004¢\u0006\u0003\u0010Ê\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u0018X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\"\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u001b\u001a\u0004\u0018\u00010%@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\"\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\"\"\u0004\b3\u00101R\u0011\u00104\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b4\u0010\"R$\u00105\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020\u001cX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u00108R\u001a\u0010<\u001a\u00020\u001cX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u00108R$\u0010?\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u00108R$\u0010B\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001f\"\u0004\bD\u00108R\u001e\u0010E\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u001fR\u001e\u0010G\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u001fR$\u0010I\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\"\"\u0004\bK\u00101R\u001e\u0010L\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u001fR\u001e\u0010N\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\"R\u001a\u0010P\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\"\"\u0004\bR\u00101R\u001a\u0010S\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\"\"\u0004\bU\u00101R\u0012\u0010V\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0012\u0010Y\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010\"R\u000e\u0010[\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020_0^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010i\u001a\u00020h2\u0006\u0010\u001b\u001a\u00020h@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bj\u0010kR\u001a\u0010l\u001a\u00020\u000fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010X\"\u0004\bn\u0010oR\u000f\u0010´\u0001\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010µ\u0001\u001a\u00030¶\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010·\u0001\u001a\r ¹\u0001*\u0005\u0018\u00010¸\u00010¸\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010º\u0001\u001a\u00030¸\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u000f\u0010½\u0001\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010÷\u0001\u001a\r ¹\u0001*\u0005\u0018\u00010ø\u00010ø\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010þ\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ÿ\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0002\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0002\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0082\u0002\u001a\u00030\u0083\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0002\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0002\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0002\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0002\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0088\u0002\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0002\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0002\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0002\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010¡\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b¢\u0002\u0010£\u0002R\u0014\u0010¤\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b¥\u0002\u0010£\u0002R\u0014\u0010¦\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b§\u0002\u0010£\u0002R\u0014\u0010¨\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b©\u0002\u0010£\u0002R\u0014\u0010ª\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b«\u0002\u0010£\u0002R\u0014\u0010¬\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b\u00ad\u0002\u0010£\u0002R\u0014\u0010®\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b¯\u0002\u0010£\u0002R\u0014\u0010°\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b±\u0002\u0010£\u0002R\u0014\u0010²\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\b³\u0002\u0010£\u0002R\u0014\u0010´\u0002\u001a\u00020\u0006¢\u0006\n\n\u0000\u001a\u0006\bµ\u0002\u0010£\u0002¨\u0006Ñ\u0002"}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "", "<init>", "()V", "tempFixModels", "", "", "forceUtf8EncodingModels", "speedLimitFixModels", "needsTempFix", "", "addressPayloads", "", "", "maxAddressUpdateAttempts", "", "currentAddressUpdateAttempt", "addressUpdateCounter", "addressRightUpdateCounter", "maxAddressPayloadSize", "shouldSendSeparateAddresses", "addressPrevious", "addressRightPrevious", "connectionStartTime", "", "getConnectionStartTime", "()J", "value", "", "mUpdateDeltaTimeSec", "getMUpdateDeltaTimeSec", "()D", "mConnected", "getMConnected", "()Z", "previousReadingTime", "getPreviousReadingTime", "Landroid/os/CountDownTimer;", "filterTimer", "getFilterTimer$app_motoguzziRelease", "()Landroid/os/CountDownTimer;", "onLowLatencyDataListener", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$OnLowLatencyData;", "getOnLowLatencyDataListener$app_motoguzziRelease", "()Lcom/piaggio/bike/data/vehicle/BaseVehicleData$OnLowLatencyData;", "setOnLowLatencyDataListener$app_motoguzziRelease", "(Lcom/piaggio/bike/data/vehicle/BaseVehicleData$OnLowLatencyData;)V", "isMetricMeasure", "setMetricMeasure", "(Z)V", "isCelsiusTemp", "setCelsiusTemp", "isInDebounceTime", "tripDistanceKm", "getTripDistanceKm", "setTripDistanceKm", "(D)V", "speedometer", "getSpeedometer", "setSpeedometer", "speedometerKmH", "getSpeedometerKmH", "setSpeedometerKmH", "speedometerKmHFiltered", "getSpeedometerKmHFiltered", "setSpeedometerKmHFiltered", "avgSpeedKmH", "getAvgSpeedKmH", "setAvgSpeedKmH", "mTripTimeSec", "getMTripTimeSec", "tripDistanceTotalAppStartKm", "getTripDistanceTotalAppStartKm", "hasNavigator", "getHasNavigator", "setHasNavigator", "suggestedFuelCons", "getSuggestedFuelCons", "smartRangeDataFiltering", "getSmartRangeDataFiltering", "utf8Encoding", "getUtf8Encoding", "setUtf8Encoding", "fallDetectionEnabled", "getFallDetectionEnabled", "setFallDetectionEnabled", "navigatorInfoPopupBackgroundCode", "getNavigatorInfoPopupBackgroundCode", "()I", "hasUI", "getHasUI", "mMainHandler", "Landroid/os/Handler;", "lastNavigationList", "Ljava/util/ArrayList;", "Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "clockSyncCounter", "repetitionInfo", "maxRequestRetryTimes", "requestRetryTimes", "requestTimeoutHandler", "vinRequestTimeoutHandler", "requestTimeoutDuration", "vinRequestTimeoutDuration", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$FeatureUnlockState;", "featureUnlockState", "setFeatureUnlockState", "(Lcom/piaggio/bike/data/vehicle/BaseVehicleData$FeatureUnlockState;)V", "updateDataCounter", "getUpdateDataCounter", "setUpdateDataCounter", "(I)V", "updateData", "", "properties", "", "Lcom/dquid/sdk/core/DQProperty;", "Lcom/dquid/sdk/core/DQData;", "data", "Lkotlin/UByteArray;", "updateData-GBYM_sE", "([B)V", "Lcom/piaggio/bike/connection/pmp4/PMP4Data;", "simulateUpdateData", "startRequestTimeoutTimer", "startVinRequestTimeoutTimer", "requestTimerDidFire", "vinRequestTimerDidFire", "stopRequestTimeoutTimer", "stopVinRequestTimeoutTimer", "handleFeatureUnlockStateChange", ServerProtocol.DIALOG_PARAM_STATE, "retryRequest", "type", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$RequestType;", "handleCustomInData", "handleCustomInData-GBYM_sE", "isValidData", "isValidData-GBYM_sE", "([B)Z", "handleVin", "handleVin-GBYM_sE", "handleDashboardStatus", "handleDashboardStatus-GBYM_sE", "handleSeed", "handleSeed-GBYM_sE", "handleKey", "handleKey-GBYM_sE", "handleCommonStatuses", "requestType", "onSuccess", "Lkotlin/Function0;", "handleCommonStatuses-mbSTycY", "([BLcom/piaggio/bike/data/vehicle/BaseVehicleData$RequestType;Lkotlin/jvm/functions/Function0;)V", "processDashboardStatus", "status", "processSeed", "seed", "extractVIN", "payload", "extractVIN-GBYM_sE", "([B)Ljava/lang/String;", "extractDBS", "extractDBS-GBYM_sE", "([B)Ljava/lang/Integer;", "requestSeed", "extractSeed", "extractSeed-GBYM_sE", "toHex", "toHex-GBYM_sE", "extractDBSFromKeyResponse", "extractDBSFromKeyResponse-GBYM_sE", "toByteArray", "hexString", "setData", "setData$app_motoguzziRelease", "onLowLatencyDataRefresh", "destroy", "onConnectionStart", "startFilterFunction", "MAX_INFO_MESSAGE_LENGTH", "mDashboardOutputStream", "Ljava/io/ByteArrayOutputStream;", "iso8859_1_sets", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "charsetEncoder", "getCharsetEncoder", "()Ljava/nio/charset/Charset;", "isNewManeuver", "createTwoLineUtf8SafeAddresses", "Lkotlin/Pair;", DeviceRequestsHelper.DEVICE_INFO_MODEL, "address", "maxByteSize", "sendRequestMessage", "extra", "triggerPhoneCall", "Lkotlin/Result;", "triggerPhoneCall-IoAF18A", "([B)Ljava/lang/Object;", "sendNavigatorDataToDashboard", "navigationDataOriginal", "Lit/dtales/aprilia/navigator/NavigationData;", "sendStartPacket", "popupInfoPacketLine1Message", "popupInfoPacketLine2Message", "buildDistanceString", "isDestination", "buildDestinationDistanceString", "formatDistance", "meters", "formatTime", "minutes", "writeSendManeuverInfo", "nextManeuverIcon", "roundaboutExitNumber", "afterNextManeuverIcon", "distanceToAfterNextManeuver", "writeSpeedLimitInfo", "speedLimit", "writeTtaInfo", "timeToArrival", "distanceToArrival", "distanceToNextManeuver", "convertToISOLatin1", "input", "createAddressPayload", "position", "", "encodeStringToByteArray", SDKConstants.PARAM_CONTEXT_MAX_SIZE, "checkEncodedSizeAndSetFlag", "writeAddressInfoRight", "writeAddressInfo", "handlePrimaveraTwoLineDashboardAddress", "handlePipeDelimitedAddress", "handleRegularAddress", "writeStartNavigationInfo", "writeStopNavigationInfo", "writeIconIndexInfo", "iconIndex", "writePopupNavigationInfo", "line1Message", "line2Message", "writePopupNavigationInfoNavi", "sendStopNavigationInfo", "cal", "Ljava/util/Calendar;", "synchronizeClockFromData", "sendOnce", "sendClockSyncMessage", "hour", "sendClockStopSyncMessage", "page_index", "enum_page_idle", "enum_page_running", "enum_page_gas_station", "running_page_action", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$RunningPageAction;", "max_enum_page_idle", "max_enum_page_running", "max_page_gas_station", "icon_index", "gasStationTimer", "gasStationTimeout", "setDashBoardCommandData", "dashboardCommandData", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$DashboardCommandData;", "getDashBoardCommandData", "commandUp", "commandDown", "PageChangedFlag", "NaviPageActive", "activePage", FirebaseAnalytics.Param.INDEX, "pageChanged", "commandCenter", "startStopNavigation", "actionStopNavigation", "actionSkipWaypoint", "actionNavigateToDestinationAtIndex", "actionNavigateToLastDestination", "actionNavigateToGasStationAtIndex", "actionSearchForGasStations", "onSmartRangeDataFiltering", "running", "onNavigationStart", "onNavigationStop", "dashboardNoRecentDest", "getDashboardNoRecentDest", "()Ljava/lang/String;", "dashboardResumeLastTrip", "getDashboardResumeLastTrip", "dashboardStopNavigation", "getDashboardStopNavigation", "naviIdleLine1Str", "getNaviIdleLine1Str", "naviIdleLine2Str", "getNaviIdleLine2Str", "primaveraNaviIdleLine1", "getPrimaveraNaviIdleLine1", "primaveraNaviRunningLine1", "getPrimaveraNaviRunningLine1", "naviRunLine1Str", "getNaviRunLine1Str", "naviRunLine2Str", "getNaviRunLine2Str", "naviOpenStr", "getNaviOpenStr", "writeUIPayloadVespa", "isNavigating", "writeUIPayloadVespaWithoutGasStation", "writeUIPayloadTuareg", "writeUIPayload", "determineDestinationDisplayMode", "shouldShowGasStation", "matrixComputation2", "currentValueColonna", "currentValueRiga", "currentMatrix", "", "", "BreakColonna", "BreakRiga", "(DD[[D[D[D)D", "readMatrixFromCsv", "ctx", "Landroid/content/Context;", "fileName", "(Landroid/content/Context;Ljava/lang/String;)[[D", "OnLowLatencyData", "Companion", "RequestType", "FeatureUnlockState", "RunningPageAction", "DashboardCommandData", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseVehicleData {
    public static final byte APP_REQUEST_CALL_HEADER = 2;
    public static final byte APP_REQUEST_HEADER = -62;
    public static final byte APP_REQUEST_IAP = 3;
    public static final int BUSY = 3;
    public static final byte CTR = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String DATAKEY_IS_CELSIUS = "isCelsius";
    public static final String DATAKEY_IS_METRIC = "isMetric";
    public static final String DATAKEY_TOTAL_APP_DISTANCE_KM = "totalAppDistanceKm";
    private static final int DEBOUNCE_START_TIME_MILLIS = 5000;
    public static final int KO = 1;
    public static final int OK = 0;
    public static final int PENDING = 2;
    public static final byte PPUCFG1 = -96;
    public static final byte PPUCFG2 = -95;
    public static final byte SYSTEM_ID = 1;
    private static final String TAG;
    public static final int TIMEOUT = 4;
    private static Date routeInProgressStartTime;
    private final int MAX_INFO_MESSAGE_LENGTH;
    private boolean NaviPageActive;
    private boolean PageChangedFlag;
    private List<byte[]> addressPayloads;
    private String addressPrevious;
    private String addressRightPrevious;
    private int addressRightUpdateCounter;
    private int addressUpdateCounter;
    private double avgSpeedKmH;
    private final Calendar cal;
    private int clockSyncCounter;
    private final long connectionStartTime;
    private int currentAddressUpdateAttempt;
    private final String dashboardNoRecentDest;
    private final String dashboardResumeLastTrip;
    private final String dashboardStopNavigation;
    private int enum_page_gas_station;
    private int enum_page_idle;
    private int enum_page_running;
    private boolean fallDetectionEnabled;
    private FeatureUnlockState featureUnlockState;
    private CountDownTimer filterTimer;
    private final List<String> forceUtf8EncodingModels;
    private boolean gasStationTimeout;
    private CountDownTimer gasStationTimer;
    private boolean hasNavigator;
    private int icon_index;
    private boolean isCelsiusTemp;
    private boolean isMetricMeasure;
    private boolean isNewManeuver;
    private final Charset iso8859_1_sets;
    private ArrayList<SavedRoute> lastNavigationList;
    private boolean mConnected;
    private final ByteArrayOutputStream mDashboardOutputStream;
    private final Handler mMainHandler;
    private double mTripTimeSec;
    private double mUpdateDeltaTimeSec;
    private final int maxAddressPayloadSize;
    private final int maxAddressUpdateAttempts;
    private final int maxRequestRetryTimes;
    private int max_enum_page_idle;
    private int max_enum_page_running;
    private int max_page_gas_station;
    private final String naviIdleLine1Str;
    private final String naviIdleLine2Str;
    private final String naviOpenStr;
    private final String naviRunLine1Str;
    private final String naviRunLine2Str;
    private boolean needsTempFix;
    private OnLowLatencyData onLowLatencyDataListener;
    private int page_index;
    private long previousReadingTime;
    private final String primaveraNaviIdleLine1;
    private final String primaveraNaviRunningLine1;
    private int repetitionInfo;
    private int requestRetryTimes;
    private final long requestTimeoutDuration;
    private Handler requestTimeoutHandler;
    private RunningPageAction running_page_action;
    private boolean shouldSendSeparateAddresses;
    private boolean smartRangeDataFiltering;
    private final List<String> speedLimitFixModels;
    private double speedometer;
    private double speedometerKmH;
    private double speedometerKmHFiltered;
    private double suggestedFuelCons;
    private final List<String> tempFixModels;
    private double tripDistanceKm;
    private double tripDistanceTotalAppStartKm;
    private int updateDataCounter;
    private boolean utf8Encoding;
    private final long vinRequestTimeoutDuration;
    private Handler vinRequestTimeoutHandler;

    /* JADX INFO: compiled from: BaseVehicleData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleData$FeatureUnlockState;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "UNLOCKED", "IN_PROGRESS", "BLUETOOTH_FAILURE", "BLUETOOTH_DISCONNECTED", "SERVER_STATUS_CALL_FAILURE", "SERVER_KEY_GENERATION_FAILURE", "SERVER_NOT_REACHABLE", "SERVER_STATUS_SAME_AS_DBS", "COMMAND_TIMEOUT", "INTERNAL_ERROR", "VIN_COMMAND_FAILED", "DBS_COMMAND_FAILED", "PLACEHOLDER", "SEED_COMMAND_FAILED", "SEED_COMMAND_FAILED_TIMEOUT", "VIN_COMMAND_FAILED_TIMEOUT", "DBS_COMMAND_FAILED_TIMEOUT", "KEY_COMMAND_FAILED", "KEY_COMMAND_FAILED_TIMEOUT", "INVALID_OR_MISSING_VIN", "INVALID_OR_MISSING_SEED", "INVALID_OR_MISSING_KEY", "INVALID_OR_MISSING_DBS", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FeatureUnlockState {
        UNKNOWN,
        UNLOCKED,
        IN_PROGRESS,
        BLUETOOTH_FAILURE,
        BLUETOOTH_DISCONNECTED,
        SERVER_STATUS_CALL_FAILURE,
        SERVER_KEY_GENERATION_FAILURE,
        SERVER_NOT_REACHABLE,
        SERVER_STATUS_SAME_AS_DBS,
        COMMAND_TIMEOUT,
        INTERNAL_ERROR,
        VIN_COMMAND_FAILED,
        DBS_COMMAND_FAILED,
        PLACEHOLDER,
        SEED_COMMAND_FAILED,
        SEED_COMMAND_FAILED_TIMEOUT,
        VIN_COMMAND_FAILED_TIMEOUT,
        DBS_COMMAND_FAILED_TIMEOUT,
        KEY_COMMAND_FAILED,
        KEY_COMMAND_FAILED_TIMEOUT,
        INVALID_OR_MISSING_VIN,
        INVALID_OR_MISSING_SEED,
        INVALID_OR_MISSING_KEY,
        INVALID_OR_MISSING_DBS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<FeatureUnlockState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BaseVehicleData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleData$OnLowLatencyData;", "", "onDataReady", "", "baseVehicleData", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnLowLatencyData {
        void onDataReady(BaseVehicleData baseVehicleData);
    }

    /* JADX INFO: compiled from: BaseVehicleData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleData$RunningPageAction;", "", "<init>", "(Ljava/lang/String;I)V", "NO_ACTION", "STOP_NAV", "SKIP_WAYPOINT", "SEARCH_GAS_STATION", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RunningPageAction {
        NO_ACTION,
        STOP_NAV,
        SKIP_WAYPOINT,
        SEARCH_GAS_STATION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RunningPageAction> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BaseVehicleData.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FeatureUnlockState.values().length];
            try {
                iArr[FeatureUnlockState.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeatureUnlockState.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeatureUnlockState.UNLOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RequestType.values().length];
            try {
                iArr2[RequestType.VIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RequestType.DBS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RequestType.KEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RequestType.SEED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public abstract boolean getHasUI();

    public abstract int getNavigatorInfoPopupBackgroundCode();

    protected void onLowLatencyDataRefresh() {
    }

    public BaseVehicleData() {
        List<String> listListOf = CollectionsKt.listOf(VehicleModel.ID_MG_V85_2023);
        this.tempFixModels = listListOf;
        List<String> listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"gts_supertech_310", "gts_supertech_310_my26", "gts_supertech_primavera_125", "gts_supertech_primavera_125_my26", "gts_supersport_125_my26", "gts_supersport_310_my26", "gts_125_super_my26", "gts_310_super_my26"});
        this.forceUtf8EncodingModels = listListOf2;
        this.speedLimitFixModels = CollectionsKt.listOf((Object[]) new String[]{"gts_supertech_310_my26", "gts_supertech_primavera_125_my26", "gts_supersport_125_my26", "gts_supersport_310_my26", "gts_125_super_my26", "gts_310_super_my26"});
        this.addressPayloads = new ArrayList();
        this.maxAddressUpdateAttempts = 4;
        this.maxAddressPayloadSize = 90;
        this.addressPrevious = "-----";
        this.addressRightPrevious = "-----";
        this.isMetricMeasure = true;
        this.isCelsiusTemp = true;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.lastNavigationList = new ArrayList<>();
        this.maxRequestRetryTimes = 3;
        this.requestTimeoutDuration = 15000L;
        this.vinRequestTimeoutDuration = 5000L;
        this.featureUnlockState = FeatureUnlockState.UNKNOWN;
        Timber.Companion forest = Timber.INSTANCE;
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        forest.tag(TAG2);
        this.connectionStartTime = System.currentTimeMillis();
        this.mUpdateDeltaTimeSec = 0.0d;
        this.mConnected = false;
        this.previousReadingTime = 0L;
        this.tripDistanceKm = 0.0d;
        this.speedometer = 0.0d;
        this.speedometerKmH = 0.0d;
        this.speedometerKmHFiltered = 0.0d;
        this.avgSpeedKmH = 0.0d;
        this.mTripTimeSec = 0.0d;
        this.clockSyncCounter = 0;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        String modelId = associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null;
        this.needsTempFix = CollectionsKt.contains(listListOf, modelId);
        this.utf8Encoding = CollectionsKt.contains(listListOf2, modelId);
        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
        this.fallDetectionEnabled = associatedVehicleModel2 != null ? Intrinsics.areEqual((Object) associatedVehicleModel2.getFallDetection(), (Object) true) : false;
        this.MAX_INFO_MESSAGE_LENGTH = 128;
        this.mDashboardOutputStream = new ByteArrayOutputStream(128);
        this.iso8859_1_sets = Charset.forName("ISO-8859-1");
        this.cal = Calendar.getInstance();
        this.running_page_action = RunningPageAction.NO_ACTION;
        this.max_enum_page_running = 1;
        this.max_page_gas_station = 10;
        this.icon_index = 2;
        String string = PiaggioApplication.INSTANCE.getInstance().getString(R.string.navigator_cmd_no_recent_dest);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.dashboardNoRecentDest = string;
        String string2 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.navigator_cmd_resume_last_trip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.dashboardResumeLastTrip = string2;
        String string3 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.navigator_cmd_stop_navigation);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.dashboardStopNavigation = string3;
        String string4 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.navi_info_idle1);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.naviIdleLine1Str = string4;
        String string5 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.navi_info_idle2);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        this.naviIdleLine2Str = string5;
        String string6 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.primavera_navi_info_idle1);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.primaveraNaviIdleLine1 = string6;
        String string7 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.primavera_navi_info_running1);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        this.primaveraNaviRunningLine1 = string7;
        String string8 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.navi_info_running1);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        this.naviRunLine1Str = string8;
        String string9 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.navi_info_running2);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        this.naviRunLine2Str = string9;
        String string10 = PiaggioApplication.INSTANCE.getInstance().getString(R.string.open_navi_page);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        this.naviOpenStr = string10;
    }

    /* JADX INFO: compiled from: BaseVehicleData.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001c2\u0006\u0010 \u001a\u00020!¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleData$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "DEBOUNCE_START_TIME_MILLIS", "", "DATAKEY_IS_METRIC", "DATAKEY_IS_CELSIUS", "DATAKEY_TOTAL_APP_DISTANCE_KM", "APP_REQUEST_HEADER", "", "APP_REQUEST_CALL_HEADER", "APP_REQUEST_IAP", "CTR", "SYSTEM_ID", "TIMEOUT", "PENDING", "BUSY", "OK", "KO", "PPUCFG1", "PPUCFG2", "routeInProgressStartTime", "Ljava/util/Date;", "createTwoLineAddresses", "Lkotlin/Pair;", DeviceRequestsHelper.DEVICE_INFO_MODEL, "address", "getBit", "byteValue", "Lkotlin/UByte;", "position", "getBit-0ky7B_Q", "(BI)I", "extractHighAndLowParts", "extractHighAndLowParts-7apg3OU", "(B)Lkotlin/Pair;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:149:0x020f  */
        /* JADX WARN: Code duplicated, block: B:43:0x00d1 A[PHI: r23
          0x00d1: PHI (r23v15 java.lang.String) = (r23v13 java.lang.String), (r23v16 java.lang.String) binds: [B:41:0x00ce, B:37:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x00d3 A[PHI: r16 r17 r18 r19 r20 r23
          0x00d3: PHI (r16v7 java.lang.Object) = 
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v4 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
          (r16v0 java.lang.Object)
         binds: [B:74:0x0143, B:68:0x0129, B:63:0x0117, B:58:0x0105, B:54:0x00f8, B:51:0x00ef, B:46:0x00dd, B:41:0x00ce, B:43:0x00d1, B:37:0x00be, B:34:0x00b5, B:71:0x0135, B:30:0x00a6, B:27:0x009c, B:24:0x0092, B:21:0x0088, B:18:0x007e, B:15:0x0074, B:12:0x006a, B:9:0x0060, B:6:0x0054] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r17v5 java.lang.Object) = 
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v4 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
          (r17v0 java.lang.Object)
         binds: [B:74:0x0143, B:68:0x0129, B:63:0x0117, B:58:0x0105, B:54:0x00f8, B:51:0x00ef, B:46:0x00dd, B:41:0x00ce, B:43:0x00d1, B:37:0x00be, B:34:0x00b5, B:71:0x0135, B:30:0x00a6, B:27:0x009c, B:24:0x0092, B:21:0x0088, B:18:0x007e, B:15:0x0074, B:12:0x006a, B:9:0x0060, B:6:0x0054] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r18v5 java.lang.Object) = 
          (r18v0 java.lang.Object)
          (r18v3 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
          (r18v0 java.lang.Object)
         binds: [B:74:0x0143, B:68:0x0129, B:63:0x0117, B:58:0x0105, B:54:0x00f8, B:51:0x00ef, B:46:0x00dd, B:41:0x00ce, B:43:0x00d1, B:37:0x00be, B:34:0x00b5, B:71:0x0135, B:30:0x00a6, B:27:0x009c, B:24:0x0092, B:21:0x0088, B:18:0x007e, B:15:0x0074, B:12:0x006a, B:9:0x0060, B:6:0x0054] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r19v4 java.lang.Object) = 
          (r19v3 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
          (r19v0 java.lang.Object)
         binds: [B:74:0x0143, B:68:0x0129, B:63:0x0117, B:58:0x0105, B:54:0x00f8, B:51:0x00ef, B:46:0x00dd, B:41:0x00ce, B:43:0x00d1, B:37:0x00be, B:34:0x00b5, B:71:0x0135, B:30:0x00a6, B:27:0x009c, B:24:0x0092, B:21:0x0088, B:18:0x007e, B:15:0x0074, B:12:0x006a, B:9:0x0060, B:6:0x0054] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r20v5 int) = 
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v3 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
          (r20v0 int)
         binds: [B:74:0x0143, B:68:0x0129, B:63:0x0117, B:58:0x0105, B:54:0x00f8, B:51:0x00ef, B:46:0x00dd, B:41:0x00ce, B:43:0x00d1, B:37:0x00be, B:34:0x00b5, B:71:0x0135, B:30:0x00a6, B:27:0x009c, B:24:0x0092, B:21:0x0088, B:18:0x007e, B:15:0x0074, B:12:0x006a, B:9:0x0060, B:6:0x0054] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r23v29 java.lang.String) = 
          (r23v2 java.lang.String)
          (r23v4 java.lang.String)
          (r23v5 java.lang.String)
          (r23v6 java.lang.String)
          (r23v9 java.lang.String)
          (r23v10 java.lang.String)
          (r23v12 java.lang.String)
          (r23v13 java.lang.String)
          (r23v15 java.lang.String)
          (r23v16 java.lang.String)
          (r23v18 java.lang.String)
          (r1v5 java.lang.String)
          (r23v21 java.lang.String)
          (r23v22 java.lang.String)
          (r23v23 java.lang.String)
          (r23v24 java.lang.String)
          (r23v25 java.lang.String)
          (r23v26 java.lang.String)
          (r23v27 java.lang.String)
          (r23v28 java.lang.String)
          (r23v33 java.lang.String)
         binds: [B:74:0x0143, B:68:0x0129, B:63:0x0117, B:58:0x0105, B:54:0x00f8, B:51:0x00ef, B:46:0x00dd, B:41:0x00ce, B:43:0x00d1, B:37:0x00be, B:34:0x00b5, B:71:0x0135, B:30:0x00a6, B:27:0x009c, B:24:0x0092, B:21:0x0088, B:18:0x007e, B:15:0x0074, B:12:0x006a, B:9:0x0060, B:6:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:48:0x00e0 A[PHI: r23
          0x00e0: PHI (r23v17 java.lang.String) = (r23v12 java.lang.String), (r23v18 java.lang.String) binds: [B:46:0x00dd, B:34:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x006a, code lost:
        
            if (r24.equals("primavera_tft_hella_150") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0074, code lost:
        
            if (r24.equals("primavera_tft_hella_125") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
        
            if (r24.equals("gts_supersport_310_my26") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
        
            if (r24.equals("gts_310_super_my26") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
        
            if (r24.equals("gts_supertech_310_my26") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009c, code lost:
        
            if (r24.equals("gts_supertech_primavera_125_my26") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
        
            if (r24.equals("gts_supertech_primavera_125") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00ef, code lost:
        
            if (r24.equals("gts_supersport_125_my26") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00f8, code lost:
        
            if (r24.equals("primavera_2026_150") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0054, code lost:
        
            if (r24.equals("gts_e5_plus_310") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0060, code lost:
        
            if (r24.equals("gts_e5_plus_125") == false) goto L44;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Pair<String, String> createTwoLineAddresses(String model, String address) {
            int i;
            Object obj;
            Object obj2;
            Object obj3;
            int i2;
            int i3;
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(address, "address");
            int iHashCode = model.hashCode();
            Object obj4 = "primavera_2026_125";
            Object obj5 = "gts_supertech_310";
            Object obj6 = "primavera_2026_50";
            Object obj7 = "gts_125_super_my26";
            String str = VehicleModel.ID_MG_V85_2023;
            int i4 = 18;
            switch (iHashCode) {
                case -2009301808:
                    if (model.equals(VehicleModel.ID_MG_V85_2023)) {
                        i4 = 12;
                    }
                    i = i4;
                    break;
                case -1813892520:
                    str = VehicleModel.ID_MG_V85_2023;
                    obj = obj7;
                    if (!model.equals(obj)) {
                        obj7 = obj;
                        str = str;
                        i = i4;
                    }
                    i2 = 15;
                    obj7 = obj;
                    i = i2;
                    str = str;
                    break;
                case -1744467574:
                    obj2 = "mp3_navi_400";
                    model.equals(obj2);
                    str = str;
                    i = i4;
                    break;
                case -1704827182:
                    str = VehicleModel.ID_MG_V85_2023;
                    obj3 = obj6;
                    if (!model.equals(obj3)) {
                        obj6 = obj3;
                        str = str;
                        i = i4;
                    }
                    i2 = 26;
                    obj6 = obj3;
                    i = i2;
                    str = str;
                    break;
                case -1383061109:
                    str = VehicleModel.ID_MG_V85_2023;
                    if (model.equals(obj5)) {
                        obj5 = obj5;
                        obj = obj7;
                        i2 = 15;
                        obj7 = obj;
                        i = i2;
                        str = str;
                    } else {
                        obj5 = obj5;
                        str = str;
                        i = i4;
                    }
                    break;
                case -1310038819:
                    str = VehicleModel.ID_MG_V85_2023;
                    if (model.equals(obj4)) {
                        obj4 = obj4;
                        obj3 = obj6;
                        i2 = 26;
                        obj6 = obj3;
                        i = i2;
                        str = str;
                    } else {
                        obj4 = obj4;
                        str = str;
                        i = i4;
                    }
                    break;
                case -1310038731:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case -1265988568:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case -1139842155:
                    obj2 = "mp3_navi";
                    model.equals(obj2);
                    str = str;
                    i = i4;
                    break;
                case -1041036848:
                    str = VehicleModel.ID_MG_V85_2023;
                    if (model.equals(VehicleModel.ID_MG_V100_STELVIO)) {
                        str = str;
                        i4 = 12;
                    } else {
                        str = str;
                    }
                    i = i4;
                    break;
                case -922157390:
                    str = VehicleModel.ID_MG_V85_2023;
                    if (model.equals("rs_440")) {
                        i4 = 20;
                    }
                    str = str;
                    i = i4;
                    break;
                case -862931308:
                    model.equals("tuareg");
                    i = i4;
                    break;
                case 102699:
                    str = VehicleModel.ID_MG_V85_2023;
                    if (model.equals("gtx")) {
                        i4 = 20;
                    }
                    str = str;
                    i = i4;
                    break;
                case 3563963:
                    str = VehicleModel.ID_MG_V85_2023;
                    if (model.equals(VehicleModel.ID_MG_V100)) {
                        str = str;
                        i4 = 12;
                    } else {
                        str = str;
                    }
                    i = i4;
                    break;
                case 108802364:
                    obj2 = "rs_v4";
                    model.equals(obj2);
                    str = str;
                    i = i4;
                    break;
                case 477881287:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 763130472:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 901850916:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 1117946938:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 1188982666:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 1572384982:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 1572385070:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 1747953509:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                case 1747955395:
                    str = VehicleModel.ID_MG_V85_2023;
                    break;
                default:
                    i = i4;
                    break;
            }
            switch (model.hashCode()) {
                case -2009301808:
                    if (model.equals(str)) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -1813892520:
                    if (model.equals(obj7)) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -1704827182:
                    if (model.equals(obj6)) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -1383061109:
                    if (model.equals(obj5)) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -1310038819:
                    if (model.equals(obj4)) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -1310038731:
                    if (model.equals("primavera_2026_150")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -1265988568:
                    if (model.equals("gts_supersport_125_my26")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -1041036848:
                    if (model.equals(VehicleModel.ID_MG_V100_STELVIO)) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -922157390:
                    if (model.equals("rs_440")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case -862931308:
                    if (model.equals("tuareg")) {
                        i3 = 8;
                        i = i;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 102699:
                    if (model.equals("gtx")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 3563963:
                    if (model.equals(VehicleModel.ID_MG_V100)) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 477881287:
                    if (model.equals("gts_supertech_primavera_125")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 763130472:
                    if (model.equals("gts_supertech_primavera_125_my26")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 901850916:
                    if (model.equals("gts_supertech_310_my26")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 1117946938:
                    if (model.equals("gts_310_super_my26")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 1188982666:
                    if (model.equals("gts_supersport_310_my26")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 1572384982:
                    if (model.equals("primavera_tft_hella_125")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 1572385070:
                    if (model.equals("primavera_tft_hella_150")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 1747953509:
                    if (model.equals("gts_e5_plus_125")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                case 1747955395:
                    if (model.equals("gts_e5_plus_310")) {
                        i = i;
                        i3 = i / 2;
                    } else {
                        i3 = 8;
                    }
                    break;
                default:
                    i3 = 8;
                    break;
            }
            if (address.length() <= i) {
                return TuplesKt.to(address, "");
            }
            String strTake = StringsKt.take(address, i);
            Timber.INSTANCE.d("adress1 initial split: " + strTake, new Object[0]);
            String strTake2 = StringsKt.take(StringsKt.drop(address, i), i);
            Timber.INSTANCE.d("adress2 initial split: " + strTake2, new Object[0]);
            int length = strTake.length();
            int i5 = 0;
            for (int i6 = 0; i6 < length; i6++) {
                if (address.charAt(i6) == ' ' || address.charAt(i6) == ',') {
                    i5 = i6;
                }
            }
            Timber.INSTANCE.d("maxIndex " + i5, new Object[0]);
            if (i5 > i3) {
                int i7 = i5 + 1;
                strTake = StringsKt.take(address, i7);
                Timber.INSTANCE.d("Maxindex address1 split: " + strTake, new Object[0]);
                strTake2 = StringsKt.trim(StringsKt.trim((CharSequence) StringsKt.take(StringsKt.drop(address, i7), i)).toString(), ',');
                Timber.INSTANCE.d("Maxindex address2 split: " + strTake2, new Object[0]);
            }
            Timber.INSTANCE.d("Address 1 " + strTake, new Object[0]);
            Timber.INSTANCE.d("Address 2 " + strTake2, new Object[0]);
            return TuplesKt.to(strTake, strTake2);
        }

        /* JADX INFO: renamed from: getBit-0ky7B_Q, reason: not valid java name */
        public final int m1002getBit0ky7B_Q(byte byteValue, int position) {
            if (position < 0 || position >= 8) {
                throw new IllegalArgumentException("Position must be in the range 0 to 7".toString());
            }
            return (((byte) (1 << position)) & (byteValue & 255)) >>> position;
        }

        /* JADX INFO: renamed from: extractHighAndLowParts-7apg3OU, reason: not valid java name */
        public final Pair<Integer, Integer> m1001extractHighAndLowParts7apg3OU(byte byteValue) {
            Timber.INSTANCE.d("raw byteValue: " + UByte.m1435toStringimpl(byteValue), new Object[0]);
            return new Pair<>(Integer.valueOf((byteValue & 240) >>> 4), Integer.valueOf(byteValue & Ascii.SI));
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getName();
    }

    /* JADX INFO: compiled from: BaseVehicleData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleData$RequestType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue", "()B", "VIN", "DBS", "KEY", "SEED", "PHONE", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RequestType {
        VIN((byte) 86),
        DBS((byte) 68),
        KEY((byte) 75),
        SEED((byte) 83),
        PHONE((byte) 67);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final byte value;

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        RequestType(byte b) {
            this.value = b;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    protected final long getConnectionStartTime() {
        return this.connectionStartTime;
    }

    protected final double getMUpdateDeltaTimeSec() {
        return this.mUpdateDeltaTimeSec;
    }

    protected final boolean getMConnected() {
        return this.mConnected;
    }

    protected final long getPreviousReadingTime() {
        return this.previousReadingTime;
    }

    /* JADX INFO: renamed from: getFilterTimer$app_motoguzziRelease, reason: from getter */
    public final CountDownTimer getFilterTimer() {
        return this.filterTimer;
    }

    /* JADX INFO: renamed from: getOnLowLatencyDataListener$app_motoguzziRelease, reason: from getter */
    public final OnLowLatencyData getOnLowLatencyDataListener() {
        return this.onLowLatencyDataListener;
    }

    public final void setOnLowLatencyDataListener$app_motoguzziRelease(OnLowLatencyData onLowLatencyData) {
        this.onLowLatencyDataListener = onLowLatencyData;
    }

    /* JADX INFO: renamed from: isMetricMeasure, reason: from getter */
    public final boolean getIsMetricMeasure() {
        return this.isMetricMeasure;
    }

    public final void setMetricMeasure(boolean z) {
        this.isMetricMeasure = z;
    }

    /* JADX INFO: renamed from: isCelsiusTemp, reason: from getter */
    public final boolean getIsCelsiusTemp() {
        return this.isCelsiusTemp;
    }

    public final void setCelsiusTemp(boolean z) {
        this.isCelsiusTemp = z;
    }

    public final boolean isInDebounceTime() {
        return System.currentTimeMillis() - this.connectionStartTime < 5000;
    }

    public final double getTripDistanceKm() {
        return this.tripDistanceKm;
    }

    protected final void setTripDistanceKm(double d) {
        this.tripDistanceKm = d;
    }

    protected final double getSpeedometer() {
        return this.speedometer;
    }

    protected final void setSpeedometer(double d) {
        this.speedometer = d;
    }

    protected final double getSpeedometerKmH() {
        return this.speedometerKmH;
    }

    protected final void setSpeedometerKmH(double d) {
        this.speedometerKmH = d;
    }

    public final double getSpeedometerKmHFiltered() {
        return this.speedometerKmHFiltered;
    }

    protected final void setSpeedometerKmHFiltered(double d) {
        this.speedometerKmHFiltered = d;
    }

    public final double getAvgSpeedKmH() {
        return this.avgSpeedKmH;
    }

    protected final void setAvgSpeedKmH(double d) {
        this.avgSpeedKmH = d;
    }

    public final double getMTripTimeSec() {
        return this.mTripTimeSec;
    }

    protected final double getTripDistanceTotalAppStartKm() {
        return this.tripDistanceTotalAppStartKm;
    }

    public final boolean getHasNavigator() {
        return this.hasNavigator;
    }

    protected final void setHasNavigator(boolean z) {
        this.hasNavigator = z;
    }

    public final double getSuggestedFuelCons() {
        return this.suggestedFuelCons;
    }

    public final boolean getSmartRangeDataFiltering() {
        return this.smartRangeDataFiltering;
    }

    public final boolean getUtf8Encoding() {
        return this.utf8Encoding;
    }

    public final void setUtf8Encoding(boolean z) {
        this.utf8Encoding = z;
    }

    public final boolean getFallDetectionEnabled() {
        return this.fallDetectionEnabled;
    }

    public final void setFallDetectionEnabled(boolean z) {
        this.fallDetectionEnabled = z;
    }

    private final void setFeatureUnlockState(FeatureUnlockState featureUnlockState) {
        this.featureUnlockState = featureUnlockState;
        handleFeatureUnlockStateChange(featureUnlockState);
    }

    protected final int getUpdateDataCounter() {
        return this.updateDataCounter;
    }

    protected final void setUpdateDataCounter(int i) {
        this.updateDataCounter = i;
    }

    public void updateData(Map<DQProperty, ? extends List<? extends DQData>> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        updateData();
    }

    /* JADX INFO: renamed from: updateData-GBYM_sE */
    public void mo962updateDataGBYM_sE(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        updateData();
    }

    public void updateData(PMP4Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        updateData();
    }

    public void simulateUpdateData() {
        updateData();
    }

    public final void startRequestTimeoutTimer() {
        stopRequestTimeoutTimer();
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.requestTimerDidFire();
            }
        }, this.requestTimeoutDuration);
        this.requestTimeoutHandler = handler;
    }

    private final void startVinRequestTimeoutTimer() {
        stopVinRequestTimeoutTimer();
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.vinRequestTimerDidFire();
            }
        }, this.vinRequestTimeoutDuration);
        this.vinRequestTimeoutHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestTimerDidFire() {
        setFeatureUnlockState(FeatureUnlockState.DBS_COMMAND_FAILED_TIMEOUT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vinRequestTimerDidFire() {
        retryRequest(RequestType.VIN);
    }

    private final void stopRequestTimeoutTimer() {
        Handler handler = this.requestTimeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.requestTimeoutHandler = null;
    }

    private final void stopVinRequestTimeoutTimer() {
        Handler handler = this.vinRequestTimeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.vinRequestTimeoutHandler = null;
    }

    private final void handleFeatureUnlockStateChange(FeatureUnlockState state) {
        PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            this.requestRetryTimes = 0;
            DataManager.INSTANCE.setCanSendNaviData(true);
            if (pMP4Manager != null) {
                pMP4Manager.startLiveTracking();
                return;
            }
            return;
        }
        if (i == 2) {
            DataManager.INSTANCE.setCanSendNaviData(false);
            return;
        }
        if (i == 3) {
            stopRequestTimeoutTimer();
            this.requestRetryTimes = 0;
            DataManager.INSTANCE.setCanSendNaviData(true);
            if (pMP4Manager != null) {
                pMP4Manager.startLiveTracking();
            }
            DataManager.DataManagerDelegate delegate = DataManager.INSTANCE.getDelegate();
            if (delegate != null) {
                delegate.onFeatureUnlockStateChanged(state);
                return;
            }
            return;
        }
        this.requestRetryTimes = 0;
        stopRequestTimeoutTimer();
        DataManager.INSTANCE.setCanSendNaviData(true);
        if (pMP4Manager != null) {
            pMP4Manager.startLiveTracking();
        }
        DataManager.DataManagerDelegate delegate2 = DataManager.INSTANCE.getDelegate();
        if (delegate2 != null) {
            delegate2.onFeatureUnlockStateChanged(state);
        }
    }

    private final void retryRequest(RequestType type) {
        FeatureUnlockState featureUnlockState;
        int i = this.requestRetryTimes;
        if (i < this.maxRequestRetryTimes) {
            this.requestRetryTimes = i + 1;
            sendRequestMessage$default(this, type, null, null, 6, null);
            return;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i2 == 1) {
            featureUnlockState = FeatureUnlockState.VIN_COMMAND_FAILED_TIMEOUT;
        } else if (i2 == 2) {
            featureUnlockState = FeatureUnlockState.DBS_COMMAND_FAILED_TIMEOUT;
        } else if (i2 == 3) {
            featureUnlockState = FeatureUnlockState.KEY_COMMAND_FAILED_TIMEOUT;
        } else if (i2 == 4) {
            featureUnlockState = FeatureUnlockState.SEED_COMMAND_FAILED_TIMEOUT;
        } else {
            featureUnlockState = FeatureUnlockState.INTERNAL_ERROR;
        }
        setFeatureUnlockState(featureUnlockState);
        DataManager.INSTANCE.setCanSendNaviData(true);
        this.requestRetryTimes = 0;
    }

    /* JADX INFO: renamed from: handleCustomInData-GBYM_sE, reason: not valid java name */
    public void m999handleCustomInDataGBYM_sE(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (m997isValidDataGBYM_sE(data)) {
            int iM1449getw2LRezQ = UByteArray.m1449getw2LRezQ(data, 1) & 255;
            if (iM1449getw2LRezQ == RequestType.VIN.getValue()) {
                m996handleVinGBYM_sE(data);
                return;
            }
            if (iM1449getw2LRezQ == RequestType.DBS.getValue()) {
                m993handleDashboardStatusGBYM_sE(data);
                return;
            }
            if (iM1449getw2LRezQ == RequestType.SEED.getValue()) {
                m995handleSeedGBYM_sE(data);
                return;
            }
            if (iM1449getw2LRezQ == RequestType.KEY.getValue()) {
                m994handleKeyGBYM_sE(data);
                return;
            }
            Log.d("[DEBUG FU]", "Unknown request type: " + UByte.m1435toStringimpl(UByteArray.m1449getw2LRezQ(data, 1)));
        }
    }

    /* JADX INFO: renamed from: isValidData-GBYM_sE, reason: not valid java name */
    private final boolean m997isValidDataGBYM_sE(byte[] data) {
        return UByteArray.m1449getw2LRezQ(data, 0) == UByte.m1391constructorimpl((byte) 3) && UByteArray.m1450getSizeimpl(data) > 3;
    }

    /* JADX INFO: renamed from: handleVin-GBYM_sE, reason: not valid java name */
    private final void m996handleVinGBYM_sE(final byte[] data) {
        Log.d("[DEBUG FU]", "VIN payload is " + UByteArray.m1455toStringimpl(data));
        m992handleCommonStatusesmbSTycY(data, RequestType.VIN, new Function0() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseVehicleData.handleVin_GBYM_sE$lambda$0(this.f$0, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleVin_GBYM_sE$lambda$0(BaseVehicleData baseVehicleData, byte[] bArr) {
        String strM991extractVINGBYM_sE = baseVehicleData.m991extractVINGBYM_sE(bArr);
        if (strM991extractVINGBYM_sE != null) {
            Log.d("[DEBUG FU]:", "Got VIN: " + strM991extractVINGBYM_sE);
            DataManager.INSTANCE.updateRealVIN(strM991extractVINGBYM_sE);
            Timber.INSTANCE.d("[DEBUG FU] saend DBS request", new Object[0]);
            sendRequestMessage$default(baseVehicleData, RequestType.DBS, null, null, 6, null);
        } else {
            baseVehicleData.setFeatureUnlockState(FeatureUnlockState.INVALID_OR_MISSING_VIN);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: handleDashboardStatus-GBYM_sE, reason: not valid java name */
    private final void m993handleDashboardStatusGBYM_sE(final byte[] data) {
        Log.d("[DEBUG FU]", "Dashboard status payload is " + UByteArray.m1455toStringimpl(data));
        m992handleCommonStatusesmbSTycY(data, RequestType.DBS, new Function0() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseVehicleData.handleDashboardStatus_GBYM_sE$lambda$0(this.f$0, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleDashboardStatus_GBYM_sE$lambda$0(BaseVehicleData baseVehicleData, byte[] bArr) {
        Integer numM988extractDBSGBYM_sE = baseVehicleData.m988extractDBSGBYM_sE(bArr);
        if (numM988extractDBSGBYM_sE != null) {
            int iIntValue = numM988extractDBSGBYM_sE.intValue();
            Log.d("[DEBUG FU]:", "Dashboard status is " + iIntValue);
            baseVehicleData.stopVinRequestTimeoutTimer();
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            if (associatedVehicle != null) {
                associatedVehicle.setDbs(Integer.valueOf(iIntValue));
            }
            baseVehicleData.processDashboardStatus(iIntValue);
        } else {
            baseVehicleData.setFeatureUnlockState(FeatureUnlockState.INVALID_OR_MISSING_DBS);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: handleSeed-GBYM_sE, reason: not valid java name */
    private final void m995handleSeedGBYM_sE(final byte[] data) {
        Log.d("[DEBUG FU]", "Seed payload is " + UByteArray.m1455toStringimpl(data));
        m992handleCommonStatusesmbSTycY(data, RequestType.SEED, new Function0() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseVehicleData.handleSeed_GBYM_sE$lambda$0(this.f$0, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSeed_GBYM_sE$lambda$0(BaseVehicleData baseVehicleData, byte[] bArr) {
        String strM990extractSeedGBYM_sE = baseVehicleData.m990extractSeedGBYM_sE(bArr);
        if (strM990extractSeedGBYM_sE != null) {
            Log.d("[DEBUG FU]:", "Got seed: " + strM990extractSeedGBYM_sE);
            baseVehicleData.processSeed(strM990extractSeedGBYM_sE);
        } else {
            baseVehicleData.setFeatureUnlockState(FeatureUnlockState.INVALID_OR_MISSING_SEED);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: handleKey-GBYM_sE, reason: not valid java name */
    private final void m994handleKeyGBYM_sE(final byte[] data) {
        Log.d("[DEBUG FU]", "Key payload is " + UByteArray.m1455toStringimpl(data));
        m992handleCommonStatusesmbSTycY(data, RequestType.KEY, new Function0() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseVehicleData.handleKey_GBYM_sE$lambda$0(this.f$0, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleKey_GBYM_sE$lambda$0(BaseVehicleData baseVehicleData, byte[] bArr) {
        Integer numM989extractDBSFromKeyResponseGBYM_sE = baseVehicleData.m989extractDBSFromKeyResponseGBYM_sE(bArr);
        if (numM989extractDBSFromKeyResponseGBYM_sE != null) {
            int iIntValue = numM989extractDBSFromKeyResponseGBYM_sE.intValue();
            Log.d("[DEBUG FU]: ", "Feature unlocked, status is " + iIntValue);
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            if (associatedVehicle != null) {
                associatedVehicle.setDbs(Integer.valueOf(iIntValue));
            }
            DataManager.INSTANCE.onDashboardStatusUpdate(iIntValue);
            baseVehicleData.setFeatureUnlockState(FeatureUnlockState.UNLOCKED);
        } else {
            baseVehicleData.setFeatureUnlockState(FeatureUnlockState.INVALID_OR_MISSING_KEY);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: handleCommonStatuses-mbSTycY, reason: not valid java name */
    private final void m992handleCommonStatusesmbSTycY(byte[] data, RequestType requestType, Function0<Unit> onSuccess) {
        Timber.INSTANCE.d("[DEBUG FU] Handle common status " + (UByteArray.m1449getw2LRezQ(data, 6) & 255), new Object[0]);
        RequestType requestType2 = requestType == RequestType.VIN ? RequestType.VIN : RequestType.DBS;
        int iM1449getw2LRezQ = UByteArray.m1449getw2LRezQ(data, 6) & 255;
        if (iM1449getw2LRezQ == 0) {
            onSuccess.invoke();
        } else if (iM1449getw2LRezQ == 1 || iM1449getw2LRezQ == 4) {
            retryRequest(requestType2);
        }
    }

    private final void processDashboardStatus(int status) {
        DataManager.INSTANCE.onDashboardStatusUpdate(status);
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        List<String> listListOf = null;
        String realVin = associatedVehicle != null ? associatedVehicle.getRealVin() : null;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        String id = currentUser != null ? currentUser.getId() : null;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        String modelId = associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null;
        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
        Integer veicfg2 = associatedVehicle2 != null ? associatedVehicle2.getVeicfg2() : null;
        Vehicle associatedVehicle3 = DataManager.INSTANCE.getAssociatedVehicle();
        Integer idModelV = associatedVehicle3 != null ? associatedVehicle3.getIdModelV() : null;
        Vehicle associatedVehicle4 = DataManager.INSTANCE.getAssociatedVehicle();
        Integer gpsPresent = associatedVehicle4 != null ? associatedVehicle4.getGpsPresent() : null;
        if (gpsPresent != null && gpsPresent.intValue() == 1) {
            listListOf = CollectionsKt.listOf(CheckDashboardStatusRequest.GPS);
        }
        List<String> list = listListOf;
        if (realVin == null || id == null || modelId == null) {
            return;
        }
        FeatureStatusCacheManager.INSTANCE.getShared().compareStatus(id, realVin, modelId, status, veicfg2, list, idModelV, new Function3() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BaseVehicleData.processDashboardStatus$lambda$1(this.f$0, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processDashboardStatus$lambda$1(BaseVehicleData baseVehicleData, boolean z, int i, int i2) {
        FeatureUnlockState featureUnlockState;
        if (z) {
            baseVehicleData.requestSeed(i);
        } else {
            if (i2 != -1) {
                featureUnlockState = FeatureUnlockState.SERVER_STATUS_CALL_FAILURE;
            } else {
                featureUnlockState = FeatureUnlockState.SERVER_STATUS_SAME_AS_DBS;
            }
            baseVehicleData.setFeatureUnlockState(featureUnlockState);
        }
        return Unit.INSTANCE;
    }

    private final void processSeed(String seed) {
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        String realVin = associatedVehicle != null ? associatedVehicle.getRealVin() : null;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        String id = currentUser != null ? currentUser.getId() : null;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        String modelId = associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null;
        Integer cachedStatus = FeatureStatusCacheManager.INSTANCE.getShared().getCachedStatus();
        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
        Integer idModelV = associatedVehicle2 != null ? associatedVehicle2.getIdModelV() : null;
        if (realVin == null || id == null || modelId == null || cachedStatus == null) {
            return;
        }
        FeatureStatusCacheManager.INSTANCE.getShared().fetchKey(id, realVin, modelId, cachedStatus.intValue(), seed, idModelV, new Function2() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseVehicleData.processSeed$lambda$0(this.f$0, (String) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processSeed$lambda$0(BaseVehicleData baseVehicleData, String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            baseVehicleData.setFeatureUnlockState(FeatureUnlockState.SERVER_KEY_GENERATION_FAILURE);
        } else {
            baseVehicleData.sendRequestMessage(RequestType.KEY, baseVehicleData.toByteArray(key), new byte[]{(byte) i});
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: extractVIN-GBYM_sE, reason: not valid java name */
    private final String m991extractVINGBYM_sE(byte[] payload) {
        Timber.INSTANCE.d("[DEBUG FU] payload size " + UByteArray.m1450getSizeimpl(payload), new Object[0]);
        if (UByteArray.m1450getSizeimpl(payload) < 25) {
            return null;
        }
        byte[] bArrM1444constructorimpl = UByteArray.m1444constructorimpl(ArraysKt.copyOfRange(payload, 8, 25));
        byte[] bArrCopyOf = Arrays.copyOf(bArrM1444constructorimpl, bArrM1444constructorimpl.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new String(bArrCopyOf, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: extractDBS-GBYM_sE, reason: not valid java name */
    private final Integer m988extractDBSGBYM_sE(byte[] payload) {
        if (UByteArray.m1450getSizeimpl(payload) <= 9) {
            return null;
        }
        return Integer.valueOf(UByteArray.m1449getw2LRezQ(payload, 9) & 255);
    }

    public final void requestSeed(int status) {
        setFeatureUnlockState(FeatureUnlockState.IN_PROGRESS);
        sendRequestMessage$default(this, RequestType.SEED, new byte[]{(byte) status}, null, 4, null);
    }

    /* JADX INFO: renamed from: extractSeed-GBYM_sE, reason: not valid java name */
    private final String m990extractSeedGBYM_sE(byte[] payload) {
        if (UByteArray.m1450getSizeimpl(payload) < 12) {
            return null;
        }
        return m998toHexGBYM_sE(UByteArray.m1444constructorimpl(ArraysKt.copyOfRange(payload, 8, 12)));
    }

    /* JADX INFO: renamed from: toHex-GBYM_sE, reason: not valid java name */
    private final String m998toHexGBYM_sE(byte[] bArr) {
        return CollectionsKt.joinToString$default(UByteArray.m1442boximpl(bArr), "", null, null, 0, null, new Function1() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseVehicleData.toHex_GBYM_sE$lambda$0((UByte) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toHex_GBYM_sE$lambda$0(UByte uByte) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(uByte.getData() & 255)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: extractDBSFromKeyResponse-GBYM_sE, reason: not valid java name */
    private final Integer m989extractDBSFromKeyResponseGBYM_sE(byte[] payload) {
        Timber.INSTANCE.d("[DEBUG FU] Extract DBS from key response " + UByteArray.m1450getSizeimpl(payload), new Object[0]);
        if (UByteArray.m1450getSizeimpl(payload) <= 8) {
            return null;
        }
        return Integer.valueOf(UByteArray.m1449getw2LRezQ(payload, 8) & 255);
    }

    private final byte[] toByteArray(String hexString) {
        int length = hexString.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = hexString.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        }
        return bArr;
    }

    private final void updateData() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.mConnected) {
            startFilterFunction();
            this.mConnected = true;
            onConnectionStart();
        } else {
            this.mUpdateDeltaTimeSec = (jCurrentTimeMillis - this.previousReadingTime) / 1000.0d;
        }
        this.previousReadingTime = jCurrentTimeMillis;
        this.mTripTimeSec += this.mUpdateDeltaTimeSec;
        Timber.INSTANCE.d("Delta time: " + this.mUpdateDeltaTimeSec, new Object[0]);
        this.updateDataCounter = this.updateDataCounter + 1;
    }

    public void setData$app_motoguzziRelease(Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Object obj = properties.get(DATAKEY_IS_METRIC);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            this.isMetricMeasure = bool.booleanValue();
        }
        Object obj2 = properties.get(DATAKEY_IS_CELSIUS);
        Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool2 != null) {
            this.isCelsiusTemp = bool2.booleanValue();
        }
        Object obj3 = properties.get(DATAKEY_TOTAL_APP_DISTANCE_KM);
        Double d = obj3 instanceof Double ? (Double) obj3 : null;
        if (d != null) {
            this.tripDistanceTotalAppStartKm = d.doubleValue();
        }
    }

    public final void destroy() {
        this.updateDataCounter = 0;
        this.clockSyncCounter = 0;
        CountDownTimer countDownTimer = this.filterTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.addressPrevious = "-----";
        this.addressRightPrevious = "-----";
        this.addressPayloads.clear();
    }

    private final void onConnectionStart() {
        ArrayList<SavedRoute> navigationList = SearchPlaceManager.INSTANCE.getNavigationList(PiaggioApplication.INSTANCE.getInstance());
        this.lastNavigationList = navigationList;
        int size = navigationList.size();
        this.max_enum_page_idle = size;
        Log.d(TAG, "max_enum_page_idle " + size);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.piaggio.bike.data.vehicle.BaseVehicleData$startFilterFunction$1] */
    private final void startFilterFunction() {
        this.filterTimer = new CountDownTimer() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData.startFilterFunction.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            {
                super(Long.MAX_VALUE, 30L);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                BaseVehicleData.this.onLowLatencyDataRefresh();
                OnLowLatencyData onLowLatencyDataListener = BaseVehicleData.this.getOnLowLatencyDataListener();
                if (onLowLatencyDataListener != null) {
                    onLowLatencyDataListener.onDataReady(BaseVehicleData.this);
                }
            }
        }.start();
    }

    private final Charset getCharsetEncoder() {
        if (this.utf8Encoding) {
            return Charsets.UTF_8;
        }
        return Charsets.ISO_8859_1;
    }

    static /* synthetic */ Pair createTwoLineUtf8SafeAddresses$default(BaseVehicleData baseVehicleData, String str, String str2, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTwoLineUtf8SafeAddresses");
        }
        if ((i2 & 4) != 0) {
            i = 15;
        }
        return baseVehicleData.createTwoLineUtf8SafeAddresses(str, str2, i);
    }

    private final Pair<String, String> createTwoLineUtf8SafeAddresses(String model, String address, int maxByteSize) {
        if (!this.utf8Encoding) {
            return INSTANCE.createTwoLineAddresses(model, address);
        }
        String string = StringsKt.trimEnd((CharSequence) address).toString();
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        int i = -1;
        int length2 = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = string.charAt(i2);
            byte[] bytes = String.valueOf(cCharAt).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length + length2 > maxByteSize) {
                break;
            }
            sb.append(cCharAt);
            length2 += bytes.length;
            if (cCharAt == ' ' || cCharAt == ',') {
                i = i2;
            }
        }
        int length3 = i >= maxByteSize / 2 ? i + 1 : sb.length();
        return TuplesKt.to(StringsKt.take(string, length3), StringsKt.trim(StringsKt.trim((CharSequence) StringsKt.drop(string, length3)).toString(), ','));
    }

    public static /* synthetic */ void sendRequestMessage$default(BaseVehicleData baseVehicleData, RequestType requestType, byte[] bArr, byte[] bArr2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendRequestMessage");
        }
        if ((i & 2) != 0) {
            bArr = null;
        }
        if ((i & 4) != 0) {
            bArr2 = null;
        }
        baseVehicleData.sendRequestMessage(requestType, bArr, bArr2);
    }

    public final void sendRequestMessage(RequestType type, byte[] data, byte[] extra) {
        byte[] bArrPlus;
        Intrinsics.checkNotNullParameter(type, "type");
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        boolean z = false;
        if (associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.isPMP4(), (Object) true) : false) {
            Timber.INSTANCE.d("[DEBUG FU] RequesatType " + type + " and data " + data, new Object[0]);
            IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector != null) {
                dashboardConnector.sendCommand(type.getValue(), data, extra);
                return;
            }
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 3 || i == 4) {
            bArrPlus = new byte[]{APP_REQUEST_HEADER, 3, type.getValue(), PPUCFG2, 1, 0, 1};
        } else {
            bArrPlus = new byte[]{APP_REQUEST_HEADER, 3, type.getValue(), 1, 1, 1, 1};
        }
        if (data != null) {
            bArrPlus = ArraysKt.plus(bArrPlus, data);
        }
        if (type == RequestType.VIN || type == RequestType.DBS) {
            startVinRequestTimeoutTimer();
        }
        if (DataManager.INSTANCE.getDashboardConnector() != null) {
            IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector2 != null && !dashboardConnector2.isConnected()) {
                z = true;
            }
            if (!z) {
                IDashboardConnector dashboardConnector3 = DataManager.INSTANCE.getDashboardConnector();
                if (dashboardConnector3 != null) {
                    dashboardConnector3.setPMP2CustomMessage(bArrPlus);
                    return;
                }
                return;
            }
        }
        setFeatureUnlockState(FeatureUnlockState.BLUETOOTH_DISCONNECTED);
    }

    /* JADX INFO: renamed from: triggerPhoneCall-IoAF18A, reason: not valid java name */
    public final Object m1000triggerPhoneCallIoAF18A(byte[] data) {
        IDashboardConnector dashboardConnector;
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrPlus = ArraysKt.plus(ArraysKt.plus(new byte[]{APP_REQUEST_HEADER, 2, RequestType.PHONE.getValue(), 1, 0, 1}, data), (byte) 0);
        if (DataManager.INSTANCE.getDashboardConnector() == null || (dashboardConnector = DataManager.INSTANCE.getDashboardConnector()) == null || !dashboardConnector.isConnected()) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m1373constructorimpl(ResultKt.createFailure(new VehicleDisconnectException()));
        }
        Timber.INSTANCE.i("Send to dashboard >>> " + ArraysKt.joinToString$default(bArrPlus, (CharSequence) ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), new Object[0]);
        IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector2 != null) {
            dashboardConnector2.setPMP2CustomMessage(bArrPlus);
        }
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m1373constructorimpl(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:270:0x0551  */
    /* JADX WARN: Code duplicated, block: B:272:0x055e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:273:0x0563  */
    /* JADX WARN: Code duplicated, block: B:278:0x0573  */
    /* JADX WARN: Code duplicated, block: B:279:0x0577  */
    /* JADX WARN: Code duplicated, block: B:280:0x057b  */
    /* JADX WARN: Code duplicated, block: B:282:0x057f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:283:0x0584  */
    public final void sendNavigatorDataToDashboard(NavigationData navigationDataOriginal, boolean sendStartPacket, String popupInfoPacketLine1Message, String popupInfoPacketLine2Message) {
        NavigationData navigationData;
        boolean z;
        String addressInLatin;
        String addressInLatin2;
        String addressInLatin3;
        String addressInLatin4;
        String modelId;
        String modelId2;
        String modelId3;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(popupInfoPacketLine1Message, "popupInfoPacketLine1Message");
        Intrinsics.checkNotNullParameter(popupInfoPacketLine2Message, "popupInfoPacketLine2Message");
        boolean zIsRunning = NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState().isRunning();
        Timber.Companion forest = Timber.INSTANCE;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        forest.d("Vehicle model id: " + (associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null), new Object[0]);
        Timber.INSTANCE.d("isNavigating: " + zIsRunning, new Object[0]);
        Timber.INSTANCE.d("hasUI: " + getHasUI(), new Object[0]);
        Timber.INSTANCE.d("Starting page_index: " + this.page_index, new Object[0]);
        if ((navigationDataOriginal == null || NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState().isIdle()) && getHasUI()) {
            this.page_index = 0;
            navigationData = new NavigationData();
            navigationData.setNextManeuverIcon(200);
            navigationData.setSpeedLimit(0);
        } else {
            if (this.page_index == 0) {
                this.page_index = 1;
            }
            navigationData = navigationDataOriginal;
        }
        if (navigationData == null) {
            return;
        }
        if (navigationData.getDistanceToNextManeuver() > 220 && !this.isNewManeuver) {
            this.isNewManeuver = true;
        }
        String str = TAG;
        Log.d(str, "isnevw: " + this.isNewManeuver);
        if (navigationData.getDistanceToNextManeuver() >= 200 || !this.isNewManeuver) {
            z = false;
        } else {
            this.isNewManeuver = false;
            z = true;
        }
        this.mDashboardOutputStream.reset();
        Timber.INSTANCE.d("Check page_index: " + this.page_index, new Object[0]);
        Timber.INSTANCE.d("PageChangedFlag: " + this.PageChangedFlag, new Object[0]);
        if (z && !getHasUI()) {
            Timber.INSTANCE.d("writePopupNavigationInfo - no ui", new Object[0]);
            writePopupNavigationInfo(popupInfoPacketLine1Message, popupInfoPacketLine2Message);
        } else if (this.PageChangedFlag) {
            if (this.page_index == 0) {
                Timber.INSTANCE.d("Write idle nav pop-up", new Object[0]);
                VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (Intrinsics.areEqual(associatedVehicleModel2 != null ? associatedVehicleModel2.getModelId() : null, "primavera_elettrica_tft")) {
                    writePopupNavigationInfoNavi(this.primaveraNaviIdleLine1, this.naviIdleLine2Str);
                } else {
                    writePopupNavigationInfoNavi(this.naviIdleLine1Str, this.naviIdleLine2Str);
                }
            } else {
                Timber.INSTANCE.d("Write running nav pop-up", new Object[0]);
                VehicleModel associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (Intrinsics.areEqual(associatedVehicleModel3 != null ? associatedVehicleModel3.getModelId() : null, "primavera_elettrica_tft")) {
                    writePopupNavigationInfoNavi(this.primaveraNaviRunningLine1, this.naviRunLine2Str);
                } else {
                    writePopupNavigationInfoNavi(this.naviRunLine1Str, this.naviRunLine2Str);
                }
            }
        } else {
            VehicleModel associatedVehicleModel4 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (!(associatedVehicleModel4 != null ? Intrinsics.areEqual((Object) associatedVehicleModel4.isPMP4(), (Object) true) : false)) {
                this.mDashboardOutputStream.write(-58);
            }
            Timber.INSTANCE.d("Write Maneuver info", new Object[0]);
            Timber.INSTANCE.d("Write speed limit info speedlimit " + navigationData.getSpeedLimit(), new Object[0]);
            VehicleModel associatedVehicleModel5 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if ((associatedVehicleModel5 == null || (modelId3 = associatedVehicleModel5.getModelId()) == null || !StringsKt.contains$default((CharSequence) modelId3, (CharSequence) "primavera_2026", false, 2, (Object) null)) ? false : true) {
                if (determineDestinationDisplayMode(navigationDataOriginal) && navigationData.getNextManeuverIcon() != 201) {
                    writeSendManeuverInfo(1, navigationData.getRoundAboutExitNumber(), navigationData.getAfterNextManeuverIcon(), navigationData.getDistanceToAfterNextManeuver());
                } else {
                    writeSendManeuverInfo(navigationData.getNextManeuverIcon(), navigationData.getRoundAboutExitNumber(), navigationData.getAfterNextManeuverIcon(), navigationData.getDistanceToAfterNextManeuver());
                }
            } else {
                writeSpeedLimitInfo(navigationData.getSpeedLimit());
                writeTtaInfo(navigationData.getTimeToArrival(), navigationData.getDistanceToArrival(), navigationData.getDistanceToNextManeuver());
                writeSendManeuverInfo(navigationData.getNextManeuverIcon(), navigationData.getRoundAboutExitNumber(), navigationData.getAfterNextManeuverIcon(), navigationData.getDistanceToAfterNextManeuver());
            }
            if (getHasUI()) {
                VehicleModel associatedVehicleModel6 = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (!Intrinsics.areEqual(associatedVehicleModel6 != null ? associatedVehicleModel6.getModelId() : null, "tuareg")) {
                    VehicleModel associatedVehicleModel7 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (!Intrinsics.areEqual(associatedVehicleModel7 != null ? associatedVehicleModel7.getModelId() : null, VehicleModel.ID_MG_V100)) {
                        VehicleModel associatedVehicleModel8 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (!Intrinsics.areEqual(associatedVehicleModel8 != null ? associatedVehicleModel8.getModelId() : null, "rs_440")) {
                            VehicleModel associatedVehicleModel9 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (!Intrinsics.areEqual(associatedVehicleModel9 != null ? associatedVehicleModel9.getModelId() : null, "gtx")) {
                                VehicleModel associatedVehicleModel10 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (!Intrinsics.areEqual(associatedVehicleModel10 != null ? associatedVehicleModel10.getModelId() : null, VehicleModel.ID_MG_V100_STELVIO)) {
                                    VehicleModel associatedVehicleModel11 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (!Intrinsics.areEqual(associatedVehicleModel11 != null ? associatedVehicleModel11.getModelId() : null, VehicleModel.ID_MG_V85_2023)) {
                                        VehicleModel associatedVehicleModel12 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (!((associatedVehicleModel12 == null || (modelId2 = associatedVehicleModel12.getModelId()) == null || !StringsKt.contains$default((CharSequence) modelId2, (CharSequence) "primavera_tft_hella", false, 2, (Object) null)) ? false : true)) {
                                            VehicleModel associatedVehicleModel13 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                            if (!Intrinsics.areEqual(associatedVehicleModel13 != null ? associatedVehicleModel13.getModelId() : null, "gts_supertech_310")) {
                                                VehicleModel associatedVehicleModel14 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                if (!Intrinsics.areEqual(associatedVehicleModel14 != null ? associatedVehicleModel14.getModelId() : null, "gts_supertech_310_my26")) {
                                                    VehicleModel associatedVehicleModel15 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                    if (!Intrinsics.areEqual(associatedVehicleModel15 != null ? associatedVehicleModel15.getModelId() : null, "gts_supertech_primavera_125")) {
                                                        VehicleModel associatedVehicleModel16 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                        if (!Intrinsics.areEqual(associatedVehicleModel16 != null ? associatedVehicleModel16.getModelId() : null, "gts_supertech_primavera_125_my26")) {
                                                            VehicleModel associatedVehicleModel17 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                            if (!Intrinsics.areEqual(associatedVehicleModel17 != null ? associatedVehicleModel17.getModelId() : null, "gts_supersport_125_my26")) {
                                                                VehicleModel associatedVehicleModel18 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                if (!Intrinsics.areEqual(associatedVehicleModel18 != null ? associatedVehicleModel18.getModelId() : null, "gts_supersport_310_my26")) {
                                                                    VehicleModel associatedVehicleModel19 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                    if (!Intrinsics.areEqual(associatedVehicleModel19 != null ? associatedVehicleModel19.getModelId() : null, "gts_125_super_my26")) {
                                                                        VehicleModel associatedVehicleModel20 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                        if (!Intrinsics.areEqual(associatedVehicleModel20 != null ? associatedVehicleModel20.getModelId() : null, "gts_310_super_my26")) {
                                                                            VehicleModel associatedVehicleModel21 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                            if (!Intrinsics.areEqual(associatedVehicleModel21 != null ? associatedVehicleModel21.getModelId() : null, "gts_e5_plus_125")) {
                                                                                VehicleModel associatedVehicleModel22 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                if (!Intrinsics.areEqual(associatedVehicleModel22 != null ? associatedVehicleModel22.getModelId() : null, "rsv4_e5_plus")) {
                                                                                    VehicleModel associatedVehicleModel23 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                    if (!Intrinsics.areEqual(associatedVehicleModel23 != null ? associatedVehicleModel23.getModelId() : null, "rsv4_x_works")) {
                                                                                        VehicleModel associatedVehicleModel24 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                        if (!Intrinsics.areEqual(associatedVehicleModel24 != null ? associatedVehicleModel24.getModelId() : null, "rsv4_x_works_adc")) {
                                                                                            VehicleModel associatedVehicleModel25 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                            if (!Intrinsics.areEqual(associatedVehicleModel25 != null ? associatedVehicleModel25.getModelId() : null, "tuono_v4")) {
                                                                                                VehicleModel associatedVehicleModel26 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                if (!Intrinsics.areEqual(associatedVehicleModel26 != null ? associatedVehicleModel26.getModelId() : null, "rs660_e5_plus")) {
                                                                                                    VehicleModel associatedVehicleModel27 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                    if (!Intrinsics.areEqual(associatedVehicleModel27 != null ? associatedVehicleModel27.getModelId() : null, "tuono660_e5_plus")) {
                                                                                                        VehicleModel associatedVehicleModel28 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                        if (Intrinsics.areEqual(associatedVehicleModel28 != null ? associatedVehicleModel28.getModelId() : null, "gts_e5_plus_310")) {
                                                                                                            if (this.utf8Encoding) {
                                                                                                                addressInLatin2 = navigationData.getAddress();
                                                                                                            } else {
                                                                                                                addressInLatin2 = navigationData.getAddress();
                                                                                                            }
                                                                                                            writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                                                        } else {
                                                                                                            VehicleModel associatedVehicleModel29 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                            if (!Intrinsics.areEqual(associatedVehicleModel29 != null ? associatedVehicleModel29.getModelId() : null, "gts_300_supertech_hella")) {
                                                                                                                VehicleModel associatedVehicleModel30 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                                if (!Intrinsics.areEqual(associatedVehicleModel30 != null ? associatedVehicleModel30.getModelId() : null, "gts_125_supertech_hella")) {
                                                                                                                    VehicleModel associatedVehicleModel31 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                                    if (Intrinsics.areEqual(associatedVehicleModel31 != null ? associatedVehicleModel31.getModelId() : null, "primavera_elettrica_tft")) {
                                                                                                                        Timber.INSTANCE.d("Write UI payload Vespa", new Object[0]);
                                                                                                                        if (this.utf8Encoding) {
                                                                                                                            addressInLatin3 = navigationData.getAddress();
                                                                                                                        } else {
                                                                                                                            addressInLatin3 = navigationData.getAddress();
                                                                                                                        }
                                                                                                                        if (shouldShowGasStation()) {
                                                                                                                            writeUIPayloadVespa(addressInLatin3, zIsRunning);
                                                                                                                        } else {
                                                                                                                            writeUIPayloadVespaWithoutGasStation(addressInLatin3, zIsRunning);
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        Timber.INSTANCE.d("Write payload", new Object[0]);
                                                                                                                        if (this.utf8Encoding || (addressInLatin4 = navigationData.getAddressInLatin()) == null) {
                                                                                                                            addressInLatin4 = navigationData.getAddress();
                                                                                                                        }
                                                                                                                        VehicleModel associatedVehicleModel32 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                                        if ((associatedVehicleModel32 == null || (modelId = associatedVehicleModel32.getModelId()) == null || !StringsKt.contains$default((CharSequence) modelId, (CharSequence) "primavera_2026", false, 2, (Object) null)) ? false : true) {
                                                                                                                            boolean zDetermineDestinationDisplayMode = determineDestinationDisplayMode(navigationDataOriginal);
                                                                                                                            Timber.INSTANCE.d("[P26] address " + addressInLatin4, new Object[0]);
                                                                                                                            Timber.INSTANCE.d("[P26] shouldShowDestination " + zDetermineDestinationDisplayMode, new Object[0]);
                                                                                                                            String strTake = addressInLatin4 != null ? StringsKt.take(addressInLatin4, 26) : null;
                                                                                                                            int roundAboutExitNumber = navigationData.getRoundAboutExitNumber();
                                                                                                                            if (roundAboutExitNumber > 0) {
                                                                                                                                strTake = "EXIT " + roundAboutExitNumber;
                                                                                                                            }
                                                                                                                            if (zDetermineDestinationDisplayMode) {
                                                                                                                                strTake = navigationDataOriginal != null ? navigationDataOriginal.getDestinationAddress() : null;
                                                                                                                            }
                                                                                                                            if (strTake == null) {
                                                                                                                                strTake = "";
                                                                                                                            }
                                                                                                                            writeUIPayload(buildDistanceString(navigationData, strTake, zDetermineDestinationDisplayMode), zIsRunning);
                                                                                                                        } else {
                                                                                                                            writeUIPayload(addressInLatin4, zIsRunning);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    Timber.INSTANCE.d("Write UI payload Vespa", new Object[0]);
                                                                                                                    if (this.utf8Encoding) {
                                                                                                                        addressInLatin3 = navigationData.getAddress();
                                                                                                                    } else {
                                                                                                                        addressInLatin3 = navigationData.getAddress();
                                                                                                                    }
                                                                                                                    if (shouldShowGasStation()) {
                                                                                                                        writeUIPayloadVespa(addressInLatin3, zIsRunning);
                                                                                                                    } else {
                                                                                                                        writeUIPayloadVespaWithoutGasStation(addressInLatin3, zIsRunning);
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                Timber.INSTANCE.d("Write UI payload Vespa", new Object[0]);
                                                                                                                if (this.utf8Encoding || (addressInLatin3 = navigationData.getAddressInLatin()) == null) {
                                                                                                                    addressInLatin3 = navigationData.getAddress();
                                                                                                                }
                                                                                                                if (shouldShowGasStation()) {
                                                                                                                    writeUIPayloadVespa(addressInLatin3, zIsRunning);
                                                                                                                } else {
                                                                                                                    writeUIPayloadVespaWithoutGasStation(addressInLatin3, zIsRunning);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (this.utf8Encoding) {
                                                                                                            addressInLatin2 = navigationData.getAddress();
                                                                                                        } else {
                                                                                                            addressInLatin2 = navigationData.getAddress();
                                                                                                        }
                                                                                                        writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                                                    }
                                                                                                } else {
                                                                                                    if (this.utf8Encoding) {
                                                                                                        addressInLatin2 = navigationData.getAddress();
                                                                                                    } else {
                                                                                                        addressInLatin2 = navigationData.getAddress();
                                                                                                    }
                                                                                                    writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                                                }
                                                                                            } else {
                                                                                                if (this.utf8Encoding) {
                                                                                                    addressInLatin2 = navigationData.getAddress();
                                                                                                } else {
                                                                                                    addressInLatin2 = navigationData.getAddress();
                                                                                                }
                                                                                                writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                                            }
                                                                                        } else {
                                                                                            if (this.utf8Encoding) {
                                                                                                addressInLatin2 = navigationData.getAddress();
                                                                                            } else {
                                                                                                addressInLatin2 = navigationData.getAddress();
                                                                                            }
                                                                                            writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                                        }
                                                                                    } else {
                                                                                        if (this.utf8Encoding) {
                                                                                            addressInLatin2 = navigationData.getAddress();
                                                                                        } else {
                                                                                            addressInLatin2 = navigationData.getAddress();
                                                                                        }
                                                                                        writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                                    }
                                                                                } else {
                                                                                    if (this.utf8Encoding) {
                                                                                        addressInLatin2 = navigationData.getAddress();
                                                                                    } else {
                                                                                        addressInLatin2 = navigationData.getAddress();
                                                                                    }
                                                                                    writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                                }
                                                                            } else {
                                                                                if (this.utf8Encoding) {
                                                                                    addressInLatin2 = navigationData.getAddress();
                                                                                } else {
                                                                                    addressInLatin2 = navigationData.getAddress();
                                                                                }
                                                                                writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                            }
                                                                        } else {
                                                                            if (this.utf8Encoding) {
                                                                                addressInLatin2 = navigationData.getAddress();
                                                                            } else {
                                                                                addressInLatin2 = navigationData.getAddress();
                                                                            }
                                                                            writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                        }
                                                                    } else {
                                                                        if (this.utf8Encoding) {
                                                                            addressInLatin2 = navigationData.getAddress();
                                                                        } else {
                                                                            addressInLatin2 = navigationData.getAddress();
                                                                        }
                                                                        writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                    }
                                                                } else {
                                                                    if (this.utf8Encoding) {
                                                                        addressInLatin2 = navigationData.getAddress();
                                                                    } else {
                                                                        addressInLatin2 = navigationData.getAddress();
                                                                    }
                                                                    writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                                }
                                                            } else {
                                                                if (this.utf8Encoding) {
                                                                    addressInLatin2 = navigationData.getAddress();
                                                                } else {
                                                                    addressInLatin2 = navigationData.getAddress();
                                                                }
                                                                writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                            }
                                                        } else {
                                                            if (this.utf8Encoding) {
                                                                addressInLatin2 = navigationData.getAddress();
                                                            } else {
                                                                addressInLatin2 = navigationData.getAddress();
                                                            }
                                                            writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                        }
                                                    } else {
                                                        if (this.utf8Encoding) {
                                                            addressInLatin2 = navigationData.getAddress();
                                                        } else {
                                                            addressInLatin2 = navigationData.getAddress();
                                                        }
                                                        writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                    }
                                                } else {
                                                    if (this.utf8Encoding) {
                                                        addressInLatin2 = navigationData.getAddress();
                                                    } else {
                                                        addressInLatin2 = navigationData.getAddress();
                                                    }
                                                    writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                                }
                                            } else {
                                                if (this.utf8Encoding) {
                                                    addressInLatin2 = navigationData.getAddress();
                                                } else {
                                                    addressInLatin2 = navigationData.getAddress();
                                                }
                                                writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                            }
                                        } else {
                                            if (this.utf8Encoding) {
                                                addressInLatin2 = navigationData.getAddress();
                                            } else {
                                                addressInLatin2 = navigationData.getAddress();
                                            }
                                            writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                        }
                                    } else {
                                        if (this.utf8Encoding) {
                                            addressInLatin2 = navigationData.getAddress();
                                        } else {
                                            addressInLatin2 = navigationData.getAddress();
                                        }
                                        writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                    }
                                } else {
                                    if (this.utf8Encoding) {
                                        addressInLatin2 = navigationData.getAddress();
                                    } else {
                                        addressInLatin2 = navigationData.getAddress();
                                    }
                                    writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                                }
                            } else {
                                if (this.utf8Encoding) {
                                    addressInLatin2 = navigationData.getAddress();
                                } else {
                                    addressInLatin2 = navigationData.getAddress();
                                }
                                writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                            }
                        } else {
                            if (this.utf8Encoding) {
                                addressInLatin2 = navigationData.getAddress();
                            } else {
                                addressInLatin2 = navigationData.getAddress();
                            }
                            writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                        }
                    } else {
                        if (this.utf8Encoding) {
                            addressInLatin2 = navigationData.getAddress();
                        } else {
                            addressInLatin2 = navigationData.getAddress();
                        }
                        writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                    }
                } else {
                    if (this.utf8Encoding || (addressInLatin2 = navigationData.getAddressInLatin()) == null) {
                        addressInLatin2 = navigationData.getAddress();
                    }
                    writeUIPayloadTuareg(addressInLatin2, zIsRunning);
                }
            } else {
                Timber.INSTANCE.d("no ui writing address info", new Object[0]);
                if (this.utf8Encoding || (addressInLatin = navigationData.getAddressInLatin()) == null) {
                    addressInLatin = navigationData.getAddress();
                }
                if (addressInLatin != null) {
                    if (!Intrinsics.areEqual(this.addressPrevious, addressInLatin)) {
                        this.addressUpdateCounter = this.maxAddressUpdateAttempts;
                    }
                    writeAddressInfo(addressInLatin);
                    this.addressPrevious = addressInLatin;
                }
            }
            if (sendStartPacket && !getHasUI()) {
                if (NavigatorMap.INSTANCE.getSharedInstance().getIsSpeedLimitTrackingEnabled()) {
                    if (NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState().isRunning()) {
                        Timber.INSTANCE.d("Write start nav info", new Object[0]);
                        writeStartNavigationInfo();
                    }
                } else {
                    Timber.INSTANCE.d("Write start nav info", new Object[0]);
                    writeStartNavigationInfo();
                }
            }
        }
        if (NavigatorMap.INSTANCE.getSharedInstance().isRunningHeadless() && navigationDataOriginal != null) {
            writeSpeedLimitInfo(navigationDataOriginal.getSpeedLimit());
        }
        if (this.mDashboardOutputStream.size() > 1) {
            int size = this.mDashboardOutputStream.size();
            int i = this.MAX_INFO_MESSAGE_LENGTH;
            if (size > i) {
                Log.e(str, "error sending payload: message length greater than " + i + " bytes");
                return;
            }
            Log.d(str, "sending payload");
            VehicleModel associatedVehicleModel33 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel33 != null ? associatedVehicleModel33.getModelId() : null, "gts_125_hella")) {
                return;
            }
            VehicleModel associatedVehicleModel34 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel34 != null ? associatedVehicleModel34.getModelId() : null, "gts_300_hella")) {
                return;
            }
            VehicleModel associatedVehicleModel35 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel35 != null ? associatedVehicleModel35.getModelId() : null, "gts_310_hella")) {
                return;
            }
            VehicleModel associatedVehicleModel36 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel36 != null ? associatedVehicleModel36.getModelId() : null, "primavera_lcd_hella")) {
                return;
            }
            VehicleModel associatedVehicleModel37 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel37 != null ? associatedVehicleModel37.getModelId() : null, "primavera_elettrica_lcd")) {
                return;
            }
            VehicleModel associatedVehicleModel38 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel38 != null ? associatedVehicleModel38.getModelId() : null, "gtv_300_hella")) {
                return;
            }
            if (this.needsTempFix && (bArr = (byte[]) CollectionsKt.firstOrNull((List) this.addressPayloads)) != null) {
                this.mDashboardOutputStream.write(bArr);
                this.currentAddressUpdateAttempt++;
                if (!this.addressPayloads.isEmpty() && this.currentAddressUpdateAttempt >= this.maxAddressUpdateAttempts) {
                    this.addressPayloads.remove(0);
                    this.currentAddressUpdateAttempt = 0;
                }
            }
            Timber.INSTANCE.i("Send nav data to dashboard >>> payload size: " + this.mDashboardOutputStream.toByteArray().length, new Object[0]);
            Timber.Companion forest2 = Timber.INSTANCE;
            byte[] byteArray = this.mDashboardOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            forest2.i("Send nav data to dashboard >>> " + ArraysKt.joinToString$default(byteArray, (CharSequence) ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), new Object[0]);
            IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector != null) {
                byte[] byteArray2 = this.mDashboardOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                dashboardConnector.setPMP2CustomMessage(byteArray2);
            }
        }
    }

    private final String buildDistanceString(NavigationData navigationDataOriginal, String address, boolean isDestination) {
        if (isDestination) {
            return buildDestinationDistanceString(navigationDataOriginal, navigationDataOriginal.getDestinationAddress());
        }
        return address + " |" + formatDistance(navigationDataOriginal.getDistanceToNextManeuver());
    }

    private final String buildDestinationDistanceString(NavigationData navigationDataOriginal, String address) {
        String distance = formatDistance(navigationDataOriginal.getDistanceToArrival());
        String str = distance + " " + formatTime(navigationDataOriginal.getTimeToArrival());
        if (str.length() <= 13) {
            distance = str;
        }
        return address + "|" + distance;
    }

    private final String formatDistance(int meters) {
        if (this.isMetricMeasure) {
            if (meters < 100) {
                return ((meters / 10) * 10) + " m";
            }
            if (meters < 1000) {
                int i = ((meters + 25) / 50) * 50;
                if (i >= 1000) {
                    return "1 km";
                }
                return i + " m";
            }
            return ((int) Math.rint(((double) meters) / 1000.0d)) + " km";
        }
        int iRoundToInt = MathKt.roundToInt(((double) meters) * 1.09361d);
        if (iRoundToInt >= 1760) {
            return ((int) Math.rint(((double) iRoundToInt) / 1760.0d)) + " mi";
        }
        if (iRoundToInt < 100) {
            return ((iRoundToInt / 10) * 10) + " yd";
        }
        int i2 = ((iRoundToInt + 25) / 50) * 50;
        if (i2 >= 1760) {
            return "1 mi";
        }
        return i2 + " yd";
    }

    private final String formatTime(int minutes) {
        if (minutes < 1) {
            return "00:01";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d min", Arrays.copyOf(new Object[]{Integer.valueOf(minutes)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void writeSendManeuverInfo(int nextManeuverIcon, int roundaboutExitNumber, int afterNextManeuverIcon, int distanceToAfterNextManeuver) {
        this.mDashboardOutputStream.write(1);
        this.mDashboardOutputStream.write((byte) nextManeuverIcon);
        this.mDashboardOutputStream.write((byte) roundaboutExitNumber);
        this.mDashboardOutputStream.write(0);
        this.mDashboardOutputStream.write((byte) afterNextManeuverIcon);
        if (distanceToAfterNextManeuver >= 0) {
            this.mDashboardOutputStream.write((distanceToAfterNextManeuver >>> 16) & 255);
            this.mDashboardOutputStream.write((distanceToAfterNextManeuver >>> 8) & 255);
            this.mDashboardOutputStream.write(distanceToAfterNextManeuver & 255);
        } else {
            this.mDashboardOutputStream.write(-1);
            this.mDashboardOutputStream.write(-1);
            this.mDashboardOutputStream.write(-1);
        }
        this.mDashboardOutputStream.write(0);
    }

    private final void writeSpeedLimitInfo(int speedLimit) {
        Vehicle associatedVehicle;
        List<String> list = this.speedLimitFixModels;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (CollectionsKt.contains(list, associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null) && (associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle()) != null && associatedVehicle.getIsImperialDistance()) {
            speedLimit++;
        }
        this.mDashboardOutputStream.write(2);
        this.mDashboardOutputStream.write((byte) speedLimit);
        this.mDashboardOutputStream.write(0);
    }

    private final void writeTtaInfo(int timeToArrival, int distanceToArrival, int distanceToNextManeuver) {
        this.mDashboardOutputStream.write(3);
        if (timeToArrival >= 0) {
            this.mDashboardOutputStream.write((timeToArrival >>> 8) & 255);
            this.mDashboardOutputStream.write((byte) timeToArrival);
        } else {
            this.mDashboardOutputStream.write(0);
            this.mDashboardOutputStream.write(0);
        }
        if (distanceToArrival >= 0) {
            this.mDashboardOutputStream.write((distanceToArrival >>> 16) & 255);
            this.mDashboardOutputStream.write((distanceToArrival >>> 8) & 255);
            this.mDashboardOutputStream.write((byte) distanceToArrival);
        } else {
            this.mDashboardOutputStream.write(-1);
            this.mDashboardOutputStream.write(-1);
            this.mDashboardOutputStream.write(-1);
        }
        if (distanceToNextManeuver >= 0) {
            this.mDashboardOutputStream.write((distanceToNextManeuver >>> 16) & 255);
            this.mDashboardOutputStream.write((distanceToNextManeuver >>> 8) & 255);
            this.mDashboardOutputStream.write((byte) distanceToNextManeuver);
        } else {
            this.mDashboardOutputStream.write(-1);
            this.mDashboardOutputStream.write(-1);
            this.mDashboardOutputStream.write(-1);
        }
        this.mDashboardOutputStream.write(0);
    }

    private final byte[] convertToISOLatin1(String input) {
        String strNormalize = Normalizer.normalize(input, Normalizer.Form.NFD);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        String strReplace = new Regex("\\p{M}").replace(strNormalize, "");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to((char) 272, "D"), TuplesKt.to((char) 273, "d"), TuplesKt.to((char) 268, ServiceProgram.Intervention.CLEANING), TuplesKt.to((char) 269, "c"), TuplesKt.to((char) 262, ServiceProgram.Intervention.CLEANING), TuplesKt.to((char) 263, "c"), TuplesKt.to((char) 352, ExifInterface.LATITUDE_SOUTH), TuplesKt.to((char) 353, "s"), TuplesKt.to((char) 381, "Z"), TuplesKt.to((char) 382, "z"), TuplesKt.to((char) 321, ServiceProgram.Intervention.LUBRICATION), TuplesKt.to((char) 322, "l"), TuplesKt.to((char) 327, "N"), TuplesKt.to((char) 328, NotificationBundleProcessor.PUSH_MINIFIED_BUTTON_TEXT), TuplesKt.to((char) 344, ServiceProgram.Intervention.REPLACING), TuplesKt.to((char) 345, "r"), TuplesKt.to((char) 356, ExifInterface.GPS_DIRECTION_TRUE), TuplesKt.to((char) 357, "t"), TuplesKt.to((char) 227, "a"), TuplesKt.to((char) 225, "a"), TuplesKt.to((char) 224, "a"), TuplesKt.to((char) 7843, "a"), TuplesKt.to((char) 7841, "a"), TuplesKt.to((char) 259, "a"), TuplesKt.to((char) 7855, "a"), TuplesKt.to((char) 7857, "a"), TuplesKt.to((char) 7859, "a"), TuplesKt.to((char) 7863, "a"), TuplesKt.to((char) 226, "a"), TuplesKt.to((char) 7845, "a"), TuplesKt.to((char) 7847, "a"), TuplesKt.to((char) 7849, "a"), TuplesKt.to((char) 7853, "a"), TuplesKt.to((char) 233, "e"), TuplesKt.to((char) 232, "e"), TuplesKt.to((char) 7867, "e"), TuplesKt.to((char) 7865, "e"), TuplesKt.to((char) 234, "e"), TuplesKt.to((char) 7871, "e"), TuplesKt.to((char) 7873, "e"), TuplesKt.to((char) 7875, "e"), TuplesKt.to((char) 237, "i"), TuplesKt.to((char) 236, "i"), TuplesKt.to((char) 7881, "i"), TuplesKt.to((char) 7883, "i"), TuplesKt.to((char) 297, "i"), TuplesKt.to((char) 243, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 242, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7887, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7885, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 244, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7889, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7891, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7893, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7897, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 245, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7899, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7901, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 7907, NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST), TuplesKt.to((char) 250, "u"), TuplesKt.to((char) 249, "u"), TuplesKt.to((char) 7911, "u"), TuplesKt.to((char) 7909, "u"), TuplesKt.to((char) 432, "u"), TuplesKt.to((char) 7913, "u"), TuplesKt.to((char) 7915, "u"), TuplesKt.to((char) 7921, "u"), TuplesKt.to((char) 366, "U"), TuplesKt.to((char) 367, "u"), TuplesKt.to((char) 253, "y"), TuplesKt.to((char) 7923, "y"), TuplesKt.to((char) 7925, "y"), TuplesKt.to((char) 7927, "y"));
        StringBuilder sb = new StringBuilder();
        int length = strReplace.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strReplace.charAt(i);
            Object objValueOf = (String) mapMapOf.get(Character.valueOf(cCharAt));
            if (objValueOf == null) {
                objValueOf = Character.valueOf(cCharAt);
            }
            sb.append(objValueOf);
        }
        String string = sb.toString();
        try {
            Charset iso8859_1_sets = this.iso8859_1_sets;
            Intrinsics.checkNotNullExpressionValue(iso8859_1_sets, "iso8859_1_sets");
            byte[] bytes = string.getBytes(iso8859_1_sets);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    private final void createAddressPayload(byte[] data, byte position) {
        if (data != null) {
            if (data.length == 0) {
                data = null;
            }
            if (data != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(new byte[]{4, position, 0});
                byteArrayOutputStream.write(data);
                byteArrayOutputStream.write(0);
                List<byte[]> list = this.addressPayloads;
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                list.add(byteArray);
            }
        }
    }

    static /* synthetic */ byte[] encodeStringToByteArray$default(BaseVehicleData baseVehicleData, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeStringToByteArray");
        }
        if ((i2 & 2) != 0) {
            i = baseVehicleData.maxAddressPayloadSize;
        }
        return baseVehicleData.encodeStringToByteArray(str, i);
    }

    private final byte[] encodeStringToByteArray(String input, int maxSize) {
        String string = StringsKt.trimEnd((CharSequence) input).toString();
        if (!Intrinsics.areEqual(getCharsetEncoder(), Charsets.UTF_8)) {
            return convertToISOLatin1(string);
        }
        ByteBuffer byteBufferEncode = getCharsetEncoder().encode(CharBuffer.wrap(string));
        if (byteBufferEncode.remaining() <= maxSize) {
            byte[] bArr = new byte[byteBufferEncode.remaining()];
            byteBufferEncode.get(bArr);
            return bArr;
        }
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            byte[] bytes = String.valueOf(cCharAt).getBytes(getCharsetEncoder());
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length + length2 > maxSize) {
                break;
            }
            sb.append(cCharAt);
            length2 += bytes.length;
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        byte[] bytes2 = string2.getBytes(getCharsetEncoder());
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return bytes2;
    }

    private final void checkEncodedSizeAndSetFlag(String address) {
        if (this.utf8Encoding) {
            this.shouldSendSeparateAddresses = encodeStringToByteArray$default(this, address, 0, 2, null).length >= this.maxAddressPayloadSize + (-12);
        }
    }

    private final void writeAddressInfoRight(String address) {
        if (address == null) {
            return;
        }
        try {
            byte[] bArrEncodeStringToByteArray = encodeStringToByteArray(StringsKt.take(address, 32), 32);
            if (this.needsTempFix) {
                if (Intrinsics.areEqual(address, this.addressRightPrevious)) {
                    return;
                }
                createAddressPayload(bArrEncodeStringToByteArray, (byte) 2);
            } else if (this.addressRightUpdateCounter > 0) {
                if (!this.shouldSendSeparateAddresses || this.addressUpdateCounter <= 0) {
                    this.mDashboardOutputStream.write(4);
                    this.mDashboardOutputStream.write(2);
                    this.mDashboardOutputStream.write(0);
                    if (bArrEncodeStringToByteArray.length == 0) {
                        this.mDashboardOutputStream.write(new byte[32]);
                    } else {
                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray);
                    }
                    this.mDashboardOutputStream.write(0);
                    this.addressRightUpdateCounter--;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Error writing Address info: " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0379  */
    /* JADX WARN: Code duplicated, block: B:162:0x037b  */
    /* JADX WARN: Code duplicated, block: B:166:0x039b A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:168:0x03a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x03a5 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03ae A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03b9 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03bd A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:294:0x05ea A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:296:0x05fd A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0607 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:299:0x0633 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:301:0x063c A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:302:0x0641  */
    /* JADX WARN: Code duplicated, block: B:305:0x064a A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:307:0x0652 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:308:0x0657  */
    /* JADX WARN: Code duplicated, block: B:311:0x0661 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:313:0x0669 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:314:0x066e  */
    /* JADX WARN: Code duplicated, block: B:317:0x0677 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:319:0x067f A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:320:0x0684  */
    /* JADX WARN: Code duplicated, block: B:323:0x068d A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:325:0x0695 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:326:0x069a  */
    /* JADX WARN: Code duplicated, block: B:329:0x06a3 A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:331:0x06ab A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:332:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:335:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:336:0x06bb A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:337:0x06cc A[Catch: Exception -> 0x06ee, TryCatch #0 {Exception -> 0x06ee, blocks: (B:6:0x000f, B:8:0x001b, B:10:0x0021, B:13:0x003b, B:17:0x005e, B:164:0x0395, B:166:0x039b, B:169:0x03a5, B:171:0x03ae, B:173:0x03b9, B:175:0x03bd, B:177:0x03c6, B:180:0x03cf, B:338:0x06e7, B:181:0x0406, B:183:0x040e, B:185:0x0414, B:187:0x041a, B:189:0x0422, B:191:0x0428, B:193:0x042e, B:195:0x0436, B:197:0x043c, B:199:0x0442, B:201:0x044a, B:203:0x0450, B:205:0x0456, B:207:0x045e, B:209:0x0464, B:211:0x046d, B:213:0x0475, B:215:0x047b, B:217:0x0483, B:219:0x048b, B:221:0x0491, B:225:0x04a4, B:227:0x04ac, B:229:0x04b2, B:231:0x04b8, B:233:0x04c0, B:235:0x04c6, B:237:0x04cc, B:239:0x04d4, B:241:0x04da, B:243:0x04e0, B:245:0x04e8, B:247:0x04ee, B:249:0x04f6, B:251:0x04fe, B:253:0x0504, B:255:0x050c, B:257:0x0514, B:259:0x051a, B:261:0x0522, B:263:0x052a, B:265:0x0530, B:267:0x0538, B:269:0x0540, B:271:0x0546, B:273:0x054e, B:275:0x0556, B:277:0x055c, B:279:0x0564, B:281:0x056c, B:283:0x0572, B:286:0x057b, B:288:0x0583, B:290:0x0589, B:292:0x0596, B:293:0x05ce, B:294:0x05ea, B:296:0x05fd, B:298:0x060c, B:297:0x0607, B:299:0x0633, B:301:0x063c, B:303:0x0642, B:305:0x064a, B:307:0x0652, B:309:0x0658, B:311:0x0661, B:313:0x0669, B:315:0x066f, B:317:0x0677, B:319:0x067f, B:321:0x0685, B:323:0x068d, B:325:0x0695, B:327:0x069b, B:329:0x06a3, B:331:0x06ab, B:333:0x06b1, B:336:0x06bb, B:337:0x06cc, B:19:0x0076, B:21:0x0080, B:23:0x0086, B:25:0x008e, B:29:0x00ac, B:31:0x00c3, B:33:0x00cb, B:35:0x00d1, B:37:0x00d7, B:41:0x00f5, B:42:0x0109, B:44:0x0111, B:46:0x0117, B:48:0x0124, B:52:0x0140, B:54:0x015b, B:56:0x0163, B:58:0x0169, B:159:0x0357, B:163:0x037c, B:62:0x017d, B:64:0x0185, B:66:0x018b, B:68:0x0191, B:70:0x0199, B:72:0x019f, B:74:0x01a5, B:76:0x01ad, B:78:0x01b3, B:80:0x01b9, B:82:0x01c1, B:84:0x01c7, B:86:0x01cf, B:88:0x01d7, B:90:0x01dd, B:92:0x01e5, B:94:0x01ed, B:96:0x01f3, B:98:0x01fb, B:100:0x0203, B:102:0x0209, B:104:0x0211, B:106:0x0219, B:108:0x021f, B:110:0x0227, B:112:0x022f, B:114:0x0235, B:116:0x023d, B:118:0x0245, B:120:0x024b, B:123:0x0255, B:125:0x025d, B:127:0x0263, B:129:0x0269, B:131:0x0271, B:133:0x0277, B:135:0x0280, B:137:0x0288, B:139:0x028e, B:142:0x0298, B:144:0x02b0, B:146:0x02b6, B:148:0x02bc, B:152:0x02dc, B:153:0x02f8, B:154:0x031d, B:158:0x033b), top: B:343:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:344:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0178  */
    private final void writeAddressInfo(String address) {
        CharSequence charSequence;
        boolean z;
        byte[] bArrEncodeStringToByteArray$default;
        byte[] bArrEncodeStringToByteArray$default2;
        byte[] bArrEncodeStringToByteArray$default3;
        boolean z2;
        String str;
        String modelId;
        String modelId2;
        boolean z3;
        byte[] bArrEncodeStringToByteArray$default4;
        byte[] bArrEncodeStringToByteArray$default5;
        VehicleModel associatedVehicleModel;
        VehicleModel associatedVehicleModel2;
        String modelId3;
        VehicleModel associatedVehicleModel3;
        String modelId4;
        VehicleModel associatedVehicleModel4;
        String modelId5;
        VehicleModel associatedVehicleModel5;
        String modelId6;
        VehicleModel associatedVehicleModel6;
        String modelId7;
        VehicleModel associatedVehicleModel7;
        String modelId8;
        int i;
        String modelId9;
        String modelId10;
        String str2 = address;
        if (str2 == null) {
            return;
        }
        try {
            StringsKt.take(str2, 36);
            VehicleModel associatedVehicleModel8 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel8 != null ? associatedVehicleModel8.getModelId() : null, "tuareg")) {
                Pair<String, String> pairCreateTwoLineAddresses = INSTANCE.createTwoLineAddresses("tuareg", str2);
                String strComponent1 = pairCreateTwoLineAddresses.component1();
                String strComponent2 = pairCreateTwoLineAddresses.component2();
                z3 = strComponent2.length() > 0;
                charSequence = "primavera_tft_hella";
                bArrEncodeStringToByteArray$default3 = encodeStringToByteArray$default(this, StringsKt.take(str2, 36), 0, 2, null);
                bArrEncodeStringToByteArray$default2 = encodeStringToByteArray$default(this, strComponent1, 0, 2, null);
                bArrEncodeStringToByteArray$default = encodeStringToByteArray$default(this, strComponent2, 0, 2, null);
            } else {
                charSequence = "primavera_tft_hella";
                VehicleModel associatedVehicleModel9 = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (Intrinsics.areEqual(associatedVehicleModel9 != null ? associatedVehicleModel9.getModelId() : null, "rs_440")) {
                    Pair<String, String> pairCreateTwoLineAddresses2 = INSTANCE.createTwoLineAddresses("rs_440", str2);
                    String strComponent3 = pairCreateTwoLineAddresses2.component1();
                    String strComponent4 = pairCreateTwoLineAddresses2.component2();
                    z3 = strComponent4.length() > 0;
                    bArrEncodeStringToByteArray$default4 = encodeStringToByteArray$default(this, StringsKt.take(str2, 40), 0, 2, null);
                    bArrEncodeStringToByteArray$default5 = encodeStringToByteArray$default(this, strComponent3, 0, 2, null);
                    bArrEncodeStringToByteArray$default = encodeStringToByteArray$default(this, strComponent4, 0, 2, null);
                } else {
                    VehicleModel associatedVehicleModel10 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (Intrinsics.areEqual(associatedVehicleModel10 != null ? associatedVehicleModel10.getModelId() : null, "gtx")) {
                        Pair<String, String> pairCreateTwoLineAddresses3 = INSTANCE.createTwoLineAddresses("gtx", str2);
                        String strComponent5 = pairCreateTwoLineAddresses3.component1();
                        String strComponent6 = pairCreateTwoLineAddresses3.component2();
                        z3 = strComponent6.length() > 0;
                        bArrEncodeStringToByteArray$default4 = encodeStringToByteArray$default(this, StringsKt.take(str2, 40), 0, 2, null);
                        bArrEncodeStringToByteArray$default5 = encodeStringToByteArray$default(this, strComponent5, 0, 2, null);
                        bArrEncodeStringToByteArray$default = encodeStringToByteArray$default(this, strComponent6, 0, 2, null);
                    } else {
                        VehicleModel associatedVehicleModel11 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (associatedVehicleModel11 != null && (modelId2 = associatedVehicleModel11.getModelId()) != null && StringsKt.contains$default((CharSequence) modelId2, (CharSequence) "primavera_2026", false, 2, (Object) null)) {
                            Pair<String, String> pairHandlePrimaveraTwoLineDashboardAddress = handlePrimaveraTwoLineDashboardAddress(address);
                            String strComponent7 = pairHandlePrimaveraTwoLineDashboardAddress.component1();
                            String strComponent8 = pairHandlePrimaveraTwoLineDashboardAddress.component2();
                            boolean z4 = strComponent8.length() > 0;
                            byte[] bArrEncodeStringToByteArray = encodeStringToByteArray(StringsKt.take(str2, 26), 26);
                            byte[] bArrEncodeStringToByteArray2 = encodeStringToByteArray(strComponent7, 13);
                            bArrEncodeStringToByteArray$default = encodeStringToByteArray(strComponent8, 13);
                            boolean z5 = z4;
                            bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray2;
                            bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray;
                            z2 = z5;
                        } else {
                            VehicleModel associatedVehicleModel12 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (associatedVehicleModel12 == null || (modelId = associatedVehicleModel12.getModelId()) == null) {
                                z = true;
                            } else {
                                z = true;
                                if (StringsKt.contains$default((CharSequence) modelId, charSequence, false, 2, (Object) null)) {
                                    str2 = address;
                                    Pair pairCreateTwoLineUtf8SafeAddresses$default = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                    String str3 = (String) pairCreateTwoLineUtf8SafeAddresses$default.component1();
                                    str = (String) pairCreateTwoLineUtf8SafeAddresses$default.component2();
                                    if (str.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    byte[] bArrEncodeStringToByteArray3 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                    byte[] bArrEncodeStringToByteArray4 = encodeStringToByteArray(str3, 15);
                                    bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                    bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray4;
                                    bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray3;
                                }
                            }
                            VehicleModel associatedVehicleModel13 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (!Intrinsics.areEqual(associatedVehicleModel13 != null ? associatedVehicleModel13.getModelId() : null, "gts_supertech_310")) {
                                VehicleModel associatedVehicleModel14 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (!Intrinsics.areEqual(associatedVehicleModel14 != null ? associatedVehicleModel14.getModelId() : null, "gts_supertech_310_my26")) {
                                    VehicleModel associatedVehicleModel15 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (!Intrinsics.areEqual(associatedVehicleModel15 != null ? associatedVehicleModel15.getModelId() : null, "gts_supertech_primavera_125")) {
                                        VehicleModel associatedVehicleModel16 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (!Intrinsics.areEqual(associatedVehicleModel16 != null ? associatedVehicleModel16.getModelId() : null, "gts_supertech_primavera_125_my26")) {
                                            VehicleModel associatedVehicleModel17 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                            if (!Intrinsics.areEqual(associatedVehicleModel17 != null ? associatedVehicleModel17.getModelId() : null, "gts_supersport_125_my26")) {
                                                VehicleModel associatedVehicleModel18 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                if (!Intrinsics.areEqual(associatedVehicleModel18 != null ? associatedVehicleModel18.getModelId() : null, "gts_supersport_310_my26")) {
                                                    VehicleModel associatedVehicleModel19 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                    if (!Intrinsics.areEqual(associatedVehicleModel19 != null ? associatedVehicleModel19.getModelId() : null, "gts_125_super_my26")) {
                                                        VehicleModel associatedVehicleModel20 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                        if (!Intrinsics.areEqual(associatedVehicleModel20 != null ? associatedVehicleModel20.getModelId() : null, "gts_310_super_my26")) {
                                                            VehicleModel associatedVehicleModel21 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                            if (!Intrinsics.areEqual(associatedVehicleModel21 != null ? associatedVehicleModel21.getModelId() : null, "gts_e5_plus_125")) {
                                                                VehicleModel associatedVehicleModel22 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                if (Intrinsics.areEqual(associatedVehicleModel22 != null ? associatedVehicleModel22.getModelId() : null, "gts_e5_plus_310")) {
                                                                    str2 = address;
                                                                    Pair pairCreateTwoLineUtf8SafeAddresses$default2 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                                                    String str4 = (String) pairCreateTwoLineUtf8SafeAddresses$default2.component1();
                                                                    str = (String) pairCreateTwoLineUtf8SafeAddresses$default2.component2();
                                                                    if (str.length() > 0) {
                                                                        z2 = true;
                                                                    } else {
                                                                        z2 = false;
                                                                    }
                                                                    byte[] bArrEncodeStringToByteArray5 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                                                    byte[] bArrEncodeStringToByteArray6 = encodeStringToByteArray(str4, 15);
                                                                    bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                                                    bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray6;
                                                                    bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray5;
                                                                } else {
                                                                    VehicleModel associatedVehicleModel23 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                    if (!Intrinsics.areEqual(associatedVehicleModel23 != null ? associatedVehicleModel23.getModelId() : null, VehicleModel.ID_MG_V100)) {
                                                                        VehicleModel associatedVehicleModel24 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                        if (!Intrinsics.areEqual(associatedVehicleModel24 != null ? associatedVehicleModel24.getModelId() : null, VehicleModel.ID_MG_V100_STELVIO)) {
                                                                            VehicleModel associatedVehicleModel25 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                            if (!Intrinsics.areEqual(associatedVehicleModel25 != null ? associatedVehicleModel25.getModelId() : null, VehicleModel.ID_MG_V85_2023)) {
                                                                                Set of = SetsKt.setOf((Object[]) new String[]{"rs_v4", "mp3_navi", "mp3_navi_400"});
                                                                                VehicleModel associatedVehicleModel26 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                if (CollectionsKt.contains(of, associatedVehicleModel26 != null ? associatedVehicleModel26.getModelId() : null)) {
                                                                                    Pair<String, String> pairCreateTwoLineAddresses4 = INSTANCE.createTwoLineAddresses("rs_v4", str2);
                                                                                    String strComponent9 = pairCreateTwoLineAddresses4.component1();
                                                                                    String strComponent10 = pairCreateTwoLineAddresses4.component2();
                                                                                    boolean z6 = strComponent10.length() > 0 ? z : false;
                                                                                    byte[] bArrEncodeStringToByteArray$default6 = encodeStringToByteArray$default(this, StringsKt.take(str2, 36), 0, 2, null);
                                                                                    byte[] bArrEncodeStringToByteArray$default7 = encodeStringToByteArray$default(this, strComponent9, 0, 2, null);
                                                                                    bArrEncodeStringToByteArray$default = encodeStringToByteArray$default(this, strComponent10, 0, 2, null);
                                                                                    bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray$default7;
                                                                                    bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray$default6;
                                                                                    z2 = z6;
                                                                                } else {
                                                                                    bArrEncodeStringToByteArray$default3 = encodeStringToByteArray$default(this, StringsKt.take(str2, 30), 0, 2, null);
                                                                                    byte[] bArrEncodeStringToByteArray$default8 = encodeStringToByteArray$default(this, StringsKt.take("", 18), 0, 2, null);
                                                                                    bArrEncodeStringToByteArray$default = encodeStringToByteArray$default(this, StringsKt.take("", 18), 0, 2, null);
                                                                                    bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray$default8;
                                                                                    z2 = false;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    Pair<String, String> pairCreateTwoLineAddresses5 = INSTANCE.createTwoLineAddresses(VehicleModel.ID_MG_V100, str2);
                                                                    String strComponent11 = pairCreateTwoLineAddresses5.component1();
                                                                    String strComponent12 = pairCreateTwoLineAddresses5.component2();
                                                                    boolean z7 = strComponent12.length() > 0;
                                                                    byte[] bArrEncodeStringToByteArray$default9 = encodeStringToByteArray$default(this, StringsKt.take(str2, 24), 0, 2, null);
                                                                    byte[] bArrEncodeStringToByteArray$default10 = encodeStringToByteArray$default(this, strComponent11, 0, 2, null);
                                                                    bArrEncodeStringToByteArray$default = encodeStringToByteArray$default(this, strComponent12, 0, 2, null);
                                                                    boolean z8 = z7;
                                                                    bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray$default10;
                                                                    bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray$default9;
                                                                    z2 = z8;
                                                                    str2 = address;
                                                                }
                                                            } else {
                                                                str2 = address;
                                                                Pair pairCreateTwoLineUtf8SafeAddresses$default3 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                                                String str5 = (String) pairCreateTwoLineUtf8SafeAddresses$default3.component1();
                                                                str = (String) pairCreateTwoLineUtf8SafeAddresses$default3.component2();
                                                                if (str.length() > 0) {
                                                                    z2 = true;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                byte[] bArrEncodeStringToByteArray7 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                                                byte[] bArrEncodeStringToByteArray8 = encodeStringToByteArray(str5, 15);
                                                                bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                                                bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray8;
                                                                bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray7;
                                                            }
                                                        } else {
                                                            str2 = address;
                                                            Pair pairCreateTwoLineUtf8SafeAddresses$default4 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                                            String str6 = (String) pairCreateTwoLineUtf8SafeAddresses$default4.component1();
                                                            str = (String) pairCreateTwoLineUtf8SafeAddresses$default4.component2();
                                                            if (str.length() > 0) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            byte[] bArrEncodeStringToByteArray9 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                                            byte[] bArrEncodeStringToByteArray10 = encodeStringToByteArray(str6, 15);
                                                            bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                                            bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray10;
                                                            bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray9;
                                                        }
                                                    } else {
                                                        str2 = address;
                                                        Pair pairCreateTwoLineUtf8SafeAddresses$default5 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                                        String str7 = (String) pairCreateTwoLineUtf8SafeAddresses$default5.component1();
                                                        str = (String) pairCreateTwoLineUtf8SafeAddresses$default5.component2();
                                                        if (str.length() > 0) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        byte[] bArrEncodeStringToByteArray11 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                                        byte[] bArrEncodeStringToByteArray12 = encodeStringToByteArray(str7, 15);
                                                        bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                                        bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray12;
                                                        bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray11;
                                                    }
                                                } else {
                                                    str2 = address;
                                                    Pair pairCreateTwoLineUtf8SafeAddresses$default6 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                                    String str8 = (String) pairCreateTwoLineUtf8SafeAddresses$default6.component1();
                                                    str = (String) pairCreateTwoLineUtf8SafeAddresses$default6.component2();
                                                    if (str.length() > 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    byte[] bArrEncodeStringToByteArray13 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                                    byte[] bArrEncodeStringToByteArray14 = encodeStringToByteArray(str8, 15);
                                                    bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                                    bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray14;
                                                    bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray13;
                                                }
                                            } else {
                                                str2 = address;
                                                Pair pairCreateTwoLineUtf8SafeAddresses$default7 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                                String str9 = (String) pairCreateTwoLineUtf8SafeAddresses$default7.component1();
                                                str = (String) pairCreateTwoLineUtf8SafeAddresses$default7.component2();
                                                if (str.length() > 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                byte[] bArrEncodeStringToByteArray15 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                                byte[] bArrEncodeStringToByteArray16 = encodeStringToByteArray(str9, 15);
                                                bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                                bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray16;
                                                bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray15;
                                            }
                                        } else {
                                            str2 = address;
                                            Pair pairCreateTwoLineUtf8SafeAddresses$default8 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                            String str10 = (String) pairCreateTwoLineUtf8SafeAddresses$default8.component1();
                                            str = (String) pairCreateTwoLineUtf8SafeAddresses$default8.component2();
                                            if (str.length() > 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            byte[] bArrEncodeStringToByteArray17 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                            byte[] bArrEncodeStringToByteArray18 = encodeStringToByteArray(str10, 15);
                                            bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                            bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray18;
                                            bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray17;
                                        }
                                    } else {
                                        str2 = address;
                                        Pair pairCreateTwoLineUtf8SafeAddresses$default9 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                        String str11 = (String) pairCreateTwoLineUtf8SafeAddresses$default9.component1();
                                        str = (String) pairCreateTwoLineUtf8SafeAddresses$default9.component2();
                                        if (str.length() > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        byte[] bArrEncodeStringToByteArray19 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                        byte[] bArrEncodeStringToByteArray110 = encodeStringToByteArray(str11, 15);
                                        bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                        bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray110;
                                        bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray19;
                                    }
                                } else {
                                    str2 = address;
                                    Pair pairCreateTwoLineUtf8SafeAddresses$default10 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                    String str12 = (String) pairCreateTwoLineUtf8SafeAddresses$default10.component1();
                                    str = (String) pairCreateTwoLineUtf8SafeAddresses$default10.component2();
                                    if (str.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    byte[] bArrEncodeStringToByteArray111 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                    byte[] bArrEncodeStringToByteArray112 = encodeStringToByteArray(str12, 15);
                                    bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                    bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray112;
                                    bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray111;
                                }
                            } else {
                                str2 = address;
                                Pair pairCreateTwoLineUtf8SafeAddresses$default11 = createTwoLineUtf8SafeAddresses$default(this, "primavera_tft_hella_125", str2, 0, 4, null);
                                String str13 = (String) pairCreateTwoLineUtf8SafeAddresses$default11.component1();
                                str = (String) pairCreateTwoLineUtf8SafeAddresses$default11.component2();
                                if (str.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                byte[] bArrEncodeStringToByteArray113 = encodeStringToByteArray(StringsKt.take(str2, 30), 30);
                                byte[] bArrEncodeStringToByteArray114 = encodeStringToByteArray(str13, 15);
                                bArrEncodeStringToByteArray$default = encodeStringToByteArray(str, 15);
                                bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray114;
                                bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray113;
                            }
                        }
                    }
                    if (this.needsTempFix) {
                        if (Intrinsics.areEqual(str2, this.addressPrevious)) {
                            return;
                        }
                        if (z2) {
                            createAddressPayload(bArrEncodeStringToByteArray$default2, (byte) 0);
                            createAddressPayload(bArrEncodeStringToByteArray$default, (byte) 1);
                            return;
                        } else {
                            createAddressPayload(bArrEncodeStringToByteArray$default3, (byte) 0);
                            createAddressPayload(new byte[32], (byte) 1);
                            return;
                        }
                    }
                    if (this.addressUpdateCounter > 0) {
                        associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (associatedVehicleModel != null || !associatedVehicleModel.hasTwoLines()) {
                            associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (associatedVehicleModel2 != null) {
                                modelId3 = associatedVehicleModel2.getModelId();
                            } else {
                                modelId3 = null;
                            }
                            if (!Intrinsics.areEqual(modelId3, "rsv4_e5_plus")) {
                                associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (associatedVehicleModel3 != null) {
                                    modelId4 = associatedVehicleModel3.getModelId();
                                } else {
                                    modelId4 = null;
                                }
                                if (!Intrinsics.areEqual(modelId4, "tuono_v4")) {
                                    associatedVehicleModel4 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (associatedVehicleModel4 != null) {
                                        modelId5 = associatedVehicleModel4.getModelId();
                                    } else {
                                        modelId5 = null;
                                    }
                                    if (!Intrinsics.areEqual(modelId5, "rsv4_x_works")) {
                                        associatedVehicleModel5 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (associatedVehicleModel5 != null) {
                                            modelId6 = associatedVehicleModel5.getModelId();
                                        } else {
                                            modelId6 = null;
                                        }
                                        if (!Intrinsics.areEqual(modelId6, "rsv4_x_works_adc")) {
                                            associatedVehicleModel6 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                            if (associatedVehicleModel6 != null) {
                                                modelId7 = associatedVehicleModel6.getModelId();
                                            } else {
                                                modelId7 = null;
                                            }
                                            if (!Intrinsics.areEqual(modelId7, "rs660_e5_plus")) {
                                                associatedVehicleModel7 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                if (associatedVehicleModel7 != null) {
                                                    modelId8 = associatedVehicleModel7.getModelId();
                                                } else {
                                                    modelId8 = null;
                                                }
                                                if (Intrinsics.areEqual(modelId8, "tuono660_e5_plus")) {
                                                    this.mDashboardOutputStream.write(4);
                                                    this.mDashboardOutputStream.write(1);
                                                    this.mDashboardOutputStream.write(0);
                                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                    this.mDashboardOutputStream.write(0);
                                                } else {
                                                    this.mDashboardOutputStream.write(4);
                                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                    this.mDashboardOutputStream.write(0);
                                                }
                                            } else {
                                                this.mDashboardOutputStream.write(4);
                                                this.mDashboardOutputStream.write(1);
                                                this.mDashboardOutputStream.write(0);
                                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                this.mDashboardOutputStream.write(0);
                                            }
                                        } else {
                                            this.mDashboardOutputStream.write(4);
                                            this.mDashboardOutputStream.write(1);
                                            this.mDashboardOutputStream.write(0);
                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                            this.mDashboardOutputStream.write(0);
                                        }
                                    } else {
                                        this.mDashboardOutputStream.write(4);
                                        this.mDashboardOutputStream.write(1);
                                        this.mDashboardOutputStream.write(0);
                                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                        this.mDashboardOutputStream.write(0);
                                    }
                                } else {
                                    this.mDashboardOutputStream.write(4);
                                    this.mDashboardOutputStream.write(1);
                                    this.mDashboardOutputStream.write(0);
                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                    this.mDashboardOutputStream.write(0);
                                }
                            } else {
                                this.mDashboardOutputStream.write(4);
                                this.mDashboardOutputStream.write(1);
                                this.mDashboardOutputStream.write(0);
                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                this.mDashboardOutputStream.write(0);
                            }
                        } else if (z2) {
                            this.mDashboardOutputStream.write(4);
                            this.mDashboardOutputStream.write(0);
                            this.mDashboardOutputStream.write(0);
                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default2);
                            this.mDashboardOutputStream.write(0);
                            this.mDashboardOutputStream.write(4);
                            this.mDashboardOutputStream.write(1);
                            this.mDashboardOutputStream.write(0);
                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default);
                            this.mDashboardOutputStream.write(0);
                        } else {
                            VehicleModel associatedVehicleModel27 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (!Intrinsics.areEqual(associatedVehicleModel27 != null ? associatedVehicleModel27.getModelId() : null, "tuareg")) {
                                VehicleModel associatedVehicleModel28 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (!Intrinsics.areEqual(associatedVehicleModel28 != null ? associatedVehicleModel28.getModelId() : null, VehicleModel.ID_MG_V100)) {
                                    VehicleModel associatedVehicleModel29 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (!Intrinsics.areEqual(associatedVehicleModel29 != null ? associatedVehicleModel29.getModelId() : null, "rs_440")) {
                                        VehicleModel associatedVehicleModel30 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (!Intrinsics.areEqual(associatedVehicleModel30 != null ? associatedVehicleModel30.getModelId() : null, "gtx")) {
                                            VehicleModel associatedVehicleModel31 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                            if (!Intrinsics.areEqual(associatedVehicleModel31 != null ? associatedVehicleModel31.getModelId() : null, VehicleModel.ID_MG_V100_STELVIO)) {
                                                VehicleModel associatedVehicleModel32 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                if (!Intrinsics.areEqual(associatedVehicleModel32 != null ? associatedVehicleModel32.getModelId() : null, VehicleModel.ID_MG_V85_2023)) {
                                                    VehicleModel associatedVehicleModel33 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                    if (associatedVehicleModel33 == null || (modelId10 = associatedVehicleModel33.getModelId()) == null) {
                                                        i = 2;
                                                    } else {
                                                        i = 2;
                                                        if (StringsKt.contains$default((CharSequence) modelId10, charSequence, false, 2, (Object) null)) {
                                                        }
                                                        this.mDashboardOutputStream.write(4);
                                                        this.mDashboardOutputStream.write(0);
                                                        this.mDashboardOutputStream.write(0);
                                                        if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                            this.mDashboardOutputStream.write(new byte[32]);
                                                        } else {
                                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                        }
                                                        this.mDashboardOutputStream.write(0);
                                                        this.mDashboardOutputStream.write(4);
                                                        this.mDashboardOutputStream.write(1);
                                                        this.mDashboardOutputStream.write(0);
                                                        this.mDashboardOutputStream.write(new byte[32]);
                                                        this.mDashboardOutputStream.write(0);
                                                    }
                                                    VehicleModel associatedVehicleModel34 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                    if (!Intrinsics.areEqual(associatedVehicleModel34 != null ? associatedVehicleModel34.getModelId() : null, "gts_supertech_310")) {
                                                        VehicleModel associatedVehicleModel35 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                        if (!Intrinsics.areEqual(associatedVehicleModel35 != null ? associatedVehicleModel35.getModelId() : null, "gts_supertech_310_my26")) {
                                                            VehicleModel associatedVehicleModel36 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                            if (!Intrinsics.areEqual(associatedVehicleModel36 != null ? associatedVehicleModel36.getModelId() : null, "gts_supertech_primavera_125")) {
                                                                VehicleModel associatedVehicleModel37 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                if (!Intrinsics.areEqual(associatedVehicleModel37 != null ? associatedVehicleModel37.getModelId() : null, "gts_supertech_primavera_125_my26")) {
                                                                    VehicleModel associatedVehicleModel38 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                    if (!Intrinsics.areEqual(associatedVehicleModel38 != null ? associatedVehicleModel38.getModelId() : null, "gts_supersport_125_my26")) {
                                                                        VehicleModel associatedVehicleModel39 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                        if (!Intrinsics.areEqual(associatedVehicleModel39 != null ? associatedVehicleModel39.getModelId() : null, "gts_supersport_310_my26")) {
                                                                            VehicleModel associatedVehicleModel40 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                            if (!Intrinsics.areEqual(associatedVehicleModel40 != null ? associatedVehicleModel40.getModelId() : null, "gts_125_super_my26")) {
                                                                                VehicleModel associatedVehicleModel41 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                if (!Intrinsics.areEqual(associatedVehicleModel41 != null ? associatedVehicleModel41.getModelId() : null, "gts_310_super_my26")) {
                                                                                    VehicleModel associatedVehicleModel42 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                    if (!Intrinsics.areEqual(associatedVehicleModel42 != null ? associatedVehicleModel42.getModelId() : null, "gts_e5_plus_125")) {
                                                                                        VehicleModel associatedVehicleModel43 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                        if (Intrinsics.areEqual(associatedVehicleModel43 != null ? associatedVehicleModel43.getModelId() : null, "gts_e5_plus_310")) {
                                                                                            this.mDashboardOutputStream.write(4);
                                                                                            this.mDashboardOutputStream.write(0);
                                                                                            this.mDashboardOutputStream.write(0);
                                                                                            if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                                                this.mDashboardOutputStream.write(new byte[32]);
                                                                                            } else {
                                                                                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                                            }
                                                                                            this.mDashboardOutputStream.write(0);
                                                                                            this.mDashboardOutputStream.write(4);
                                                                                            this.mDashboardOutputStream.write(1);
                                                                                            this.mDashboardOutputStream.write(0);
                                                                                            this.mDashboardOutputStream.write(new byte[32]);
                                                                                            this.mDashboardOutputStream.write(0);
                                                                                        } else {
                                                                                            VehicleModel associatedVehicleModel44 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                            if (associatedVehicleModel44 != null && (modelId9 = associatedVehicleModel44.getModelId()) != null && StringsKt.contains$default((CharSequence) modelId9, (CharSequence) "primavera_2026", false, i, (Object) null)) {
                                                                                                this.mDashboardOutputStream.write(4);
                                                                                                this.mDashboardOutputStream.write(0);
                                                                                                this.mDashboardOutputStream.write(0);
                                                                                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                                                this.mDashboardOutputStream.write(0);
                                                                                                this.mDashboardOutputStream.write(4);
                                                                                                this.mDashboardOutputStream.write(1);
                                                                                                this.mDashboardOutputStream.write(0);
                                                                                                this.mDashboardOutputStream.write(32);
                                                                                                this.mDashboardOutputStream.write(0);
                                                                                            } else {
                                                                                                this.mDashboardOutputStream.write(4);
                                                                                                this.mDashboardOutputStream.write(i);
                                                                                                this.mDashboardOutputStream.write(0);
                                                                                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                                                this.mDashboardOutputStream.write(0);
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        this.mDashboardOutputStream.write(4);
                                                                                        this.mDashboardOutputStream.write(0);
                                                                                        this.mDashboardOutputStream.write(0);
                                                                                        if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                                            this.mDashboardOutputStream.write(new byte[32]);
                                                                                        } else {
                                                                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                                        }
                                                                                        this.mDashboardOutputStream.write(0);
                                                                                        this.mDashboardOutputStream.write(4);
                                                                                        this.mDashboardOutputStream.write(1);
                                                                                        this.mDashboardOutputStream.write(0);
                                                                                        this.mDashboardOutputStream.write(new byte[32]);
                                                                                        this.mDashboardOutputStream.write(0);
                                                                                    }
                                                                                } else {
                                                                                    this.mDashboardOutputStream.write(4);
                                                                                    this.mDashboardOutputStream.write(0);
                                                                                    this.mDashboardOutputStream.write(0);
                                                                                    if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                                        this.mDashboardOutputStream.write(new byte[32]);
                                                                                    } else {
                                                                                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                                    }
                                                                                    this.mDashboardOutputStream.write(0);
                                                                                    this.mDashboardOutputStream.write(4);
                                                                                    this.mDashboardOutputStream.write(1);
                                                                                    this.mDashboardOutputStream.write(0);
                                                                                    this.mDashboardOutputStream.write(new byte[32]);
                                                                                    this.mDashboardOutputStream.write(0);
                                                                                }
                                                                            } else {
                                                                                this.mDashboardOutputStream.write(4);
                                                                                this.mDashboardOutputStream.write(0);
                                                                                this.mDashboardOutputStream.write(0);
                                                                                if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                                    this.mDashboardOutputStream.write(new byte[32]);
                                                                                } else {
                                                                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                                }
                                                                                this.mDashboardOutputStream.write(0);
                                                                                this.mDashboardOutputStream.write(4);
                                                                                this.mDashboardOutputStream.write(1);
                                                                                this.mDashboardOutputStream.write(0);
                                                                                this.mDashboardOutputStream.write(new byte[32]);
                                                                                this.mDashboardOutputStream.write(0);
                                                                            }
                                                                        } else {
                                                                            this.mDashboardOutputStream.write(4);
                                                                            this.mDashboardOutputStream.write(0);
                                                                            this.mDashboardOutputStream.write(0);
                                                                            if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                                this.mDashboardOutputStream.write(new byte[32]);
                                                                            } else {
                                                                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                            }
                                                                            this.mDashboardOutputStream.write(0);
                                                                            this.mDashboardOutputStream.write(4);
                                                                            this.mDashboardOutputStream.write(1);
                                                                            this.mDashboardOutputStream.write(0);
                                                                            this.mDashboardOutputStream.write(new byte[32]);
                                                                            this.mDashboardOutputStream.write(0);
                                                                        }
                                                                    } else {
                                                                        this.mDashboardOutputStream.write(4);
                                                                        this.mDashboardOutputStream.write(0);
                                                                        this.mDashboardOutputStream.write(0);
                                                                        if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                            this.mDashboardOutputStream.write(new byte[32]);
                                                                        } else {
                                                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                        }
                                                                        this.mDashboardOutputStream.write(0);
                                                                        this.mDashboardOutputStream.write(4);
                                                                        this.mDashboardOutputStream.write(1);
                                                                        this.mDashboardOutputStream.write(0);
                                                                        this.mDashboardOutputStream.write(new byte[32]);
                                                                        this.mDashboardOutputStream.write(0);
                                                                    }
                                                                } else {
                                                                    this.mDashboardOutputStream.write(4);
                                                                    this.mDashboardOutputStream.write(0);
                                                                    this.mDashboardOutputStream.write(0);
                                                                    if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                        this.mDashboardOutputStream.write(new byte[32]);
                                                                    } else {
                                                                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                    }
                                                                    this.mDashboardOutputStream.write(0);
                                                                    this.mDashboardOutputStream.write(4);
                                                                    this.mDashboardOutputStream.write(1);
                                                                    this.mDashboardOutputStream.write(0);
                                                                    this.mDashboardOutputStream.write(new byte[32]);
                                                                    this.mDashboardOutputStream.write(0);
                                                                }
                                                            } else {
                                                                this.mDashboardOutputStream.write(4);
                                                                this.mDashboardOutputStream.write(0);
                                                                this.mDashboardOutputStream.write(0);
                                                                if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                    this.mDashboardOutputStream.write(new byte[32]);
                                                                } else {
                                                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                                }
                                                                this.mDashboardOutputStream.write(0);
                                                                this.mDashboardOutputStream.write(4);
                                                                this.mDashboardOutputStream.write(1);
                                                                this.mDashboardOutputStream.write(0);
                                                                this.mDashboardOutputStream.write(new byte[32]);
                                                                this.mDashboardOutputStream.write(0);
                                                            }
                                                        } else {
                                                            this.mDashboardOutputStream.write(4);
                                                            this.mDashboardOutputStream.write(0);
                                                            this.mDashboardOutputStream.write(0);
                                                            if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                                this.mDashboardOutputStream.write(new byte[32]);
                                                            } else {
                                                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                            }
                                                            this.mDashboardOutputStream.write(0);
                                                            this.mDashboardOutputStream.write(4);
                                                            this.mDashboardOutputStream.write(1);
                                                            this.mDashboardOutputStream.write(0);
                                                            this.mDashboardOutputStream.write(new byte[32]);
                                                            this.mDashboardOutputStream.write(0);
                                                        }
                                                    } else {
                                                        this.mDashboardOutputStream.write(4);
                                                        this.mDashboardOutputStream.write(0);
                                                        this.mDashboardOutputStream.write(0);
                                                        if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                            this.mDashboardOutputStream.write(new byte[32]);
                                                        } else {
                                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                        }
                                                        this.mDashboardOutputStream.write(0);
                                                        this.mDashboardOutputStream.write(4);
                                                        this.mDashboardOutputStream.write(1);
                                                        this.mDashboardOutputStream.write(0);
                                                        this.mDashboardOutputStream.write(new byte[32]);
                                                        this.mDashboardOutputStream.write(0);
                                                    }
                                                } else {
                                                    this.mDashboardOutputStream.write(4);
                                                    this.mDashboardOutputStream.write(0);
                                                    this.mDashboardOutputStream.write(0);
                                                    if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                        this.mDashboardOutputStream.write(new byte[32]);
                                                    } else {
                                                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                    }
                                                    this.mDashboardOutputStream.write(0);
                                                    this.mDashboardOutputStream.write(4);
                                                    this.mDashboardOutputStream.write(1);
                                                    this.mDashboardOutputStream.write(0);
                                                    this.mDashboardOutputStream.write(new byte[32]);
                                                    this.mDashboardOutputStream.write(0);
                                                }
                                            } else {
                                                this.mDashboardOutputStream.write(4);
                                                this.mDashboardOutputStream.write(0);
                                                this.mDashboardOutputStream.write(0);
                                                if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                    this.mDashboardOutputStream.write(new byte[32]);
                                                } else {
                                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                                }
                                                this.mDashboardOutputStream.write(0);
                                                this.mDashboardOutputStream.write(4);
                                                this.mDashboardOutputStream.write(1);
                                                this.mDashboardOutputStream.write(0);
                                                this.mDashboardOutputStream.write(new byte[32]);
                                                this.mDashboardOutputStream.write(0);
                                            }
                                        } else {
                                            this.mDashboardOutputStream.write(4);
                                            this.mDashboardOutputStream.write(0);
                                            this.mDashboardOutputStream.write(0);
                                            if (bArrEncodeStringToByteArray$default3.length == 0) {
                                                this.mDashboardOutputStream.write(new byte[32]);
                                            } else {
                                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                            }
                                            this.mDashboardOutputStream.write(0);
                                            this.mDashboardOutputStream.write(4);
                                            this.mDashboardOutputStream.write(1);
                                            this.mDashboardOutputStream.write(0);
                                            this.mDashboardOutputStream.write(new byte[32]);
                                            this.mDashboardOutputStream.write(0);
                                        }
                                    } else {
                                        this.mDashboardOutputStream.write(4);
                                        this.mDashboardOutputStream.write(0);
                                        this.mDashboardOutputStream.write(0);
                                        if (bArrEncodeStringToByteArray$default3.length == 0) {
                                            this.mDashboardOutputStream.write(new byte[32]);
                                        } else {
                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                        }
                                        this.mDashboardOutputStream.write(0);
                                        this.mDashboardOutputStream.write(4);
                                        this.mDashboardOutputStream.write(1);
                                        this.mDashboardOutputStream.write(0);
                                        this.mDashboardOutputStream.write(new byte[32]);
                                        this.mDashboardOutputStream.write(0);
                                    }
                                } else {
                                    this.mDashboardOutputStream.write(4);
                                    this.mDashboardOutputStream.write(0);
                                    this.mDashboardOutputStream.write(0);
                                    if (bArrEncodeStringToByteArray$default3.length == 0) {
                                        this.mDashboardOutputStream.write(new byte[32]);
                                    } else {
                                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                    }
                                    this.mDashboardOutputStream.write(0);
                                    this.mDashboardOutputStream.write(4);
                                    this.mDashboardOutputStream.write(1);
                                    this.mDashboardOutputStream.write(0);
                                    this.mDashboardOutputStream.write(new byte[32]);
                                    this.mDashboardOutputStream.write(0);
                                }
                            } else {
                                this.mDashboardOutputStream.write(4);
                                this.mDashboardOutputStream.write(0);
                                this.mDashboardOutputStream.write(0);
                                if (bArrEncodeStringToByteArray$default3.length == 0) {
                                    this.mDashboardOutputStream.write(new byte[32]);
                                } else {
                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                }
                                this.mDashboardOutputStream.write(0);
                                this.mDashboardOutputStream.write(4);
                                this.mDashboardOutputStream.write(1);
                                this.mDashboardOutputStream.write(0);
                                this.mDashboardOutputStream.write(new byte[32]);
                                this.mDashboardOutputStream.write(0);
                            }
                        }
                        this.addressUpdateCounter--;
                    }
                }
                bArrEncodeStringToByteArray$default2 = bArrEncodeStringToByteArray$default5;
                bArrEncodeStringToByteArray$default3 = bArrEncodeStringToByteArray$default4;
            }
            z2 = z3;
            if (this.needsTempFix) {
                if (Intrinsics.areEqual(str2, this.addressPrevious)) {
                    if (z2) {
                        createAddressPayload(bArrEncodeStringToByteArray$default2, (byte) 0);
                        createAddressPayload(bArrEncodeStringToByteArray$default, (byte) 1);
                        return;
                    } else {
                        createAddressPayload(bArrEncodeStringToByteArray$default3, (byte) 0);
                        createAddressPayload(new byte[32], (byte) 1);
                        return;
                    }
                }
                return;
            }
            if (this.addressUpdateCounter > 0) {
                associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (associatedVehicleModel != null) {
                    associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (associatedVehicleModel2 != null) {
                        modelId3 = associatedVehicleModel2.getModelId();
                    } else {
                        modelId3 = null;
                    }
                    if (!Intrinsics.areEqual(modelId3, "rsv4_e5_plus")) {
                        associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (associatedVehicleModel3 != null) {
                            modelId4 = associatedVehicleModel3.getModelId();
                        } else {
                            modelId4 = null;
                        }
                        if (!Intrinsics.areEqual(modelId4, "tuono_v4")) {
                            associatedVehicleModel4 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (associatedVehicleModel4 != null) {
                                modelId5 = associatedVehicleModel4.getModelId();
                            } else {
                                modelId5 = null;
                            }
                            if (!Intrinsics.areEqual(modelId5, "rsv4_x_works")) {
                                associatedVehicleModel5 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (associatedVehicleModel5 != null) {
                                    modelId6 = associatedVehicleModel5.getModelId();
                                } else {
                                    modelId6 = null;
                                }
                                if (!Intrinsics.areEqual(modelId6, "rsv4_x_works_adc")) {
                                    associatedVehicleModel6 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (associatedVehicleModel6 != null) {
                                        modelId7 = associatedVehicleModel6.getModelId();
                                    } else {
                                        modelId7 = null;
                                    }
                                    if (!Intrinsics.areEqual(modelId7, "rs660_e5_plus")) {
                                        associatedVehicleModel7 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (associatedVehicleModel7 != null) {
                                            modelId8 = associatedVehicleModel7.getModelId();
                                        } else {
                                            modelId8 = null;
                                        }
                                        if (Intrinsics.areEqual(modelId8, "tuono660_e5_plus")) {
                                            this.mDashboardOutputStream.write(4);
                                            this.mDashboardOutputStream.write(1);
                                            this.mDashboardOutputStream.write(0);
                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                            this.mDashboardOutputStream.write(0);
                                        } else {
                                            this.mDashboardOutputStream.write(4);
                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                            this.mDashboardOutputStream.write(0);
                                        }
                                    } else {
                                        this.mDashboardOutputStream.write(4);
                                        this.mDashboardOutputStream.write(1);
                                        this.mDashboardOutputStream.write(0);
                                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                        this.mDashboardOutputStream.write(0);
                                    }
                                } else {
                                    this.mDashboardOutputStream.write(4);
                                    this.mDashboardOutputStream.write(1);
                                    this.mDashboardOutputStream.write(0);
                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                    this.mDashboardOutputStream.write(0);
                                }
                            } else {
                                this.mDashboardOutputStream.write(4);
                                this.mDashboardOutputStream.write(1);
                                this.mDashboardOutputStream.write(0);
                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                this.mDashboardOutputStream.write(0);
                            }
                        } else {
                            this.mDashboardOutputStream.write(4);
                            this.mDashboardOutputStream.write(1);
                            this.mDashboardOutputStream.write(0);
                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                            this.mDashboardOutputStream.write(0);
                        }
                    } else {
                        this.mDashboardOutputStream.write(4);
                        this.mDashboardOutputStream.write(1);
                        this.mDashboardOutputStream.write(0);
                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                        this.mDashboardOutputStream.write(0);
                    }
                } else {
                    associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (associatedVehicleModel2 != null) {
                        modelId3 = associatedVehicleModel2.getModelId();
                    } else {
                        modelId3 = null;
                    }
                    if (!Intrinsics.areEqual(modelId3, "rsv4_e5_plus")) {
                        associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (associatedVehicleModel3 != null) {
                            modelId4 = associatedVehicleModel3.getModelId();
                        } else {
                            modelId4 = null;
                        }
                        if (!Intrinsics.areEqual(modelId4, "tuono_v4")) {
                            associatedVehicleModel4 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (associatedVehicleModel4 != null) {
                                modelId5 = associatedVehicleModel4.getModelId();
                            } else {
                                modelId5 = null;
                            }
                            if (!Intrinsics.areEqual(modelId5, "rsv4_x_works")) {
                                associatedVehicleModel5 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (associatedVehicleModel5 != null) {
                                    modelId6 = associatedVehicleModel5.getModelId();
                                } else {
                                    modelId6 = null;
                                }
                                if (!Intrinsics.areEqual(modelId6, "rsv4_x_works_adc")) {
                                    associatedVehicleModel6 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (associatedVehicleModel6 != null) {
                                        modelId7 = associatedVehicleModel6.getModelId();
                                    } else {
                                        modelId7 = null;
                                    }
                                    if (!Intrinsics.areEqual(modelId7, "rs660_e5_plus")) {
                                        associatedVehicleModel7 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (associatedVehicleModel7 != null) {
                                            modelId8 = associatedVehicleModel7.getModelId();
                                        } else {
                                            modelId8 = null;
                                        }
                                        if (Intrinsics.areEqual(modelId8, "tuono660_e5_plus")) {
                                            this.mDashboardOutputStream.write(4);
                                            this.mDashboardOutputStream.write(1);
                                            this.mDashboardOutputStream.write(0);
                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                            this.mDashboardOutputStream.write(0);
                                        } else {
                                            this.mDashboardOutputStream.write(4);
                                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                            this.mDashboardOutputStream.write(0);
                                        }
                                    } else {
                                        this.mDashboardOutputStream.write(4);
                                        this.mDashboardOutputStream.write(1);
                                        this.mDashboardOutputStream.write(0);
                                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                        this.mDashboardOutputStream.write(0);
                                    }
                                } else {
                                    this.mDashboardOutputStream.write(4);
                                    this.mDashboardOutputStream.write(1);
                                    this.mDashboardOutputStream.write(0);
                                    this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                    this.mDashboardOutputStream.write(0);
                                }
                            } else {
                                this.mDashboardOutputStream.write(4);
                                this.mDashboardOutputStream.write(1);
                                this.mDashboardOutputStream.write(0);
                                this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                                this.mDashboardOutputStream.write(0);
                            }
                        } else {
                            this.mDashboardOutputStream.write(4);
                            this.mDashboardOutputStream.write(1);
                            this.mDashboardOutputStream.write(0);
                            this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                            this.mDashboardOutputStream.write(0);
                        }
                    } else {
                        this.mDashboardOutputStream.write(4);
                        this.mDashboardOutputStream.write(1);
                        this.mDashboardOutputStream.write(0);
                        this.mDashboardOutputStream.write(bArrEncodeStringToByteArray$default3);
                        this.mDashboardOutputStream.write(0);
                    }
                }
                this.addressUpdateCounter--;
            }
        } catch (Exception e) {
            Log.e(TAG, "Error writing Address info: " + e.getMessage());
        }
    }

    private final Pair<String, String> handlePrimaveraTwoLineDashboardAddress(String address) {
        if (this.enum_page_running == 0 && StringsKt.contains$default((CharSequence) address, (CharSequence) "|", false, 2, (Object) null)) {
            Pair<String, String> pairHandlePipeDelimitedAddress = handlePipeDelimitedAddress(address);
            return new Pair<>(pairHandlePipeDelimitedAddress.component1(), pairHandlePipeDelimitedAddress.component2());
        }
        Pair<String, String> pairHandleRegularAddress = handleRegularAddress(StringsKt.replace$default(address, "|", "", false, 4, (Object) null));
        return new Pair<>(pairHandleRegularAddress.component1(), pairHandleRegularAddress.component2());
    }

    private final Pair<String, String> handlePipeDelimitedAddress(String address) {
        String str;
        List listSplit$default = StringsKt.split$default((CharSequence) address, new String[]{"|"}, false, 2, 2, (Object) null);
        int size = listSplit$default.size();
        if (size == 1) {
            str = (String) listSplit$default.get(0);
            address = " ";
        } else if (size == 2) {
            address = ((CharSequence) listSplit$default.get(0)).length() == 0 ? " " : (String) listSplit$default.get(0);
            str = (String) listSplit$default.get(1);
        } else {
            str = "";
        }
        return new Pair<>(address, str);
    }

    private final Pair<String, String> handleRegularAddress(String address) {
        Pair<String, String> pairCreateTwoLineAddresses = INSTANCE.createTwoLineAddresses("primavera_2026_50", address);
        String strComponent1 = pairCreateTwoLineAddresses.component1();
        String strComponent2 = pairCreateTwoLineAddresses.component2();
        if (strComponent2.length() > 0) {
            return new Pair<>(strComponent1, strComponent2);
        }
        return new Pair<>(address, "");
    }

    private final void writeStartNavigationInfo() {
        this.mDashboardOutputStream.write(6);
        this.mDashboardOutputStream.write(4);
        this.mDashboardOutputStream.write(0);
    }

    private final void writeStopNavigationInfo() {
        this.mDashboardOutputStream.write(6);
        this.mDashboardOutputStream.write(3);
        this.mDashboardOutputStream.write(0);
    }

    private final void writeIconIndexInfo(int iconIndex) {
        this.mDashboardOutputStream.write(5);
        this.mDashboardOutputStream.write(0);
        this.mDashboardOutputStream.write((byte) iconIndex);
        this.mDashboardOutputStream.write(0);
    }

    private final void writePopupNavigationInfo(String line1Message, String line2Message) {
        this.mDashboardOutputStream.write(-62);
        this.mDashboardOutputStream.write(1);
        this.mDashboardOutputStream.write((byte) getNavigatorInfoPopupBackgroundCode());
        this.mDashboardOutputStream.write(encodeStringToByteArray$default(this, line1Message, 0, 2, null));
        this.mDashboardOutputStream.write(59);
        this.mDashboardOutputStream.write(encodeStringToByteArray$default(this, line2Message, 0, 2, null));
        this.mDashboardOutputStream.write(0);
    }

    private final void writePopupNavigationInfoNavi(String line1Message, String line2Message) {
        this.mDashboardOutputStream.write(-62);
        this.mDashboardOutputStream.write(1);
        this.mDashboardOutputStream.write((byte) getNavigatorInfoPopupBackgroundCode());
        this.mDashboardOutputStream.write(encodeStringToByteArray$default(this, line1Message, 0, 2, null));
        this.mDashboardOutputStream.write(59);
        this.mDashboardOutputStream.write(encodeStringToByteArray$default(this, line2Message, 0, 2, null));
        this.mDashboardOutputStream.write(0);
        int i = this.repetitionInfo + 1;
        this.repetitionInfo = i;
        if (i >= 9) {
            this.PageChangedFlag = false;
            this.repetitionInfo = 0;
        }
    }

    public final void sendStopNavigationInfo() {
        if (getHasUI()) {
            return;
        }
        writeStopNavigationInfo();
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            byte[] byteArray = this.mDashboardOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            dashboardConnector.setPMP2CustomMessage(byteArray);
        }
    }

    public static /* synthetic */ void synchronizeClockFromData$default(BaseVehicleData baseVehicleData, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: synchronizeClockFromData");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        baseVehicleData.synchronizeClockFromData(z);
    }

    public final void synchronizeClockFromData(boolean sendOnce) {
        if (sendOnce) {
            int i = this.clockSyncCounter;
            if (i == 0) {
                DataManager.INSTANCE.setClockSyncComplete(false);
                this.cal.setTimeInMillis(System.currentTimeMillis());
                sendClockSyncMessage(this.cal.get(11), this.cal.get(12));
            } else if (i == 5) {
                sendClockStopSyncMessage();
                DataManager.INSTANCE.setClockSyncComplete(true);
            }
            int i2 = this.clockSyncCounter;
            if (i2 < 5) {
                this.clockSyncCounter = i2 + 1;
                return;
            }
            return;
        }
        if (this.clockSyncCounter < 8) {
            this.cal.setTimeInMillis(System.currentTimeMillis());
            int i3 = this.cal.get(11);
            int i4 = this.cal.get(12);
            int i5 = this.clockSyncCounter;
            if (i5 > 3) {
                this.clockSyncCounter = i5 + 1;
                sendClockStopSyncMessage();
            } else {
                sendClockSyncMessage(i3, i4);
                this.clockSyncCounter++;
            }
        }
    }

    private final void sendClockSyncMessage(int hour, int minutes) {
        Timber.INSTANCE.d("SENDING CLOCK SYNC", new Object[0]);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(((minutes << 1) + 1) & 255);
        byteArrayOutputStream.write((byte) hour);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            dashboardConnector.setPMP2CustomCanMessage(1536, 8, byteArray);
        }
    }

    private final void sendClockStopSyncMessage() {
        Timber.INSTANCE.d("SENDING CLOCK SYNC STOP", new Object[0]);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            dashboardConnector.setPMP2CustomCanMessage(1536, 8, byteArray);
        }
    }

    /* JADX INFO: compiled from: BaseVehicleData.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/data/vehicle/BaseVehicleData$DashboardCommandData;", "", "<init>", "()V", InAppMessagePage.PAGE_INDEX, "", "getPageIndex", "()I", "setPageIndex", "(I)V", "enumPageIdle", "getEnumPageIdle", "setEnumPageIdle", "enumPageRunning", "getEnumPageRunning", "setEnumPageRunning", "enumPageGasStation", "getEnumPageGasStation", "setEnumPageGasStation", "maxEnumPageIdle", "getMaxEnumPageIdle", "setMaxEnumPageIdle", "maxEnumPageRunning", "getMaxEnumPageRunning", "setMaxEnumPageRunning", "maxPageGasStation", "getMaxPageGasStation", "setMaxPageGasStation", "iconIndex", "getIconIndex", "setIconIndex", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DashboardCommandData {
        private int enumPageGasStation;
        private int enumPageIdle;
        private int enumPageRunning;
        private int maxEnumPageIdle;
        private int pageIndex;
        private int maxEnumPageRunning = 1;
        private int maxPageGasStation = 10;
        private int iconIndex = 2;

        public final int getPageIndex() {
            return this.pageIndex;
        }

        public final void setPageIndex(int i) {
            this.pageIndex = i;
        }

        public final int getEnumPageIdle() {
            return this.enumPageIdle;
        }

        public final void setEnumPageIdle(int i) {
            this.enumPageIdle = i;
        }

        public final int getEnumPageRunning() {
            return this.enumPageRunning;
        }

        public final void setEnumPageRunning(int i) {
            this.enumPageRunning = i;
        }

        public final int getEnumPageGasStation() {
            return this.enumPageGasStation;
        }

        public final void setEnumPageGasStation(int i) {
            this.enumPageGasStation = i;
        }

        public final int getMaxEnumPageIdle() {
            return this.maxEnumPageIdle;
        }

        public final void setMaxEnumPageIdle(int i) {
            this.maxEnumPageIdle = i;
        }

        public final int getMaxEnumPageRunning() {
            return this.maxEnumPageRunning;
        }

        public final void setMaxEnumPageRunning(int i) {
            this.maxEnumPageRunning = i;
        }

        public final int getMaxPageGasStation() {
            return this.maxPageGasStation;
        }

        public final void setMaxPageGasStation(int i) {
            this.maxPageGasStation = i;
        }

        public final int getIconIndex() {
            return this.iconIndex;
        }

        public final void setIconIndex(int i) {
            this.iconIndex = i;
        }
    }

    public final void setDashBoardCommandData(DashboardCommandData dashboardCommandData) {
        Intrinsics.checkNotNullParameter(dashboardCommandData, "dashboardCommandData");
        this.page_index = dashboardCommandData.getPageIndex();
        this.enum_page_idle = dashboardCommandData.getEnumPageIdle();
        this.enum_page_running = dashboardCommandData.getEnumPageRunning();
        this.enum_page_gas_station = dashboardCommandData.getEnumPageGasStation();
        this.max_enum_page_idle = dashboardCommandData.getMaxEnumPageIdle();
        this.max_enum_page_running = dashboardCommandData.getMaxEnumPageRunning();
        this.max_page_gas_station = dashboardCommandData.getMaxPageGasStation();
        this.icon_index = dashboardCommandData.getIconIndex();
    }

    public final DashboardCommandData getDashBoardCommandData() {
        DashboardCommandData dashboardCommandData = new DashboardCommandData();
        dashboardCommandData.setPageIndex(this.page_index);
        dashboardCommandData.setEnumPageIdle(this.enum_page_idle);
        dashboardCommandData.setEnumPageRunning(this.enum_page_running);
        dashboardCommandData.setMaxEnumPageIdle(this.max_enum_page_idle);
        dashboardCommandData.setMaxEnumPageRunning(this.max_enum_page_running);
        dashboardCommandData.setIconIndex(this.icon_index);
        return dashboardCommandData;
    }

    protected final void commandUp() {
        Timber.INSTANCE.d("[GS] commandUp " + this.max_enum_page_running, new Object[0]);
        int i = this.page_index;
        if (i == 1) {
            Timber.INSTANCE.d("[GS] On running page, currently enum_page_running=" + this.enum_page_running, new Object[0]);
            int i2 = this.enum_page_running + (-1);
            this.enum_page_running = i2;
            if (i2 < 0) {
                this.enum_page_running = this.max_enum_page_running;
            }
            Timber.INSTANCE.d("[GS] Now enum_page_running " + this.enum_page_running, new Object[0]);
            return;
        }
        if (i == 0) {
            int i3 = this.max_enum_page_idle;
            if (i3 == 0) {
                return;
            }
            int i4 = this.enum_page_idle - 1;
            this.enum_page_idle = i4;
            if (i4 < 0) {
                this.enum_page_idle = i3;
                return;
            }
            return;
        }
        Timber.INSTANCE.d("[GS] On gas station page, currently enum_page_gas_station=" + this.enum_page_gas_station, new Object[0]);
        int i5 = this.enum_page_gas_station + (-1);
        this.enum_page_gas_station = i5;
        if (i5 < 0) {
            this.enum_page_gas_station = this.max_page_gas_station;
        }
        Timber.INSTANCE.d("[GS] Now enum_page_gas_station " + this.enum_page_gas_station, new Object[0]);
    }

    protected final void commandDown() {
        Timber.INSTANCE.d("[GS] commandDown " + this.max_enum_page_running + "\"", new Object[0]);
        int i = this.page_index;
        if (i == 0) {
            int i2 = this.max_enum_page_idle;
            if (i2 == 0) {
                return;
            }
            int i3 = this.enum_page_idle + 1;
            this.enum_page_idle = i3;
            if (i3 > i2) {
                this.enum_page_idle = 0;
                return;
            }
            return;
        }
        if (i == 1) {
            Timber.INSTANCE.d("[GS] On running page, currently enum_page_running=" + this.enum_page_running, new Object[0]);
            int i4 = this.enum_page_running + 1;
            this.enum_page_running = i4;
            if (i4 > this.max_enum_page_running) {
                this.enum_page_running = 0;
            }
            Timber.INSTANCE.d("[GS] Now enum_page_running " + this.enum_page_running, new Object[0]);
            return;
        }
        Timber.INSTANCE.d("[GS] On gas station page, currently enum_page_gas_station=" + this.enum_page_gas_station, new Object[0]);
        int i5 = this.enum_page_gas_station + 1;
        this.enum_page_gas_station = i5;
        if (i5 > this.max_page_gas_station) {
            this.enum_page_gas_station = 0;
        }
        Timber.INSTANCE.d("[GS] Now enum_page_gas_station " + this.enum_page_gas_station, new Object[0]);
    }

    protected final void activePage(int index) {
        this.NaviPageActive = index == 7;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    protected final void pageChanged() {
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (!Intrinsics.areEqual(associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null, "gts_300_supertech_hella")) {
            VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (Intrinsics.areEqual(associatedVehicleModel2 != null ? associatedVehicleModel2.getModelId() : null, "gts_125_supertech_hella")) {
                if (this.NaviPageActive) {
                    this.PageChangedFlag = true;
                }
            }
        } else if (this.NaviPageActive) {
            this.PageChangedFlag = true;
        }
        this.repetitionInfo = 0;
    }

    protected final void commandCenter() {
        VehicleModel associatedVehicleModel;
        String modelId;
        Timber.INSTANCE.d("commandCenter " + this.max_enum_page_running, new Object[0]);
        int i = this.page_index;
        if (i == 0) {
            if (this.max_enum_page_idle == 0) {
                return;
            }
            int i2 = this.enum_page_idle;
            if (i2 == 0) {
                actionNavigateToLastDestination();
                return;
            } else {
                actionNavigateToDestinationAtIndex(i2 - 1);
                return;
            }
        }
        if (i == 1) {
            Timber.INSTANCE.d("Pressed center on running page", new Object[0]);
            VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (!Intrinsics.areEqual(associatedVehicleModel2 != null ? associatedVehicleModel2.getModelId() : null, "tuareg")) {
                VehicleModel associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (!Intrinsics.areEqual(associatedVehicleModel3 != null ? associatedVehicleModel3.getModelId() : null, VehicleModel.ID_MG_V100)) {
                    VehicleModel associatedVehicleModel4 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (!Intrinsics.areEqual(associatedVehicleModel4 != null ? associatedVehicleModel4.getModelId() : null, "rs_440")) {
                        VehicleModel associatedVehicleModel5 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (!Intrinsics.areEqual(associatedVehicleModel5 != null ? associatedVehicleModel5.getModelId() : null, "gtx")) {
                            VehicleModel associatedVehicleModel6 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (!Intrinsics.areEqual(associatedVehicleModel6 != null ? associatedVehicleModel6.getModelId() : null, VehicleModel.ID_MG_V100_STELVIO)) {
                                VehicleModel associatedVehicleModel7 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (!Intrinsics.areEqual(associatedVehicleModel7 != null ? associatedVehicleModel7.getModelId() : null, "rsv4_e5_plus")) {
                                    VehicleModel associatedVehicleModel8 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (!Intrinsics.areEqual(associatedVehicleModel8 != null ? associatedVehicleModel8.getModelId() : null, "tuono_v4")) {
                                        VehicleModel associatedVehicleModel9 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (!Intrinsics.areEqual(associatedVehicleModel9 != null ? associatedVehicleModel9.getModelId() : null, "rsv4_x_works")) {
                                            VehicleModel associatedVehicleModel10 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                            if (!Intrinsics.areEqual(associatedVehicleModel10 != null ? associatedVehicleModel10.getModelId() : null, "rsv4_x_works_adc")) {
                                                VehicleModel associatedVehicleModel11 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                if (!Intrinsics.areEqual(associatedVehicleModel11 != null ? associatedVehicleModel11.getModelId() : null, "rs660_e5_plus")) {
                                                    VehicleModel associatedVehicleModel12 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                    if (!Intrinsics.areEqual(associatedVehicleModel12 != null ? associatedVehicleModel12.getModelId() : null, "tuono660_e5_plus")) {
                                                        VehicleModel associatedVehicleModel13 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                        if (!Intrinsics.areEqual(associatedVehicleModel13 != null ? associatedVehicleModel13.getModelId() : null, VehicleModel.ID_MG_V85_2023) && ((associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) == null || (modelId = associatedVehicleModel.getModelId()) == null || !StringsKt.contains$default((CharSequence) modelId, (CharSequence) "primavera_tft_hella", false, 2, (Object) null))) {
                                                            VehicleModel associatedVehicleModel14 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                            if (!Intrinsics.areEqual(associatedVehicleModel14 != null ? associatedVehicleModel14.getModelId() : null, "gts_supertech_310")) {
                                                                VehicleModel associatedVehicleModel15 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                if (!Intrinsics.areEqual(associatedVehicleModel15 != null ? associatedVehicleModel15.getModelId() : null, "gts_supertech_310_my26")) {
                                                                    VehicleModel associatedVehicleModel16 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                    if (!Intrinsics.areEqual(associatedVehicleModel16 != null ? associatedVehicleModel16.getModelId() : null, "gts_supertech_primavera_125")) {
                                                                        VehicleModel associatedVehicleModel17 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                        if (!Intrinsics.areEqual(associatedVehicleModel17 != null ? associatedVehicleModel17.getModelId() : null, "gts_supertech_primavera_125_my26")) {
                                                                            VehicleModel associatedVehicleModel18 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                            if (!Intrinsics.areEqual(associatedVehicleModel18 != null ? associatedVehicleModel18.getModelId() : null, "gts_supersport_125_my26")) {
                                                                                VehicleModel associatedVehicleModel19 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                if (!Intrinsics.areEqual(associatedVehicleModel19 != null ? associatedVehicleModel19.getModelId() : null, "gts_supersport_310_my26")) {
                                                                                    VehicleModel associatedVehicleModel20 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                    if (!Intrinsics.areEqual(associatedVehicleModel20 != null ? associatedVehicleModel20.getModelId() : null, "gts_125_super_my26")) {
                                                                                        VehicleModel associatedVehicleModel21 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                        if (!Intrinsics.areEqual(associatedVehicleModel21 != null ? associatedVehicleModel21.getModelId() : null, "gts_310_super_my26")) {
                                                                                            VehicleModel associatedVehicleModel22 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                            if (!Intrinsics.areEqual(associatedVehicleModel22 != null ? associatedVehicleModel22.getModelId() : null, "gts_e5_plus_125")) {
                                                                                                VehicleModel associatedVehicleModel23 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                if (!Intrinsics.areEqual(associatedVehicleModel23 != null ? associatedVehicleModel23.getModelId() : null, "gts_e5_plus_310")) {
                                                                                                    VehicleModel associatedVehicleModel24 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                    if (!Intrinsics.areEqual(associatedVehicleModel24 != null ? associatedVehicleModel24.getModelId() : null, "gts_300_supertech_hella")) {
                                                                                                        VehicleModel associatedVehicleModel25 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                        if (!Intrinsics.areEqual(associatedVehicleModel25 != null ? associatedVehicleModel25.getModelId() : null, "gts_125_supertech_hella")) {
                                                                                                            VehicleModel associatedVehicleModel26 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                                                            if (Intrinsics.areEqual(associatedVehicleModel26 != null ? associatedVehicleModel26.getModelId() : null, "primavera_elettrica_tft")) {
                                                                                                                Timber.INSTANCE.d("running_page_action=" + this.running_page_action, new Object[0]);
                                                                                                                Timber.INSTANCE.d("max_enum_page_running=" + this.max_enum_page_running, new Object[0]);
                                                                                                                if (this.running_page_action == RunningPageAction.NO_ACTION) {
                                                                                                                    return;
                                                                                                                }
                                                                                                                if (this.running_page_action == RunningPageAction.STOP_NAV) {
                                                                                                                    actionStopNavigation();
                                                                                                                    return;
                                                                                                                } else {
                                                                                                                    if (this.running_page_action == RunningPageAction.SKIP_WAYPOINT) {
                                                                                                                        actionSkipWaypoint();
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    return;
                                                                                                                }
                                                                                                            }
                                                                                                            int i3 = this.enum_page_running;
                                                                                                            if (i3 == 0) {
                                                                                                                return;
                                                                                                            }
                                                                                                            if (i3 == 2 || (i3 == 1 && this.max_enum_page_running == 1)) {
                                                                                                                actionStopNavigation();
                                                                                                                return;
                                                                                                            } else {
                                                                                                                actionSkipWaypoint();
                                                                                                                return;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    Timber.INSTANCE.d("running_page_action=" + this.running_page_action, new Object[0]);
                                                                                                    Timber.INSTANCE.d("max_enum_page_running=" + this.max_enum_page_running, new Object[0]);
                                                                                                    if (this.running_page_action == RunningPageAction.NO_ACTION) {
                                                                                                        return;
                                                                                                    }
                                                                                                    if (this.running_page_action == RunningPageAction.STOP_NAV) {
                                                                                                        actionStopNavigation();
                                                                                                        return;
                                                                                                    } else if (this.running_page_action == RunningPageAction.SKIP_WAYPOINT) {
                                                                                                        actionSkipWaypoint();
                                                                                                        return;
                                                                                                    } else {
                                                                                                        this.page_index = 2;
                                                                                                        actionSearchForGasStations();
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Timber.INSTANCE.d("Tuareg enum_page_running " + this.enum_page_running, new Object[0]);
            int i4 = this.enum_page_running;
            if (i4 == 0) {
                actionStopNavigation();
                return;
            }
            if (i4 != 1) {
                Timber.INSTANCE.d("Search for gas stations", new Object[0]);
                this.page_index = 2;
                actionSearchForGasStations();
                return;
            } else {
                if (shouldShowGasStation() && this.max_enum_page_running == 1) {
                    Timber.INSTANCE.d("Search for gas stations", new Object[0]);
                    this.page_index = 2;
                    actionSearchForGasStations();
                    return;
                }
                actionSkipWaypoint();
                return;
            }
        }
        Timber.INSTANCE.d("Pressed center on gas station page", new Object[0]);
        if (this.enum_page_gas_station == this.max_page_gas_station) {
            Timber.INSTANCE.d("Hit exit go back to original page", new Object[0]);
            this.page_index = 1;
            return;
        }
        Timber.INSTANCE.d("Navigating to the gas station at index: " + this.enum_page_gas_station, new Object[0]);
        actionNavigateToGasStationAtIndex(this.enum_page_gas_station);
    }

    public final void startStopNavigation() {
        if (PersistentPreferences.INSTANCE.isStartStopNaviEnabled()) {
            if (!NavigatorMap.INSTANCE.getSharedInstance().getNavigationRunningState().isIdle()) {
                actionStopNavigation();
            } else {
                actionNavigateToLastDestination();
            }
        }
    }

    public final void actionStopNavigation() {
        Log.d(TAG, "actionStopNavigation");
        this.mMainHandler.post(new Runnable() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                BaseVehicleData.actionStopNavigation$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void actionStopNavigation$lambda$0() {
        NavigatorMap.INSTANCE.getSharedInstance().stopTurnByTurnNavigation(false);
    }

    public final void actionSkipWaypoint() {
        Log.d(TAG, "actionSkipWaypoint");
        this.mMainHandler.post(new Runnable() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                BaseVehicleData.actionSkipWaypoint$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void actionSkipWaypoint$lambda$0(BaseVehicleData baseVehicleData) {
        baseVehicleData.page_index = 1;
        baseVehicleData.enum_page_running = 0;
        baseVehicleData.enum_page_idle = 0;
        baseVehicleData.enum_page_gas_station = 0;
        NavigatorMap.skipWaypoint$default(NavigatorMap.INSTANCE.getSharedInstance(), PiaggioApplication.INSTANCE.getInstance(), false, 2, null);
    }

    public final void actionNavigateToDestinationAtIndex(final int index) {
        if (NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
            Log.d(TAG, "actionNavigateToDestinationAtIndex " + index);
            this.mMainHandler.post(new Runnable() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    BaseVehicleData.actionNavigateToDestinationAtIndex$lambda$0(index);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void actionNavigateToDestinationAtIndex$lambda$0(int i) {
        if (NavigatorMap.INSTANCE.getSharedInstance().navigateToDestinationAtIndex(i)) {
            return;
        }
        NavigatorActivity.INSTANCE.start(PiaggioApplication.INSTANCE.getInstance(), new OpenMode.FromCurrentLocationToDestinationIndex(i), PositionEstimate.Value.GNSS_QUALITY);
    }

    public final void actionNavigateToLastDestination() {
        if (NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
            this.mMainHandler.post(new Runnable() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    BaseVehicleData.actionNavigateToLastDestination$lambda$0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void actionNavigateToLastDestination$lambda$0() {
        if (NavigatorMap.INSTANCE.getSharedInstance().navigateToLastDestination()) {
            return;
        }
        NavigatorActivity.INSTANCE.start(PiaggioApplication.INSTANCE.getInstance(), OpenMode.FromCurrentLocationToLastDestination.INSTANCE, PositionEstimate.Value.GNSS_QUALITY);
    }

    public final void actionNavigateToGasStationAtIndex(final int index) {
        if (NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
            Log.d(TAG, "actionNavigateToGasStationAtIndex " + index);
            this.mMainHandler.post(new Runnable() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    BaseVehicleData.actionNavigateToGasStationAtIndex$lambda$0(this.f$0, index);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void actionNavigateToGasStationAtIndex$lambda$0(BaseVehicleData baseVehicleData, int i) {
        baseVehicleData.page_index = 1;
        baseVehicleData.enum_page_running = 0;
        baseVehicleData.enum_page_idle = 0;
        baseVehicleData.enum_page_gas_station = 0;
        if (NavigatorMap.INSTANCE.getSharedInstance().navigateToGasStationAtIndex(i)) {
            return;
        }
        NavigatorActivity.INSTANCE.start(PiaggioApplication.INSTANCE.getInstance(), new OpenMode.AddNextStopGasStationAtIndex(i), PositionEstimate.Value.GNSS_QUALITY);
    }

    public final void actionSearchForGasStations() {
        Timber.INSTANCE.d("Search for gas stations", new Object[0]);
        if (NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
            Timber.INSTANCE.d("Search for gas stations nav opened starting search and timer", new Object[0]);
            NavigatorMap.INSTANCE.getSharedInstance().searchAlongRoute(this.utf8Encoding);
            CountDownTimer countDownTimer = new CountDownTimer() { // from class: com.piaggio.bike.data.vehicle.BaseVehicleData.actionSearchForGasStations.1
                {
                    super(5000L, 500L);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long millisUntilFinished) {
                    System.out.println((Object) ("seconds remaining: " + (millisUntilFinished / ((long) 1000))));
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    System.out.println((Object) "done!");
                    BaseVehicleData.this.gasStationTimeout = true;
                }
            };
            this.gasStationTimer = countDownTimer;
            countDownTimer.start();
        }
    }

    public final void onSmartRangeDataFiltering(boolean running, double value) {
        this.suggestedFuelCons = value;
        this.smartRangeDataFiltering = running;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x019d  */
    /* JADX WARN: Code duplicated, block: B:110:0x01af  */
    public final void onNavigationStart() {
        VehicleModel associatedVehicleModel;
        String modelId;
        this.page_index = 1;
        this.enum_page_running = 0;
        this.enum_page_idle = 0;
        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (!Intrinsics.areEqual(associatedVehicleModel2 != null ? associatedVehicleModel2.getModelId() : null, "tuareg")) {
            VehicleModel associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (!Intrinsics.areEqual(associatedVehicleModel3 != null ? associatedVehicleModel3.getModelId() : null, VehicleModel.ID_MG_V100)) {
                VehicleModel associatedVehicleModel4 = DataManager.INSTANCE.getAssociatedVehicleModel();
                if (!Intrinsics.areEqual(associatedVehicleModel4 != null ? associatedVehicleModel4.getModelId() : null, VehicleModel.ID_MG_V100_STELVIO)) {
                    VehicleModel associatedVehicleModel5 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (!Intrinsics.areEqual(associatedVehicleModel5 != null ? associatedVehicleModel5.getModelId() : null, "rs_440")) {
                        VehicleModel associatedVehicleModel6 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (!Intrinsics.areEqual(associatedVehicleModel6 != null ? associatedVehicleModel6.getModelId() : null, "gtx")) {
                            VehicleModel associatedVehicleModel7 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (!Intrinsics.areEqual(associatedVehicleModel7 != null ? associatedVehicleModel7.getModelId() : null, VehicleModel.ID_MG_V85_2023) && ((associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) == null || (modelId = associatedVehicleModel.getModelId()) == null || !StringsKt.contains$default((CharSequence) modelId, (CharSequence) "primavera_tft_hella", false, 2, (Object) null))) {
                                VehicleModel associatedVehicleModel8 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                if (!Intrinsics.areEqual(associatedVehicleModel8 != null ? associatedVehicleModel8.getModelId() : null, "gts_supertech_310")) {
                                    VehicleModel associatedVehicleModel9 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                    if (!Intrinsics.areEqual(associatedVehicleModel9 != null ? associatedVehicleModel9.getModelId() : null, "gts_supertech_310_my26")) {
                                        VehicleModel associatedVehicleModel10 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                        if (!Intrinsics.areEqual(associatedVehicleModel10 != null ? associatedVehicleModel10.getModelId() : null, "gts_supertech_primavera_125")) {
                                            VehicleModel associatedVehicleModel11 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                            if (!Intrinsics.areEqual(associatedVehicleModel11 != null ? associatedVehicleModel11.getModelId() : null, "gts_supertech_primavera_125_my26")) {
                                                VehicleModel associatedVehicleModel12 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                if (!Intrinsics.areEqual(associatedVehicleModel12 != null ? associatedVehicleModel12.getModelId() : null, "gts_supersport_125_my26")) {
                                                    VehicleModel associatedVehicleModel13 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                    if (!Intrinsics.areEqual(associatedVehicleModel13 != null ? associatedVehicleModel13.getModelId() : null, "gts_supersport_310_my26")) {
                                                        VehicleModel associatedVehicleModel14 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                        if (!Intrinsics.areEqual(associatedVehicleModel14 != null ? associatedVehicleModel14.getModelId() : null, "gts_125_super_my26")) {
                                                            VehicleModel associatedVehicleModel15 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                            if (!Intrinsics.areEqual(associatedVehicleModel15 != null ? associatedVehicleModel15.getModelId() : null, "gts_310_super_my26")) {
                                                                VehicleModel associatedVehicleModel16 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                if (!Intrinsics.areEqual(associatedVehicleModel16 != null ? associatedVehicleModel16.getModelId() : null, "gts_e5_plus_125")) {
                                                                    VehicleModel associatedVehicleModel17 = DataManager.INSTANCE.getAssociatedVehicleModel();
                                                                    if (Intrinsics.areEqual(associatedVehicleModel17 != null ? associatedVehicleModel17.getModelId() : null, "gts_e5_plus_310")) {
                                                                        this.max_enum_page_running = 0;
                                                                        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                                            this.max_enum_page_running = 1;
                                                                        }
                                                                    } else {
                                                                        this.max_enum_page_running = 1;
                                                                        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                                            this.max_enum_page_running = 2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    this.max_enum_page_running = 0;
                                                                    if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                                        this.max_enum_page_running = 1;
                                                                    }
                                                                }
                                                            } else {
                                                                this.max_enum_page_running = 0;
                                                                if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                                    this.max_enum_page_running = 1;
                                                                }
                                                            }
                                                        } else {
                                                            this.max_enum_page_running = 0;
                                                            if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                                this.max_enum_page_running = 1;
                                                            }
                                                        }
                                                    } else {
                                                        this.max_enum_page_running = 0;
                                                        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                            this.max_enum_page_running = 1;
                                                        }
                                                    }
                                                } else {
                                                    this.max_enum_page_running = 0;
                                                    if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                        this.max_enum_page_running = 1;
                                                    }
                                                }
                                            } else {
                                                this.max_enum_page_running = 0;
                                                if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                    this.max_enum_page_running = 1;
                                                }
                                            }
                                        } else {
                                            this.max_enum_page_running = 0;
                                            if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                                this.max_enum_page_running = 1;
                                            }
                                        }
                                    } else {
                                        this.max_enum_page_running = 0;
                                        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                            this.max_enum_page_running = 1;
                                        }
                                    }
                                } else {
                                    this.max_enum_page_running = 0;
                                    if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                        this.max_enum_page_running = 1;
                                    }
                                }
                            } else {
                                this.max_enum_page_running = 0;
                                if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                    this.max_enum_page_running = 1;
                                }
                            }
                        } else {
                            this.max_enum_page_running = 0;
                            if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                                this.max_enum_page_running = 1;
                            }
                        }
                    } else {
                        this.max_enum_page_running = 0;
                        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                            this.max_enum_page_running = 1;
                        }
                    }
                } else {
                    this.max_enum_page_running = 0;
                    if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                        this.max_enum_page_running = 1;
                    }
                }
            } else {
                this.max_enum_page_running = 0;
                if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                    this.max_enum_page_running = 1;
                }
            }
        } else {
            this.max_enum_page_running = 0;
            if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
                this.max_enum_page_running = 1;
            }
        }
        pageChanged();
    }

    public final void onNavigationStop() {
        this.page_index = 0;
        this.enum_page_idle = 0;
        this.enum_page_running = 0;
        this.enum_page_gas_station = 0;
        ArrayList<SavedRoute> navigationList = SearchPlaceManager.INSTANCE.getNavigationList(PiaggioApplication.INSTANCE.getInstance());
        this.lastNavigationList = navigationList;
        this.max_enum_page_idle = navigationList.size();
        this.max_enum_page_running = 1;
        this.max_page_gas_station = 10;
        pageChanged();
    }

    public final String getDashboardNoRecentDest() {
        return this.dashboardNoRecentDest;
    }

    public final String getDashboardResumeLastTrip() {
        return this.dashboardResumeLastTrip;
    }

    public final String getDashboardStopNavigation() {
        return this.dashboardStopNavigation;
    }

    public final String getNaviIdleLine1Str() {
        return this.naviIdleLine1Str;
    }

    public final String getNaviIdleLine2Str() {
        return this.naviIdleLine2Str;
    }

    public final String getPrimaveraNaviIdleLine1() {
        return this.primaveraNaviIdleLine1;
    }

    public final String getPrimaveraNaviRunningLine1() {
        return this.primaveraNaviRunningLine1;
    }

    public final String getNaviRunLine1Str() {
        return this.naviRunLine1Str;
    }

    public final String getNaviRunLine2Str() {
        return this.naviRunLine2Str;
    }

    public final String getNaviOpenStr() {
        return this.naviOpenStr;
    }

    private final void writeUIPayloadVespa(String address, boolean isNavigating) {
        String addressForDashboard$default;
        SearchResult searchResult;
        SearchResult searchResult2;
        List<Place> listGasStationList = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
        if (listGasStationList != null) {
            int size = listGasStationList.size();
            Timber.INSTANCE.d("Gas station List size: " + size, new Object[0]);
            this.max_page_gas_station = size;
        }
        Timber.INSTANCE.d("Max page gas station: " + this.max_page_gas_station, new Object[0]);
        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
            this.max_enum_page_running = 3;
        } else {
            this.max_enum_page_running = 2;
        }
        Timber.INSTANCE.d("Max enum page running: " + this.max_enum_page_running, new Object[0]);
        String str = address;
        if (str == null || str.length() == 0) {
            address = "NO NAME";
        }
        if (address.length() > 30) {
            address = address.substring(0, 30);
            Intrinsics.checkNotNullExpressionValue(address, "substring(...)");
        }
        String strDeAccent = CommonExt.deAccent(address);
        address = null;
        String address2 = null;
        if (!isNavigating) {
            Timber.INSTANCE.d("Is not navigating", new Object[0]);
            if (this.page_index == 0) {
                Timber.INSTANCE.d("On idle page, idle item " + this.enum_page_idle, new Object[0]);
                Timber.INSTANCE.d("max_enum_page_idle: " + this.max_enum_page_idle, new Object[0]);
                if (this.max_enum_page_idle == 0) {
                    strDeAccent = this.dashboardNoRecentDest;
                    this.icon_index = 2;
                } else {
                    int i = this.enum_page_idle;
                    if (i == 0) {
                        strDeAccent = this.dashboardResumeLastTrip;
                        this.icon_index = 83;
                    } else {
                        SavedRoute savedRoute = (SavedRoute) CollectionsKt.getOrNull(this.lastNavigationList, i - 1);
                        List<SearchResult> routeList = savedRoute != null ? savedRoute.getRouteList() : null;
                        if (routeList != null && routeList.size() == 1) {
                            strDeAccent = ((SearchResult) CollectionsKt.first((List) routeList)).getAddressForDashboard(this.utf8Encoding);
                        } else {
                            if (routeList != null && (searchResult2 = (SearchResult) CollectionsKt.lastOrNull((List) routeList)) != null) {
                                searchResult2.getAddressForDashboard(this.utf8Encoding);
                            }
                            int i2 = this.enum_page_idle;
                            Integer numValueOf = routeList != null ? Integer.valueOf(routeList.size()) : null;
                            if (routeList != null && (searchResult = (SearchResult) CollectionsKt.lastOrNull((List) routeList)) != null) {
                                address2 = searchResult.getAddress();
                            }
                            strDeAccent = i2 + " - (" + numValueOf + " WP) " + address2;
                        }
                        this.icon_index = 83;
                    }
                }
            }
            if (!NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
                strDeAccent = this.naviOpenStr;
            }
        } else if (this.page_index == 2) {
            Timber.INSTANCE.d("On Gas station page", new Object[0]);
            List<Place> listGasStationList2 = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
            if (listGasStationList2 == null || listGasStationList2.isEmpty()) {
                Timber.INSTANCE.d("Gas station list empty", new Object[0]);
                if (NavigatorMap.INSTANCE.getSharedInstance().gasStationSearchError()) {
                    Timber.INSTANCE.d("Gas station search error", new Object[0]);
                    strDeAccent = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_error);
                    Intrinsics.checkNotNullExpressionValue(strDeAccent, "getString(...)");
                    this.page_index = 1;
                } else if (this.gasStationTimeout) {
                    Timber.INSTANCE.d("Gas station search timed out", new Object[0]);
                    strDeAccent = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_empty);
                    Intrinsics.checkNotNullExpressionValue(strDeAccent, "getString(...)");
                    this.page_index = 1;
                } else {
                    Timber.INSTANCE.d("Gas station search still running", new Object[0]);
                    this.enum_page_gas_station = 0;
                    strDeAccent = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_searching);
                    Intrinsics.checkNotNullExpressionValue(strDeAccent, "getString(...)");
                }
            } else if (this.enum_page_gas_station == this.max_page_gas_station) {
                Timber.INSTANCE.d("Gas station search exit", new Object[0]);
                strDeAccent = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_exit);
                Intrinsics.checkNotNullExpressionValue(strDeAccent, "getString(...)");
            } else {
                Timber.Companion forest = Timber.INSTANCE;
                List<Place> listGasStationList3 = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
                forest.d("Gas station list has " + (listGasStationList3 != null ? Integer.valueOf(listGasStationList3.size()) : null) + " results", new Object[0]);
                CountDownTimer countDownTimer = this.gasStationTimer;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                List<Place> listGasStationList4 = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
                if (listGasStationList4 != null) {
                    this.icon_index = 83;
                    Place place = listGasStationList4.get(this.enum_page_gas_station);
                    Integer distanceInMeters = place.getDistanceInMeters();
                    double dDistanceFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(distanceInMeters != null ? ((double) distanceInMeters.intValue()) / 1000.0d : 0.0d);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    int i3 = this.enum_page_gas_station + 1;
                    String title = place.getTitle();
                    Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                    strDeAccent = String.format(i3 + " " + CommonExt.deAccent(title) + " %.1f" + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol(), Arrays.copyOf(new Object[]{Double.valueOf(dDistanceFromMetricToCurrentUnit)}, 1));
                    Intrinsics.checkNotNullExpressionValue(strDeAccent, "format(...)");
                }
            }
        } else {
            Timber.INSTANCE.d("isNavigating is true and we are on page 1", new Object[0]);
            this.enum_page_idle = Math.min(this.enum_page_idle, this.max_enum_page_idle);
            this.enum_page_running = Math.min(this.enum_page_running, this.max_enum_page_running);
            Timber.INSTANCE.d("enum_page_idle: " + this.enum_page_idle, new Object[0]);
            Timber.INSTANCE.d("enum_page_running: " + this.enum_page_running, new Object[0]);
            int i4 = this.enum_page_running;
            if (i4 == 0) {
                this.icon_index = 32;
                this.running_page_action = RunningPageAction.NO_ACTION;
            } else if (i4 == 1) {
                if (this.max_enum_page_running == 2) {
                    strDeAccent = this.dashboardStopNavigation;
                    this.icon_index = 84;
                    this.running_page_action = RunningPageAction.STOP_NAV;
                } else {
                    SearchResult searchResult3 = (SearchResult) CollectionsKt.getOrNull(NavigatorMap.INSTANCE.getSharedInstance().getWaypointList(), 1);
                    if (searchResult3 == null || (addressForDashboard$default = SearchResult.getAddressForDashboard$default(searchResult3, false, 1, null)) == null) {
                        addressForDashboard$default = "";
                    }
                    strDeAccent = "SKIP WP: " + CommonExt.deAccent(addressForDashboard$default);
                    this.icon_index = 82;
                    this.running_page_action = RunningPageAction.SKIP_WAYPOINT;
                }
            } else if (i4 == 2) {
                if (this.max_enum_page_running > 2) {
                    strDeAccent = this.dashboardStopNavigation;
                    this.icon_index = 84;
                    this.running_page_action = RunningPageAction.STOP_NAV;
                } else {
                    strDeAccent = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_search);
                    Intrinsics.checkNotNullExpressionValue(strDeAccent, "getString(...)");
                    this.icon_index = 84;
                    this.running_page_action = RunningPageAction.SEARCH_GAS_STATION;
                }
            } else if (i4 == 3) {
                strDeAccent = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_search);
                Intrinsics.checkNotNullExpressionValue(strDeAccent, "getString(...)");
                this.icon_index = 84;
                this.running_page_action = RunningPageAction.SEARCH_GAS_STATION;
            }
        }
        if (!Intrinsics.areEqual(this.addressPrevious, strDeAccent)) {
            this.addressUpdateCounter = this.maxAddressUpdateAttempts;
        }
        Timber.INSTANCE.d("Address to write " + ((Object) strDeAccent), new Object[0]);
        writeAddressInfo(strDeAccent);
        this.addressPrevious = strDeAccent;
    }

    private final void writeUIPayloadVespaWithoutGasStation(String address, boolean isNavigating) {
        String addressForDashboard$default;
        SearchResult searchResult;
        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
            this.max_enum_page_running = 2;
        } else {
            this.max_enum_page_running = 1;
        }
        Timber.INSTANCE.d("Max enum page running: " + this.max_enum_page_running, new Object[0]);
        String str = address;
        if (str == null || str.length() == 0) {
            address = "NO NAME";
        }
        if (address.length() > 30) {
            address = address.substring(0, 30);
            Intrinsics.checkNotNullExpressionValue(address, "substring(...)");
        }
        if (!isNavigating) {
            Timber.INSTANCE.d("Is not navigating", new Object[0]);
            if (this.page_index == 0) {
                Timber.INSTANCE.d("On idle page, idle item " + this.enum_page_idle, new Object[0]);
                Timber.INSTANCE.d("max_enum_page_idle: " + this.max_enum_page_idle, new Object[0]);
                if (this.max_enum_page_idle == 0) {
                    address = this.dashboardNoRecentDest;
                    this.icon_index = 2;
                } else {
                    int i = this.enum_page_idle;
                    if (i == 0) {
                        address = this.dashboardResumeLastTrip;
                        this.icon_index = 83;
                    } else {
                        SavedRoute savedRoute = (SavedRoute) CollectionsKt.getOrNull(this.lastNavigationList, i - 1);
                        List<SearchResult> routeList = savedRoute != null ? savedRoute.getRouteList() : null;
                        if (routeList != null && routeList.size() == 1) {
                            address = ((SearchResult) CollectionsKt.first((List) routeList)).getAddressForDashboard(this.utf8Encoding);
                        } else {
                            String addressForDashboard = (routeList == null || (searchResult = (SearchResult) CollectionsKt.lastOrNull((List) routeList)) == null) ? null : searchResult.getAddressForDashboard(this.utf8Encoding);
                            address = this.enum_page_idle + " - (" + (routeList != null ? Integer.valueOf(routeList.size()) : null) + " WP) " + addressForDashboard;
                        }
                        this.icon_index = 83;
                    }
                }
            }
            if (!NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
                address = this.naviOpenStr;
            }
        } else {
            Timber.INSTANCE.d("isNavigating is true and we are on page 1", new Object[0]);
            this.enum_page_idle = Math.min(this.enum_page_idle, this.max_enum_page_idle);
            int iMin = Math.min(this.enum_page_running, this.max_enum_page_running);
            this.enum_page_running = iMin;
            if (iMin == 0) {
                this.icon_index = 32;
                this.running_page_action = RunningPageAction.NO_ACTION;
            } else if (iMin == 1) {
                if (this.max_enum_page_running == 1) {
                    address = this.dashboardStopNavigation;
                    this.icon_index = 84;
                    this.running_page_action = RunningPageAction.STOP_NAV;
                } else {
                    SearchResult searchResult2 = (SearchResult) CollectionsKt.getOrNull(NavigatorMap.INSTANCE.getSharedInstance().getWaypointList(), 1);
                    if (searchResult2 == null || (addressForDashboard$default = SearchResult.getAddressForDashboard$default(searchResult2, false, 1, null)) == null) {
                        addressForDashboard$default = "";
                    }
                    address = "SKIP WP: " + CommonExt.deAccent(addressForDashboard$default);
                    this.icon_index = 82;
                    this.running_page_action = RunningPageAction.SKIP_WAYPOINT;
                }
            } else if (iMin == 2) {
                address = this.dashboardStopNavigation;
                this.icon_index = 84;
                this.running_page_action = RunningPageAction.STOP_NAV;
            }
        }
        if (!Intrinsics.areEqual(this.addressPrevious, address)) {
            this.addressUpdateCounter = this.maxAddressUpdateAttempts;
        }
        Timber.INSTANCE.d("Address to write " + address, new Object[0]);
        writeAddressInfo(address);
        this.addressPrevious = address;
    }

    private final void writeUIPayloadTuareg(String address, boolean isNavigating) {
        String addressForDashboard;
        String addressForDashboard2;
        SearchResult searchResult;
        Timber.INSTANCE.d("writeUIPayloadTuareg; address: " + address + " isNavigating: " + isNavigating, new Object[0]);
        Timber.INSTANCE.d("waypoint list size: " + NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size(), new Object[0]);
        if (shouldShowGasStation()) {
            this.max_enum_page_running = NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2 ? 2 : 1;
        } else {
            this.max_enum_page_running = NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2 ? 1 : 0;
        }
        List<Place> listGasStationList = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
        if (listGasStationList != null) {
            int size = listGasStationList.size();
            Timber.INSTANCE.d("Gas station List size: " + size, new Object[0]);
            this.max_page_gas_station = size;
        }
        String str = address;
        String strSubstring = (str == null || str.length() == 0) ? "NO NAME" : address;
        String str2 = "";
        if (str == null || str.length() == 0) {
            address = "";
        }
        if (address.length() > 36) {
            address = address.substring(0, 36);
            Intrinsics.checkNotNullExpressionValue(address, "substring(...)");
        }
        if (strSubstring.length() > 32) {
            strSubstring = strSubstring.substring(0, 32);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if (!isNavigating) {
            if (this.page_index == 0) {
                if (this.max_enum_page_idle == 0) {
                    address = this.dashboardNoRecentDest;
                    this.icon_index = 80;
                } else {
                    int i = this.enum_page_idle;
                    if (i == 0) {
                        address = this.dashboardResumeLastTrip;
                        this.icon_index = 85;
                    } else {
                        SavedRoute savedRoute = (SavedRoute) CollectionsKt.getOrNull(this.lastNavigationList, i - 1);
                        List<SearchResult> routeList = savedRoute != null ? savedRoute.getRouteList() : null;
                        if (routeList != null && routeList.size() == 1) {
                            address = ((SearchResult) CollectionsKt.first((List) routeList)).getAddressForDashboard(this.utf8Encoding);
                        } else {
                            String addressForDashboard3 = (routeList == null || (searchResult = (SearchResult) CollectionsKt.lastOrNull((List) routeList)) == null) ? null : searchResult.getAddressForDashboard(this.utf8Encoding);
                            address = Constants.INITIALIZER + (routeList != null ? Integer.valueOf(routeList.size()) : null) + " WP) " + addressForDashboard3;
                        }
                        this.icon_index = 85;
                    }
                }
            }
            if (!NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
                address = this.naviOpenStr;
                this.icon_index = 80;
            }
        } else {
            this.enum_page_idle = Math.min(this.enum_page_idle, this.max_enum_page_idle);
            int iMin = Math.min(this.enum_page_running, this.max_enum_page_running);
            this.enum_page_running = iMin;
            if (this.page_index == 2) {
                Timber.INSTANCE.d("[GS] On Gas station page", new Object[0]);
                List<Place> listGasStationList2 = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
                if (listGasStationList2 == null || listGasStationList2.isEmpty()) {
                    Timber.INSTANCE.d("[GS] Gas station list empty", new Object[0]);
                    if (NavigatorMap.INSTANCE.getSharedInstance().gasStationSearchError()) {
                        Timber.INSTANCE.d("[GS] Gas station search error", new Object[0]);
                        address = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_error);
                        Intrinsics.checkNotNullExpressionValue(address, "getString(...)");
                        this.page_index = 1;
                    } else if (this.gasStationTimeout) {
                        Timber.INSTANCE.d("[GS] Gas station search timed out", new Object[0]);
                        address = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_empty);
                        Intrinsics.checkNotNullExpressionValue(address, "getString(...)");
                        this.page_index = 1;
                    } else {
                        Timber.INSTANCE.d("[GS] Gas station search still running", new Object[0]);
                        this.enum_page_gas_station = 0;
                        address = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_searching);
                        Intrinsics.checkNotNullExpressionValue(address, "getString(...)");
                    }
                } else if (this.enum_page_gas_station == this.max_page_gas_station) {
                    Timber.INSTANCE.d("[GS] Gas station search exit", new Object[0]);
                    address = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_exit);
                    Intrinsics.checkNotNullExpressionValue(address, "getString(...)");
                } else {
                    Timber.Companion forest = Timber.INSTANCE;
                    List<Place> listGasStationList3 = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
                    forest.d("[GS] Gas station list has " + (listGasStationList3 != null ? Integer.valueOf(listGasStationList3.size()) : null) + " results", new Object[0]);
                    CountDownTimer countDownTimer = this.gasStationTimer;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    List<Place> listGasStationList4 = NavigatorMap.INSTANCE.getSharedInstance().gasStationList();
                    if (listGasStationList4 != null) {
                        this.icon_index = 85;
                        Place place = listGasStationList4.get(this.enum_page_gas_station);
                        Integer distanceInMeters = place.getDistanceInMeters();
                        double dDistanceFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(distanceInMeters != null ? ((double) distanceInMeters.intValue()) / 1000.0d : 0.0d);
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        int i2 = this.enum_page_gas_station + 1;
                        String title = place.getTitle();
                        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                        address = String.format(i2 + " " + CommonExt.deAccent(title) + " %.1f" + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol(), Arrays.copyOf(new Object[]{Double.valueOf(dDistanceFromMetricToCurrentUnit)}, 1));
                        Intrinsics.checkNotNullExpressionValue(address, "format(...)");
                    }
                }
            } else if (iMin == 0) {
                int size2 = NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size();
                if (size2 > 0) {
                    SearchResult searchResult2 = (SearchResult) CollectionsKt.getOrNull(NavigatorMap.INSTANCE.getSharedInstance().getWaypointList(), size2 - 1);
                    if (searchResult2 != null && (addressForDashboard2 = searchResult2.getAddressForDashboard(this.utf8Encoding)) != null) {
                        str2 = addressForDashboard2;
                    }
                    address = str2;
                }
                this.icon_index = size2 > 2 ? 84 : 87;
            } else if (iMin == 1) {
                if (shouldShowGasStation() && this.max_enum_page_running == 1) {
                    address = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_search);
                    Intrinsics.checkNotNullExpressionValue(address, "getString(...)");
                    this.icon_index = 80;
                } else {
                    SearchResult searchResult3 = (SearchResult) CollectionsKt.getOrNull(NavigatorMap.INSTANCE.getSharedInstance().getWaypointList(), 1);
                    if (searchResult3 != null && (addressForDashboard = searchResult3.getAddressForDashboard(this.utf8Encoding)) != null) {
                        str2 = addressForDashboard;
                    }
                    this.icon_index = 82;
                    address = str2;
                }
            } else {
                address = PiaggioApplication.INSTANCE.getInstance().getString(R.string.gas_station_search_search);
                Intrinsics.checkNotNullExpressionValue(address, "getString(...)");
                this.icon_index = 80;
            }
        }
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (Intrinsics.areEqual(associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null, "gtx")) {
            if (!Intrinsics.areEqual(this.addressRightPrevious, strSubstring) || !Intrinsics.areEqual(this.addressPrevious, address)) {
                int i3 = this.maxAddressUpdateAttempts;
                this.addressRightUpdateCounter = i3;
                this.addressUpdateCounter = i3;
            }
        } else {
            if (!Intrinsics.areEqual(this.addressRightPrevious, strSubstring)) {
                this.addressRightUpdateCounter = this.maxAddressUpdateAttempts;
            }
            if (!Intrinsics.areEqual(this.addressPrevious, address)) {
                this.addressUpdateCounter = this.maxAddressUpdateAttempts;
            }
        }
        if (this.addressRightUpdateCounter > 0 && this.addressUpdateCounter > 0 && this.utf8Encoding) {
            checkEncodedSizeAndSetFlag(StringsKt.take(strSubstring + ((Object) address), 64));
        }
        writeIconIndexInfo(this.icon_index);
        writeAddressInfo(address);
        writeAddressInfoRight(strSubstring);
        String str3 = TAG;
        Log.d(str3, "NAVI -> " + ((Object) address));
        Log.d(str3, "NAVI -> " + strSubstring);
        this.addressPrevious = address;
        this.addressRightPrevious = strSubstring;
    }

    private final void writeUIPayload(String address, boolean isNavigating) {
        String modelId;
        String addressForDashboard$default;
        String modelId2;
        String addressForDashboard$default2;
        SearchResult searchResult;
        Timber.INSTANCE.d("In writeUIPayload; address: " + address + " isNavigating: " + isNavigating, new Object[0]);
        if (NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() > 2) {
            this.max_enum_page_running = 2;
        } else {
            this.max_enum_page_running = 1;
        }
        String str = address;
        if (str == null || str.length() == 0) {
            address = "NO NAME";
        }
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (Intrinsics.areEqual(associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null, "rs_v4")) {
            if (address.length() > 36) {
                address = address.substring(0, 36);
                Intrinsics.checkNotNullExpressionValue(address, "substring(...)");
            }
        } else {
            VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (associatedVehicleModel2 != null && (modelId = associatedVehicleModel2.getModelId()) != null && StringsKt.contains$default((CharSequence) modelId, (CharSequence) "primavera_2026", false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) address, new String[]{"|"}, false, 2, 2, (Object) null);
                String strSubstring = (String) listSplit$default.get(0);
                if (strSubstring.length() > 13) {
                    strSubstring = strSubstring.substring(0, 13);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                address = strSubstring + "|" + listSplit$default.get(1);
            } else if (address.length() > 30) {
                address = address.substring(0, 30);
                Intrinsics.checkNotNullExpressionValue(address, "substring(...)");
            }
        }
        if (!isNavigating) {
            if (this.page_index == 0) {
                if (this.max_enum_page_idle == 0) {
                    Timber.INSTANCE.d("No recent trips", new Object[0]);
                    address = this.dashboardNoRecentDest;
                    this.icon_index = 2;
                } else {
                    Timber.INSTANCE.d("Have recent trips", new Object[0]);
                    if (this.enum_page_idle == 0) {
                        Timber.INSTANCE.d("Resume last trip", new Object[0]);
                        address = this.dashboardResumeLastTrip;
                        this.icon_index = 83;
                    } else {
                        Timber.INSTANCE.d("Grab the address at index " + (this.enum_page_idle - 1), new Object[0]);
                        SavedRoute savedRoute = (SavedRoute) CollectionsKt.getOrNull(this.lastNavigationList, this.enum_page_idle - 1);
                        List<SearchResult> routeList = savedRoute != null ? savedRoute.getRouteList() : null;
                        if (routeList != null && routeList.size() == 1) {
                            address = ((SearchResult) CollectionsKt.first((List) routeList)).getAddressForDashboard(this.utf8Encoding);
                        } else {
                            String addressForDashboard = (routeList == null || (searchResult = (SearchResult) CollectionsKt.lastOrNull((List) routeList)) == null) ? null : searchResult.getAddressForDashboard(this.utf8Encoding);
                            address = Constants.INITIALIZER + (routeList != null ? Integer.valueOf(routeList.size()) : null) + " WP) " + addressForDashboard;
                        }
                        this.icon_index = 83;
                    }
                }
            }
            if (!NavigatorMap.INSTANCE.getSharedInstance().getNavigatorOpened()) {
                Timber.INSTANCE.d("Need to open nav screen", new Object[0]);
                address = this.naviOpenStr;
                this.icon_index = 80;
            }
        } else {
            this.enum_page_idle = Math.min(this.enum_page_idle, this.max_enum_page_idle);
            int iMin = Math.min(this.enum_page_running, this.max_enum_page_running);
            this.enum_page_running = iMin;
            if (iMin == 0) {
                this.icon_index = 32;
            } else if (iMin == 1) {
                if (this.max_enum_page_running == 1) {
                    address = this.dashboardStopNavigation;
                    this.icon_index = 84;
                } else {
                    VehicleModel associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
                    String str2 = "";
                    if (associatedVehicleModel3 != null && (modelId2 = associatedVehicleModel3.getModelId()) != null && StringsKt.contains$default((CharSequence) modelId2, (CharSequence) "primavera_2026", false, 2, (Object) null)) {
                        SearchResult searchResult2 = (SearchResult) CollectionsKt.getOrNull(NavigatorMap.INSTANCE.getSharedInstance().getWaypointList(), 1);
                        if (searchResult2 != null && (addressForDashboard$default2 = SearchResult.getAddressForDashboard$default(searchResult2, false, 1, null)) != null) {
                            str2 = addressForDashboard$default2;
                        }
                        address = "SKIP WP " + str2;
                    } else {
                        SearchResult searchResult3 = (SearchResult) CollectionsKt.getOrNull(NavigatorMap.INSTANCE.getSharedInstance().getWaypointList(), 1);
                        if (searchResult3 != null && (addressForDashboard$default = SearchResult.getAddressForDashboard$default(searchResult3, false, 1, null)) != null) {
                            str2 = addressForDashboard$default;
                        }
                        address = str2;
                    }
                    this.icon_index = 82;
                }
            } else if (iMin == 2) {
                address = this.dashboardStopNavigation;
                this.icon_index = 84;
            }
        }
        writeIconIndexInfo(this.icon_index);
        if (!Intrinsics.areEqual(this.addressPrevious, address)) {
            this.addressUpdateCounter = this.maxAddressUpdateAttempts;
        }
        Timber.INSTANCE.d("Address to write " + address, new Object[0]);
        writeAddressInfo(address);
        this.addressPrevious = address;
    }

    public final boolean determineDestinationDisplayMode(NavigationData navigationDataOriginal) {
        Date date = new Date();
        if (navigationDataOriginal != null) {
            if (routeInProgressStartTime == null) {
                routeInProgressStartTime = date;
            }
            Date date2 = routeInProgressStartTime;
            if (date2 == null) {
                return false;
            }
            double time = (date.getTime() - date2.getTime()) / 1000.0d;
            if (navigationDataOriginal.getNextManeuverIcon() == 201) {
                return true;
            }
            if (time <= 10.0d) {
                return navigationDataOriginal.getDistanceToNextManeuver() >= 50;
            }
            if (navigationDataOriginal.getDistanceToNextManeuver() > 1000) {
                return true;
            }
        }
        return false;
    }

    private final boolean shouldShowGasStation() {
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        return (associatedVehicleModel == null || !associatedVehicleModel.getHasSearchGasStation() || NavigatorMap.INSTANCE.getSharedInstance().getIsGPXRoute()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003f A[PHI: r7
      0x003f: PHI (r7v34 float) = (r7v3 float), (r7v4 float) binds: [B:9:0x003d, B:12:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[PHI: r9
      0x0053: PHI (r9v4 float) = (r9v0 float), (r9v1 float) binds: [B:16:0x0051, B:19:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    protected final double matrixComputation2(double currentValueColonna, double currentValueRiga, double[][] currentMatrix, double[] BreakColonna, double[] BreakRiga) {
        double d;
        double d2;
        char c;
        int i;
        int i2;
        double d3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Intrinsics.checkNotNullParameter(currentMatrix, "currentMatrix");
        Intrinsics.checkNotNullParameter(BreakColonna, "BreakColonna");
        Intrinsics.checkNotNullParameter(BreakRiga, "BreakRiga");
        int length = BreakColonna.length;
        float[] fArr = new float[BreakColonna.length];
        int length2 = BreakColonna.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length2; i11++) {
            fArr[i11] = (float) BreakColonna[i11];
        }
        int length3 = BreakRiga.length;
        float[] fArr2 = new float[BreakRiga.length];
        int length4 = BreakRiga.length;
        for (int i12 = 0; i12 < length4; i12++) {
            fArr2[i12] = (float) BreakRiga[i12];
        }
        char c2 = 1;
        int i13 = length - 1;
        float f = fArr[i13];
        if (currentValueColonna >= f) {
            d = f;
        } else {
            f = fArr[0];
            if (currentValueColonna <= f) {
                d = f;
            } else {
                d = currentValueColonna;
            }
        }
        int i14 = length3 - 1;
        float f2 = fArr2[i14];
        if (currentValueRiga >= f2) {
            d2 = f2;
        } else {
            f2 = fArr2[0];
            if (currentValueRiga <= f2) {
                d2 = f2;
            } else {
                d2 = currentValueRiga;
            }
        }
        float fAbs = 12000.0f;
        if (i14 >= 0) {
            int i15 = 0;
            i3 = 0;
            float fAbs2 = 12000.0f;
            while (true) {
                i2 = i10;
                d3 = d;
                c = c2;
                i = i13;
                if (Math.abs(((double) fArr2[i15]) - d2) <= fAbs2) {
                    fAbs2 = (float) Math.abs(((double) fArr2[i15]) - d2);
                    i3 = i15;
                }
                if (i15 == i14) {
                    break;
                }
                i15++;
                i10 = i2;
                d = d3;
                c2 = c;
                i13 = i;
            }
        } else {
            c = 1;
            i = i13;
            i2 = 0;
            d3 = d;
            i3 = 0;
        }
        if (i >= 0) {
            int i16 = i2;
            i5 = i16;
            while (true) {
                if (Math.abs(((double) fArr[i16]) - d3) <= fAbs) {
                    fAbs = (float) Math.abs(((double) fArr[i16]) - d3);
                    i5 = i16;
                }
                i4 = i;
                if (i16 == i4) {
                    break;
                }
                i16++;
                i = i4;
            }
        } else {
            i4 = i;
            i5 = i2;
        }
        float f3 = fArr2[i3];
        if (((double) f3) - d2 > 0.0d) {
            i6 = i3 - 1;
            i7 = i3;
        } else if (((double) f3) - d2 < 0.0d) {
            i7 = i3 + 1;
            i6 = i3;
        } else {
            i6 = i3;
            i7 = i6;
        }
        float f4 = fArr[i5];
        if (((double) f4) - d3 > 0.0d) {
            i8 = i5 - 1;
            i9 = i5;
        } else if (((double) f4) - d3 < 0.0d) {
            i9 = i5 + 1;
            i8 = i5;
        } else {
            i8 = i5;
            i9 = i8;
        }
        if (i6 < 0) {
            i6 = i2;
        }
        if (i7 <= i14) {
            i14 = i7;
        }
        if (i8 < 0) {
            i8 = i2;
        }
        if (i9 > i4) {
            i9 = i4;
        }
        double[] dArr = currentMatrix[i3];
        float f5 = (float) dArr[i8];
        float f6 = (float) dArr[i9];
        float[] fArr3 = new float[2];
        fArr3[i2] = f5;
        fArr3[c] = f6;
        float f7 = (float) currentMatrix[i6][i5];
        float f8 = (float) currentMatrix[i14][i5];
        float[] fArr4 = new float[2];
        fArr4[i2] = f7;
        fArr4[c] = f8;
        float f9 = ((double) Math.abs(fArr[i9] - fArr[i8])) <= 0.1d ? 0.0f : (fArr3[c] - fArr3[i2]) / (fArr[i9] - fArr[i8]);
        float f10 = ((double) Math.abs(fArr2[i14] - fArr2[i6])) > 0.1d ? (fArr4[c] - fArr4[i2]) / (fArr2[i14] - fArr2[i6]) : 0.0f;
        float f11 = (float) (d2 - ((double) fArr2[i6]));
        float f12 = (float) (((double) fArr2[i14]) - d2);
        float f13 = (float) (d3 - ((double) fArr[i8]));
        float f14 = (float) (((double) fArr[i9]) - d3);
        float f15 = f11 > f12 ? fArr4[c] - (f10 * f12) : fArr4[i2] + (f10 * f11);
        double d4 = f13 > f14 ? ((double) f15) - (((double) f9) * ((double) f14)) : f13 <= f14 ? ((double) f15) + (((double) f9) * ((double) f13)) : 0.0d;
        if (d4 < 0.0d) {
            return 0.0d;
        }
        return d4;
    }

    protected final double[][] readMatrixFromCsv(Context ctx, String fileName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        ArrayList arrayList = new ArrayList();
        try {
            InputStream inputStreamOpen = ctx.getAssets().open(String.valueOf(fileName));
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            new String();
            BufferedReader bufferedReader2 = bufferedReader;
            try {
                int i = 0;
                int i2 = 0;
                for (String str : TextStreamsKt.lineSequence(bufferedReader2)) {
                    arrayList.add(str);
                    int length = ((String[]) new Regex(";").split(str, 0).toArray(new String[0])).length;
                    if (length > i2) {
                        i2 = length;
                    }
                    i++;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader2, null);
                double[][] dArr = new double[i][];
                for (int i3 = 0; i3 < i; i3++) {
                    dArr[i3] = new double[i2];
                }
                for (int i4 = 0; i4 < i; i4++) {
                    Object obj = arrayList.get(i4);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    String[] strArr = (String[]) StringsKt.split$default((CharSequence) obj, new String[]{";"}, false, 0, 6, (Object) null).toArray(new String[0]);
                    int length2 = strArr.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        double[] dArr2 = dArr[i4];
                        Double dValueOf = Double.valueOf(strArr[i5]);
                        Intrinsics.checkNotNullExpressionValue(dValueOf, "valueOf(...)");
                        dArr2[i5] = dValueOf.doubleValue();
                    }
                }
                return dArr;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader2, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return new double[][]{new double[]{-1.0d}};
        }
    }
}
