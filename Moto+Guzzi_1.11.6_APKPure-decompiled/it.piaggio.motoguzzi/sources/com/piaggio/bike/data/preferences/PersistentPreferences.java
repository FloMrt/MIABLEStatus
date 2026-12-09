package com.piaggio.bike.data.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import androidx.preference.PreferenceManager;
import com.appdoit.utils.preferences.BasePreferenceManager;
import com.facebook.appevents.AppEventsConstants;
import com.gigya.android.sdk.GigyaDefinitions;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.AltitudeUnit;
import com.piaggio.bike.data.vehicle.DistanceUnit;
import com.piaggio.bike.data.vehicle.EnergyConsumptionUnit;
import com.piaggio.bike.data.vehicle.FuelConsumptionUnit;
import com.piaggio.bike.data.vehicle.SpeedUnit;
import com.piaggio.bike.data.vehicle.TemperatureUnit;
import com.piaggio.bike.data.vehicle.VolumeUnit;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: PersistentPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010#\n\u0002\b,\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u000204J\b\u0010E\u001a\u00020\u0005H\u0002J\b\u0010F\u001a\u00020\u0005H\u0002J\u0007\u0010\u0082\u0001\u001a\u000208R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020.X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u000204X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082.¢\u0006\u0002\n\u0000R$\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010B\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R$\u0010G\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010L\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR$\u0010O\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010>\"\u0004\bQ\u0010@R$\u0010R\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010>\"\u0004\bT\u0010@R$\u0010U\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010I\"\u0004\bW\u0010KR$\u0010X\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010I\"\u0004\bZ\u0010KR(\u0010\\\u001a\u0004\u0018\u00010\u00052\b\u0010[\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b]\u0010I\"\u0004\b^\u0010KR(\u0010`\u001a\u0004\u0018\u00010\u00052\b\u0010_\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010I\"\u0004\bb\u0010KR(\u0010c\u001a\u0004\u0018\u00010\u00052\b\u0010c\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010I\"\u0004\be\u0010KR$\u0010f\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010>\"\u0004\bg\u0010@R$\u0010h\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010>\"\u0004\bi\u0010@R$\u0010j\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010>\"\u0004\bk\u0010@R$\u0010l\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010>\"\u0004\bm\u0010@R$\u0010n\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u0010>\"\u0004\bo\u0010@R$\u0010r\u001a\u00020q2\u0006\u0010p\u001a\u00020q8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010x\u001a\u00020q2\u0006\u0010w\u001a\u00020q8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\by\u0010t\"\u0004\bz\u0010vR&\u0010}\u001a\u00020|2\u0006\u0010{\u001a\u00020|8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R'\u0010\u0083\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010>\"\u0005\b\u0084\u0001\u0010@R'\u0010\u0085\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0085\u0001\u0010>\"\u0005\b\u0086\u0001\u0010@R,\u0010\u0089\u0001\u001a\u00030\u0088\u00012\b\u0010\u0087\u0001\u001a\u00030\u0088\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u008f\u0001\u001a\u00030\u008e\u00012\b\u0010\u0087\u0001\u001a\u00030\u008e\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u0095\u0001\u001a\u00030\u0094\u00012\b\u0010\u0087\u0001\u001a\u00030\u0094\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R,\u0010\u009b\u0001\u001a\u00030\u009a\u00012\b\u0010\u0087\u0001\u001a\u00030\u009a\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R,\u0010¡\u0001\u001a\u00030 \u00012\b\u0010\u0087\u0001\u001a\u00030 \u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R,\u0010§\u0001\u001a\u00030¦\u00012\b\u0010\u0087\u0001\u001a\u00030¦\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R,\u0010\u00ad\u0001\u001a\u00030¬\u00012\b\u0010\u0087\u0001\u001a\u00030¬\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R(\u0010²\u0001\u001a\u00020|2\u0006\u0010A\u001a\u00020|8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b³\u0001\u0010\u007f\"\u0006\b´\u0001\u0010\u0081\u0001R\u0013\u0010µ\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010IR'\u0010·\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¸\u0001\u0010>\"\u0005\b¹\u0001\u0010@R'\u0010º\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b»\u0001\u0010>\"\u0005\b¼\u0001\u0010@R\u0013\u0010½\u0001\u001a\u00020;8F¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010>R\u0013\u0010¿\u0001\u001a\u00020;8F¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010>R\u0013\u0010Á\u0001\u001a\u00020;8F¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010>R'\u0010Ã\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÄ\u0001\u0010>\"\u0005\bÅ\u0001\u0010@R'\u0010Æ\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÆ\u0001\u0010>\"\u0005\bÇ\u0001\u0010@R'\u0010È\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÉ\u0001\u0010>\"\u0005\bÊ\u0001\u0010@R'\u0010Ë\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bË\u0001\u0010>\"\u0005\bÌ\u0001\u0010@R'\u0010Í\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÍ\u0001\u0010>\"\u0005\bÎ\u0001\u0010@R'\u0010Ï\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÐ\u0001\u0010>\"\u0005\bÑ\u0001\u0010@R'\u0010Ò\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÓ\u0001\u0010>\"\u0005\bÔ\u0001\u0010@R'\u0010Õ\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÖ\u0001\u0010>\"\u0005\b×\u0001\u0010@R'\u0010Ø\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÙ\u0001\u0010>\"\u0005\bÚ\u0001\u0010@R'\u0010Û\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÜ\u0001\u0010>\"\u0005\bÝ\u0001\u0010@R'\u0010Þ\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bß\u0001\u0010>\"\u0005\bà\u0001\u0010@R'\u0010á\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bâ\u0001\u0010>\"\u0005\bã\u0001\u0010@R'\u0010ä\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bå\u0001\u0010>\"\u0005\bæ\u0001\u0010@R7\u0010è\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050ç\u00012\r\u0010A\u001a\t\u0012\u0004\u0012\u00020\u00050ç\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R'\u0010í\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bî\u0001\u0010>\"\u0005\bï\u0001\u0010@R'\u0010ð\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bñ\u0001\u0010>\"\u0005\bò\u0001\u0010@R'\u0010ó\u0001\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bô\u0001\u0010I\"\u0005\bõ\u0001\u0010KR+\u0010ö\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010A\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b÷\u0001\u0010I\"\u0005\bø\u0001\u0010KR'\u0010ù\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bú\u0001\u0010>\"\u0005\bû\u0001\u0010@R'\u0010ü\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bý\u0001\u0010>\"\u0005\bþ\u0001\u0010@R'\u0010ÿ\u0001\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0002\u0010>\"\u0005\b\u0081\u0002\u0010@R'\u0010\u0082\u0002\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0002\u0010>\"\u0005\b\u0084\u0002\u0010@R+\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u00052\b\u0010A\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0086\u0002\u0010I\"\u0005\b\u0087\u0002\u0010KR+\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u00052\b\u0010A\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0002\u0010I\"\u0005\b\u008a\u0002\u0010KR'\u0010\u008b\u0002\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008c\u0002\u0010>\"\u0005\b\u008d\u0002\u0010@R'\u0010\u008e\u0002\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008f\u0002\u0010>\"\u0005\b\u0090\u0002\u0010@R'\u0010\u0091\u0002\u001a\u00020;2\u0006\u0010A\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0091\u0002\u0010>\"\u0005\b\u0092\u0002\u0010@¨\u0006\u0093\u0002"}, d2 = {"Lcom/piaggio/bike/data/preferences/PersistentPreferences;", "Lcom/appdoit/utils/preferences/BasePreferenceManager;", "<init>", "()V", "KEY_CURRENT_GIGYA_UID", "", "KEY_CURRENT_COUNTRY_CODE", "KEY_CURRENT_FIREBASE_DEVICE_TOKEN", "KEY_HYBRIS_FIRST_INSTALLATION_KEY", "KEY_LAST_POSITION_LATITUDE", "KEY_LAST_POSITION_LONGITUDE", "KEY_LAST_POSITION_TIME", "KEY_DISTANCE_UNIT", "KEY_VOLUME_UNIT", "KEY_FUEL_CONSUMPTION_UNIT", "KEY_ENERGY_CONSUMPTION_UNIT", "KEY_SPEED_UNIT", "KEY_TEMPERATURE_UNIT", "KEY_ALTITUDE_UNIT", "KEY_IS_NAVI_FIRST_ACCESS", "KEY_SMART_RANGE_TUTORIAL", "KEY_NAVI_BATTERY_OPTIMIZATIONS", "KEY_PREFERRED_DEALER", "KEY_VEHICLE_SERVICE_FIRST_INSTALLATION", "KEY_SCHEDULED_AUTOREMINDER_ID_LIST", "KEY_PMP3_PAIRED_DEVICE_ID", "KEY_BACKUP_TUTORIAL_SCREEN_SHOWN", PersistentPreferences.KEY_RESTORE_TUTORIAL_SCREEN_SHOWN, PersistentPreferences.KEY_RESTORE_REMIND_POPUP_SHOWN, "KEY_IS_FIRST_NAV_SETUP_OF_SESSION", PersistentPreferences.KEY_LAST_TRIP_IS_GPX_ROUTE, PersistentPreferences.KEY_GPX_ROUTE_IS_LIST_VIEW, "KEY_SOS_AUTH_TOKEN", "KEY_SOS_USER_PROFILE", PersistentPreferences.KEY_CREATE_UPDATE_SOS_USER_PROFILE_FAIL, "KEY_SOS_TUTORIAL_SCREEN_SHOWN", "KEY_IS_HANA_ON_DEMAND_FIRST_INSTALLATION", PersistentPreferences.KEY_VEHICLE_FEATURES_STATUS, PersistentPreferences.KEY_LOCK_UNLOCK_WIDGET_DISMISS, PersistentPreferences.KEY_LOCK_UNLOCK_TOKEN, PersistentPreferences.KEY_CORNER_BY_CORNER_TOKEN, PersistentPreferences.KEY_CORNER_BY_CORNER_LOG_ENABLED, PersistentPreferences.KEY_CORNER_BY_CORNER_MANUAL_SHOWN, PersistentPreferences.KEY_PMP2_SOFTWARE_VERSION, PersistentPreferences.KEY_IDMODELV, GigyaDefinitions.AccountIncludes.PREFERENCES, "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "setPreferences", "(Landroid/content/SharedPreferences;)V", "appContext", "Landroid/content/Context;", "resources", "Landroid/content/res/Resources;", "init", "", JexlScriptEngine.CONTEXT_KEY, "flag", "", PersistentPreferences.KEY_HYBRIS_FIRST_INSTALLATION_KEY, "getHybrisFirstInstallation", "()Z", "setHybrisFirstInstallation", "(Z)V", "value", "lockUnlockWidgetDismiss", "getLockUnlockWidgetDismiss", "setLockUnlockWidgetDismiss", "getUserId", "getVin", "lockUnlockToken", "getLockUnlockToken", "()Ljava/lang/String;", "setLockUnlockToken", "(Ljava/lang/String;)V", "cornerByCornerToken", "getCornerByCornerToken", "setCornerByCornerToken", "cornerByCornerLogEnabled", "getCornerByCornerLogEnabled", "setCornerByCornerLogEnabled", "cornerByCornerManualShown", "getCornerByCornerManualShown", "setCornerByCornerManualShown", "pmp2SoftwareVersion", "getPmp2SoftwareVersion", "setPmp2SoftwareVersion", "idmodelv", "getIdmodelv", "setIdmodelv", "gigyaUID", "userUid", "getUserUid", "setUserUid", "deviceToken", "firebaseDeviceToken", "getFirebaseDeviceToken", "setFirebaseDeviceToken", "countryCode", "getCountryCode", "setCountryCode", "isSecureDrivingEnabled", "setSecureDrivingEnabled", "isTripRecordingEnabled", "setTripRecordingEnabled", "isStartStopNaviEnabled", "setStartStopNaviEnabled", "isLastTripGPXRoute", "setLastTripGPXRoute", "isGPXRouteListView", "setGPXRouteListView", "latitude", "", "lastPositionLatitude", "getLastPositionLatitude", "()D", "setLastPositionLatitude", "(D)V", "longitude", "lastPositionLongitude", "getLastPositionLongitude", "setLastPositionLongitude", InfluenceConstants.TIME, "", "lastPositionTimeMillis", "getLastPositionTimeMillis", "()J", "setLastPositionTimeMillis", "(J)V", "clearAllPreferences", "isMetricUnitAppSetting", "setMetricUnitAppSetting", "isCelsiusUnitAppSetting", "setCelsiusUnitAppSetting", "unit", "Lcom/piaggio/bike/data/vehicle/DistanceUnit;", "distanceUnit", "getDistanceUnit", "()Lcom/piaggio/bike/data/vehicle/DistanceUnit;", "setDistanceUnit", "(Lcom/piaggio/bike/data/vehicle/DistanceUnit;)V", "Lcom/piaggio/bike/data/vehicle/VolumeUnit;", "volumeUnit", "getVolumeUnit", "()Lcom/piaggio/bike/data/vehicle/VolumeUnit;", "setVolumeUnit", "(Lcom/piaggio/bike/data/vehicle/VolumeUnit;)V", "Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;", "fuelConsumptionUnit", "getFuelConsumptionUnit", "()Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;", "setFuelConsumptionUnit", "(Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;)V", "Lcom/piaggio/bike/data/vehicle/EnergyConsumptionUnit;", "energyConsumptionUnit", "getEnergyConsumptionUnit", "()Lcom/piaggio/bike/data/vehicle/EnergyConsumptionUnit;", "setEnergyConsumptionUnit", "(Lcom/piaggio/bike/data/vehicle/EnergyConsumptionUnit;)V", "Lcom/piaggio/bike/data/vehicle/SpeedUnit;", "speedUnit", "getSpeedUnit", "()Lcom/piaggio/bike/data/vehicle/SpeedUnit;", "setSpeedUnit", "(Lcom/piaggio/bike/data/vehicle/SpeedUnit;)V", "Lcom/piaggio/bike/data/vehicle/TemperatureUnit;", "temperatureUnit", "getTemperatureUnit", "()Lcom/piaggio/bike/data/vehicle/TemperatureUnit;", "setTemperatureUnit", "(Lcom/piaggio/bike/data/vehicle/TemperatureUnit;)V", "Lcom/piaggio/bike/data/vehicle/AltitudeUnit;", "altitudeUnit", "getAltitudeUnit", "()Lcom/piaggio/bike/data/vehicle/AltitudeUnit;", "setAltitudeUnit", "(Lcom/piaggio/bike/data/vehicle/AltitudeUnit;)V", "voiceId", "getVoiceId", "setVoiceId", "routeType", "getRouteType", "avoidTollRoutes", "getAvoidTollRoutes", "setAvoidTollRoutes", "avoidHighwayRoutes", "getAvoidHighwayRoutes", "setAvoidHighwayRoutes", "avoidTunnelRoutes", "getAvoidTunnelRoutes", "avoidBoatRoutes", "getAvoidBoatRoutes", "avoidDirtRoutes", "getAvoidDirtRoutes", "avoidUTurns", "getAvoidUTurns", "setAvoidUTurns", "isNaviFirstAccess", "setNaviFirstAccess", "hasSmartRangeTutorialDisplayed", "getHasSmartRangeTutorialDisplayed", "setHasSmartRangeTutorialDisplayed", "isNavFirstCreateInAppSession", "setNavFirstCreateInAppSession", "isPostponeShowingLicenseWarningDialog", "setPostponeShowingLicenseWarningDialog", "notificationFindMyBikeEnabled", "getNotificationFindMyBikeEnabled", "setNotificationFindMyBikeEnabled", "notificationBatteryIssueEnabled", "getNotificationBatteryIssueEnabled", "setNotificationBatteryIssueEnabled", "notificationBatteryTipsEnabled", "getNotificationBatteryTipsEnabled", "setNotificationBatteryTipsEnabled", "notificationEngineIssueEnabled", "getNotificationEngineIssueEnabled", "setNotificationEngineIssueEnabled", "notificationServiceCheckEnabled", "getNotificationServiceCheckEnabled", "setNotificationServiceCheckEnabled", "notificationLowSocEnabled", "getNotificationLowSocEnabled", "setNotificationLowSocEnabled", "notificationLowFuelEnabled", "getNotificationLowFuelEnabled", "setNotificationLowFuelEnabled", "notificationLowExternalTempEnabled", "getNotificationLowExternalTempEnabled", "setNotificationLowExternalTempEnabled", "", "scheduledAutoReminderIdList", "getScheduledAutoReminderIdList", "()Ljava/util/Set;", "setScheduledAutoReminderIdList", "(Ljava/util/Set;)V", "clockSyncEnabled", "getClockSyncEnabled", "setClockSyncEnabled", "followMeEnabled", "getFollowMeEnabled", "setFollowMeEnabled", "preferredDealer", "getPreferredDealer", "setPreferredDealer", "pmp3PairedDeviceId", "getPmp3PairedDeviceId", "setPmp3PairedDeviceId", "vehicleServiceFirstInstall", "getVehicleServiceFirstInstall", "setVehicleServiceFirstInstall", "backupTutorialScreenShown", "getBackupTutorialScreenShown", "setBackupTutorialScreenShown", "restoreTutorialScreenShown", "getRestoreTutorialScreenShown", "setRestoreTutorialScreenShown", "restoreRemindPopUpShown", "getRestoreRemindPopUpShown", "setRestoreRemindPopUpShown", "sosAuthToken", "getSosAuthToken", "setSosAuthToken", "sosUserProfile", "getSosUserProfile", "setSosUserProfile", "createUpdateSOSProfileFail", "getCreateUpdateSOSProfileFail", "setCreateUpdateSOSProfileFail", "sosTutorialScreenShown", "getSosTutorialScreenShown", "setSosTutorialScreenShown", "isHanaOnDemandFirstInstallation", "setHanaOnDemandFirstInstallation", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PersistentPreferences extends BasePreferenceManager {
    public static final PersistentPreferences INSTANCE = new PersistentPreferences();
    private static final String KEY_ALTITUDE_UNIT = "ALTITUDE_UNIT";
    private static final String KEY_BACKUP_TUTORIAL_SCREEN_SHOWN = "BACKUP_TUTORIAL_SCREEN_SHOWN";
    private static final String KEY_CORNER_BY_CORNER_LOG_ENABLED = "KEY_CORNER_BY_CORNER_LOG_ENABLED";
    private static final String KEY_CORNER_BY_CORNER_MANUAL_SHOWN = "KEY_CORNER_BY_CORNER_MANUAL_SHOWN";
    private static final String KEY_CORNER_BY_CORNER_TOKEN = "KEY_CORNER_BY_CORNER_TOKEN";
    private static final String KEY_CREATE_UPDATE_SOS_USER_PROFILE_FAIL = "KEY_CREATE_UPDATE_SOS_USER_PROFILE_FAIL";
    private static final String KEY_CURRENT_COUNTRY_CODE = "CURRENT_COUNTRY_CODE";
    private static final String KEY_CURRENT_FIREBASE_DEVICE_TOKEN = "CURRENT_FIREBASE_DEVICE_TOKEN";
    private static final String KEY_CURRENT_GIGYA_UID = "CURRENT_USER";
    private static final String KEY_DISTANCE_UNIT = "DISTANCE_UNIT";
    private static final String KEY_ENERGY_CONSUMPTION_UNIT = "ENERGY_CONSUMPTION_UNIT";
    private static final String KEY_FUEL_CONSUMPTION_UNIT = "FUEL_CONSUMPTION_UNIT";
    private static final String KEY_GPX_ROUTE_IS_LIST_VIEW = "KEY_GPX_ROUTE_IS_LIST_VIEW";
    private static final String KEY_HYBRIS_FIRST_INSTALLATION_KEY = "hybrisFirstInstallation";
    private static final String KEY_IDMODELV = "KEY_IDMODELV";
    private static final String KEY_IS_FIRST_NAV_SETUP_OF_SESSION = "IS_FIRST_NAV_SETUP_OF_SESSION";
    private static final String KEY_IS_HANA_ON_DEMAND_FIRST_INSTALLATION = "hanaOnDemandFirstInstallation";
    private static final String KEY_IS_NAVI_FIRST_ACCESS = "isNavigatorFirstAccess";
    private static final String KEY_LAST_POSITION_LATITUDE = "LAST_POSITION_LATITUDE";
    private static final String KEY_LAST_POSITION_LONGITUDE = "LAST_POSITION_LONGITUDE";
    private static final String KEY_LAST_POSITION_TIME = "LAST_POSITION_TIME";
    private static final String KEY_LAST_TRIP_IS_GPX_ROUTE = "KEY_LAST_TRIP_IS_GPX_ROUTE";
    private static final String KEY_LOCK_UNLOCK_TOKEN = "KEY_LOCK_UNLOCK_TOKEN";
    private static final String KEY_LOCK_UNLOCK_WIDGET_DISMISS = "KEY_LOCK_UNLOCK_WIDGET_DISMISS";
    private static final String KEY_NAVI_BATTERY_OPTIMIZATIONS = "NAVI_BATTERY_OPTIMIZATIONS";
    private static final String KEY_PMP2_SOFTWARE_VERSION = "KEY_PMP2_SOFTWARE_VERSION";
    private static final String KEY_PMP3_PAIRED_DEVICE_ID = "PairedDeviceId";
    private static final String KEY_PREFERRED_DEALER = "DEALER_PREFERRED_DEALER";
    private static final String KEY_RESTORE_REMIND_POPUP_SHOWN = "KEY_RESTORE_REMIND_POPUP_SHOWN";
    private static final String KEY_RESTORE_TUTORIAL_SCREEN_SHOWN = "KEY_RESTORE_TUTORIAL_SCREEN_SHOWN";
    private static final String KEY_SCHEDULED_AUTOREMINDER_ID_LIST = "SCHEDULED_AUTOREMINDER_ID_LIST";
    private static final String KEY_SMART_RANGE_TUTORIAL = "HAS_SMART_RANGE_TUTORIAL_DISPLAYED";
    private static final String KEY_SOS_AUTH_TOKEN = "SOS_AUTH_TOKEN";
    private static final String KEY_SOS_TUTORIAL_SCREEN_SHOWN = "SOS_TUTORIAL_SCREEN_SHOWN";
    private static final String KEY_SOS_USER_PROFILE = "SOS_USER_PROFILE";
    private static final String KEY_SPEED_UNIT = "SPEED_UNIT";
    private static final String KEY_TEMPERATURE_UNIT = "TEMPERATURE_UNIT";
    private static final String KEY_VEHICLE_FEATURES_STATUS = "KEY_VEHICLE_FEATURES_STATUS";
    private static final String KEY_VEHICLE_SERVICE_FIRST_INSTALLATION = "VEHICLE_SERVICE_FIRST_INSTALLATION";
    private static final String KEY_VOLUME_UNIT = "VOLUME_UNIT";
    private static Context appContext;
    public static SharedPreferences preferences;
    private static Resources resources;

    private PersistentPreferences() {
    }

    @Override // com.appdoit.utils.preferences.BasePreferenceManager
    public SharedPreferences getPreferences() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException(GigyaDefinitions.AccountIncludes.PREFERENCES);
        return null;
    }

    public void setPreferences(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        preferences = sharedPreferences;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        appContext = applicationContext;
        Resources resources2 = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        resources = resources2;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        setPreferences(defaultSharedPreferences);
        PreferenceManager.setDefaultValues(context, R.xml.navigator_settings_preferences, false);
        PreferenceManager.setDefaultValues(context, R.xml.user_settings_preferences, false);
        PreferenceManager.setDefaultValues(context, R.xml.notification_settings_preferences, false);
        PreferenceManager.setDefaultValues(context, R.xml.trip_recording_preferences, false);
        PreferenceManager.setDefaultValues(context, R.xml.secure_driving_preferences, false);
    }

    public final boolean getHybrisFirstInstallation() {
        return getBooleanPreference(KEY_HYBRIS_FIRST_INSTALLATION_KEY, true);
    }

    public final void setHybrisFirstInstallation(boolean z) {
        setBooleanPreference(KEY_HYBRIS_FIRST_INSTALLATION_KEY, z);
    }

    public final boolean getLockUnlockWidgetDismiss() {
        return getBooleanPreference(getUserId() + "_" + getVin() + "_KEY_LOCK_UNLOCK_WIDGET_DISMISS", false);
    }

    public final void setLockUnlockWidgetDismiss(boolean z) {
        setBooleanPreference(getUserId() + "_" + getVin() + "_KEY_LOCK_UNLOCK_WIDGET_DISMISS", z);
    }

    private final String getUserId() {
        String id;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        return (currentUser == null || (id = currentUser.getId()) == null) ? "" : id;
    }

    private final String getVin() {
        String realVin;
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        return (associatedVehicle == null || (realVin = associatedVehicle.getRealVin()) == null) ? "" : realVin;
    }

    public final String getLockUnlockToken() {
        return getStringPreference(KEY_LOCK_UNLOCK_TOKEN, "");
    }

    public final void setLockUnlockToken(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setStringPreference(KEY_LOCK_UNLOCK_TOKEN, value);
    }

    public final String getCornerByCornerToken() {
        return getStringPreference(KEY_CORNER_BY_CORNER_TOKEN, "");
    }

    public final void setCornerByCornerToken(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setStringPreference(KEY_CORNER_BY_CORNER_TOKEN, value);
    }

    public final boolean getCornerByCornerLogEnabled() {
        return getBooleanPreference(KEY_CORNER_BY_CORNER_LOG_ENABLED, false);
    }

    public final void setCornerByCornerLogEnabled(boolean z) {
        setBooleanPreference(KEY_CORNER_BY_CORNER_LOG_ENABLED, z);
    }

    public final boolean getCornerByCornerManualShown() {
        return getBooleanPreference(KEY_CORNER_BY_CORNER_MANUAL_SHOWN, false);
    }

    public final void setCornerByCornerManualShown(boolean z) {
        setBooleanPreference(KEY_CORNER_BY_CORNER_MANUAL_SHOWN, z);
    }

    public final String getPmp2SoftwareVersion() {
        return getStringPreference(KEY_PMP2_SOFTWARE_VERSION, "");
    }

    public final void setPmp2SoftwareVersion(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setStringPreference(KEY_PMP2_SOFTWARE_VERSION, value);
    }

    public final String getIdmodelv() {
        return getStringPreference(KEY_IDMODELV, "");
    }

    public final void setIdmodelv(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setStringPreference(KEY_IDMODELV, value);
    }

    public final String getUserUid() {
        return getStringPreference(KEY_CURRENT_GIGYA_UID);
    }

    public final void setUserUid(String str) {
        setStringPreference(KEY_CURRENT_GIGYA_UID, str);
    }

    public final String getFirebaseDeviceToken() {
        return getStringPreference(KEY_CURRENT_FIREBASE_DEVICE_TOKEN);
    }

    public final void setFirebaseDeviceToken(String str) {
        setStringPreference(KEY_CURRENT_FIREBASE_DEVICE_TOKEN, str);
    }

    public final String getCountryCode() {
        return getStringPreference(KEY_CURRENT_COUNTRY_CODE);
    }

    public final void setCountryCode(String str) {
        setStringPreference(KEY_CURRENT_COUNTRY_CODE, str);
    }

    public final boolean isSecureDrivingEnabled() {
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_SECURE_DRIVING);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return getBooleanPreference(string, resources3.getBoolean(R.bool.KEY_PREF_SECURE_DRIVING_default));
    }

    public final void setSecureDrivingEnabled(boolean z) {
        Resources resources2 = resources;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_SECURE_DRIVING);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean isTripRecordingEnabled() {
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_TRIP_RECORDING);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return getBooleanPreference(string, resources3.getBoolean(R.bool.KEY_PREF_TRIP_RECORDING_default));
    }

    public final void setTripRecordingEnabled(boolean z) {
        Resources resources2 = resources;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_TRIP_RECORDING);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean isStartStopNaviEnabled() {
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_START_STOP_NAVI);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return getBooleanPreference(string, resources3.getBoolean(R.bool.KEY_PREF_START_STOP_NAVI_default));
    }

    public final void setStartStopNaviEnabled(boolean z) {
        Resources resources2 = resources;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_START_STOP_NAVI);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean isLastTripGPXRoute() {
        return getBooleanPreference(KEY_LAST_TRIP_IS_GPX_ROUTE, false);
    }

    public final void setLastTripGPXRoute(boolean z) {
        setBooleanPreference(KEY_LAST_TRIP_IS_GPX_ROUTE, z);
    }

    public final boolean isGPXRouteListView() {
        return getBooleanPreference(KEY_GPX_ROUTE_IS_LIST_VIEW, true);
    }

    public final void setGPXRouteListView(boolean z) {
        setBooleanPreference(KEY_GPX_ROUTE_IS_LIST_VIEW, z);
    }

    public final double getLastPositionLatitude() {
        return getDoublePreference(KEY_LAST_POSITION_LATITUDE, -1.0d);
    }

    public final void setLastPositionLatitude(double d) {
        setDoublePreference(KEY_LAST_POSITION_LATITUDE, d);
    }

    public final double getLastPositionLongitude() {
        return getDoublePreference(KEY_LAST_POSITION_LONGITUDE, -1.0d);
    }

    public final void setLastPositionLongitude(double d) {
        setDoublePreference(KEY_LAST_POSITION_LONGITUDE, d);
    }

    public final long getLastPositionTimeMillis() {
        return getLongPreference(KEY_LAST_POSITION_TIME, -1L);
    }

    public final void setLastPositionTimeMillis(long j) {
        setLongPreference(KEY_LAST_POSITION_TIME, j);
    }

    public final void clearAllPreferences() {
        String countryCode = getCountryCode();
        String firebaseDeviceToken = getFirebaseDeviceToken();
        boolean vehicleServiceFirstInstall = getVehicleServiceFirstInstall();
        boolean backupTutorialScreenShown = getBackupTutorialScreenShown();
        boolean restoreTutorialScreenShown = getRestoreTutorialScreenShown();
        Locale navigationLanguage = it.dtales.aprilia.navigator.preferences.PersistentPreferences.INSTANCE.getNavigationLanguage();
        String pmp3PairedDeviceId = getPmp3PairedDeviceId();
        boolean sosTutorialScreenShown = getSosTutorialScreenShown();
        boolean zIsHanaOnDemandFirstInstallation = isHanaOnDemandFirstInstallation();
        clearAll();
        setCountryCode(countryCode);
        setFirebaseDeviceToken(firebaseDeviceToken);
        setVehicleServiceFirstInstall(vehicleServiceFirstInstall);
        setBackupTutorialScreenShown(backupTutorialScreenShown);
        setRestoreTutorialScreenShown(restoreTutorialScreenShown);
        setPmp3PairedDeviceId(pmp3PairedDeviceId);
        setSosTutorialScreenShown(sosTutorialScreenShown);
        it.dtales.aprilia.navigator.preferences.PersistentPreferences.INSTANCE.setNavigationLanguage(navigationLanguage);
        setHanaOnDemandFirstInstallation(zIsHanaOnDemandFirstInstallation);
    }

    public final boolean isMetricUnitAppSetting() {
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_DISTANCE_UNIT);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        String string2 = resources3.getString(R.string.KEY_PREF_DISTANCE_UNIT_default);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return Intrinsics.areEqual(getStringPreference(string, string2), AppEventsConstants.EVENT_PARAM_VALUE_YES);
    }

    public final void setMetricUnitAppSetting(boolean z) {
        String str;
        Resources resources2 = null;
        if (z) {
            Resources resources3 = resources;
            if (resources3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resources");
                resources3 = null;
            }
            str = resources3.getStringArray(R.array.user_settings_distance_unit_list_values)[0];
        } else {
            Resources resources4 = resources;
            if (resources4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resources");
                resources4 = null;
            }
            str = resources4.getStringArray(R.array.user_settings_distance_unit_list_values)[1];
        }
        Resources resources5 = resources;
        if (resources5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources2 = resources5;
        }
        String string = resources2.getString(R.string.KEY_PREF_DISTANCE_UNIT);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setStringPreference(string, str);
    }

    public final boolean isCelsiusUnitAppSetting() {
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.KEY_PREF_TEMPERATURE_UNIT);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        String string2 = resources3.getString(R.string.KEY_PREF_TEMPERATURE_UNIT_default);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return Intrinsics.areEqual(getStringPreference(string, string2), AppEventsConstants.EVENT_PARAM_VALUE_YES);
    }

    public final void setCelsiusUnitAppSetting(boolean z) {
        String str;
        Resources resources2 = null;
        if (z) {
            Resources resources3 = resources;
            if (resources3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resources");
                resources3 = null;
            }
            str = resources3.getStringArray(R.array.user_settings_temperature_unit_list_values)[0];
        } else {
            Resources resources4 = resources;
            if (resources4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resources");
                resources4 = null;
            }
            str = resources4.getStringArray(R.array.user_settings_temperature_unit_list_values)[1];
        }
        Resources resources5 = resources;
        if (resources5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources2 = resources5;
        }
        String string = resources2.getString(R.string.KEY_PREF_TEMPERATURE_UNIT);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setStringPreference(string, str);
    }

    public final DistanceUnit getDistanceUnit() {
        try {
            return DistanceUnit.valueOf(getStringPreference(KEY_DISTANCE_UNIT, ""));
        } catch (IllegalArgumentException unused) {
            return DistanceUnit.METRIC;
        }
    }

    public final void setDistanceUnit(DistanceUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        setStringPreference(KEY_DISTANCE_UNIT, unit.name());
    }

    public final VolumeUnit getVolumeUnit() {
        try {
            return VolumeUnit.valueOf(getStringPreference(KEY_VOLUME_UNIT, ""));
        } catch (IllegalArgumentException unused) {
            return VolumeUnit.METRIC;
        }
    }

    public final void setVolumeUnit(VolumeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        setStringPreference(KEY_VOLUME_UNIT, unit.name());
    }

    public final FuelConsumptionUnit getFuelConsumptionUnit() {
        try {
            return FuelConsumptionUnit.valueOf(getStringPreference(KEY_FUEL_CONSUMPTION_UNIT, ""));
        } catch (IllegalArgumentException unused) {
            return FuelConsumptionUnit.METRIC;
        }
    }

    public final void setFuelConsumptionUnit(FuelConsumptionUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        setStringPreference(KEY_FUEL_CONSUMPTION_UNIT, unit.name());
    }

    public final EnergyConsumptionUnit getEnergyConsumptionUnit() {
        try {
            return EnergyConsumptionUnit.valueOf(getStringPreference(KEY_ENERGY_CONSUMPTION_UNIT, ""));
        } catch (IllegalArgumentException unused) {
            return EnergyConsumptionUnit.METRIC;
        }
    }

    public final void setEnergyConsumptionUnit(EnergyConsumptionUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        setStringPreference(KEY_ENERGY_CONSUMPTION_UNIT, unit.name());
    }

    public final SpeedUnit getSpeedUnit() {
        try {
            return SpeedUnit.valueOf(getStringPreference(KEY_SPEED_UNIT, ""));
        } catch (IllegalArgumentException unused) {
            return SpeedUnit.METRIC;
        }
    }

    public final void setSpeedUnit(SpeedUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        setStringPreference(KEY_SPEED_UNIT, unit.name());
    }

    public final TemperatureUnit getTemperatureUnit() {
        try {
            return TemperatureUnit.valueOf(getStringPreference(KEY_TEMPERATURE_UNIT, ""));
        } catch (IllegalArgumentException unused) {
            return TemperatureUnit.CELSIUS;
        }
    }

    public final void setTemperatureUnit(TemperatureUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        setStringPreference(KEY_TEMPERATURE_UNIT, unit.name());
    }

    public final AltitudeUnit getAltitudeUnit() {
        try {
            return AltitudeUnit.valueOf(getStringPreference(KEY_ALTITUDE_UNIT, ""));
        } catch (IllegalArgumentException unused) {
            return AltitudeUnit.METRIC;
        }
    }

    public final void setAltitudeUnit(AltitudeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        setStringPreference(KEY_ALTITUDE_UNIT, unit.name());
    }

    public final long getVoiceId() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        return preferences2.getLong(context.getString(R.string.NAVI_PREF_SELECTED_VOICE_ID), -1L);
    }

    public final void setVoiceId(long j) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.NAVI_PREF_SELECTED_VOICE_ID);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setLongPreference(string, j);
    }

    public final String getRouteType() {
        SharedPreferences preferences2 = getPreferences();
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_ROUTE_TYPE);
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        String string2 = preferences2.getString(string, resources3.getString(R.string.NAVI_PREF_ROUTE_TYPE_default));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final boolean getAvoidTollRoutes() {
        SharedPreferences preferences2 = getPreferences();
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_WITH_TOLL_ROUTES);
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return preferences2.getBoolean(string, resources3.getBoolean(R.bool.NAVI_PREF_AVOID_WITH_TOLL_ROUTES_default));
    }

    public final void setAvoidTollRoutes(boolean z) {
        Resources resources2 = resources;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_WITH_TOLL_ROUTES);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getAvoidHighwayRoutes() {
        SharedPreferences preferences2 = getPreferences();
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_WITH_HIGHWAYS_ROUTES);
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return preferences2.getBoolean(string, resources3.getBoolean(R.bool.NAVI_PREF_AVOID_WITH_HIGHWAYS_ROUTES_default));
    }

    public final void setAvoidHighwayRoutes(boolean z) {
        Resources resources2 = resources;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_WITH_HIGHWAYS_ROUTES);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getAvoidTunnelRoutes() {
        SharedPreferences preferences2 = getPreferences();
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_WITH_TUNNELS_ROUTES);
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return preferences2.getBoolean(string, resources3.getBoolean(R.bool.NAVI_PREF_AVOID_WITH_TUNNELS_ROUTES_default));
    }

    public final boolean getAvoidBoatRoutes() {
        SharedPreferences preferences2 = getPreferences();
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_WITH_BOATS_ROUTES);
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return preferences2.getBoolean(string, resources3.getBoolean(R.bool.NAVI_PREF_AVOID_WITH_BOATS_ROUTES_default));
    }

    public final boolean getAvoidDirtRoutes() {
        SharedPreferences preferences2 = getPreferences();
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_DIRT_ROUTES);
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return preferences2.getBoolean(string, resources3.getBoolean(R.bool.NAVI_PREF_AVOID_DIRT_ROUTES_default));
    }

    public final boolean getAvoidUTurns() {
        SharedPreferences preferences2 = getPreferences();
        Resources resources2 = resources;
        Resources resources3 = null;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_U_TURNS);
        Resources resources4 = resources;
        if (resources4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources3 = resources4;
        }
        return preferences2.getBoolean(string, resources3.getBoolean(R.bool.NAVI_PREF_AVOID_U_TURNS_default));
    }

    public final void setAvoidUTurns(boolean z) {
        Resources resources2 = resources;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources2 = null;
        }
        String string = resources2.getString(R.string.NAVI_PREF_AVOID_U_TURNS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean isNaviFirstAccess() {
        return getBooleanPreference(KEY_IS_NAVI_FIRST_ACCESS, true);
    }

    public final void setNaviFirstAccess(boolean z) {
        setBooleanPreference(KEY_IS_NAVI_FIRST_ACCESS, z);
    }

    public final boolean getHasSmartRangeTutorialDisplayed() {
        return getBooleanPreference(KEY_SMART_RANGE_TUTORIAL, false);
    }

    public final void setHasSmartRangeTutorialDisplayed(boolean z) {
        setBooleanPreference(KEY_SMART_RANGE_TUTORIAL, z);
    }

    public final boolean isNavFirstCreateInAppSession() {
        return getBooleanPreference(KEY_IS_FIRST_NAV_SETUP_OF_SESSION, false);
    }

    public final void setNavFirstCreateInAppSession(boolean z) {
        setBooleanPreference(KEY_IS_FIRST_NAV_SETUP_OF_SESSION, z);
    }

    public final boolean isPostponeShowingLicenseWarningDialog() {
        return getBooleanPreference("KEY_POSTPONE_SHOWING_LICENSE_WARNING_DIALOG", false);
    }

    public final void setPostponeShowingLicenseWarningDialog(boolean z) {
        setBooleanPreference("KEY_POSTPONE_SHOWING_LICENSE_WARNING_DIALOG", z);
    }

    public final boolean getNotificationFindMyBikeEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_FIND_MY_BIKE);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_FIND_MY_BIKE_default));
    }

    public final void setNotificationFindMyBikeEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_FIND_MY_BIKE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getNotificationBatteryIssueEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_BATTERY_ISSUE);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_BATTERY_ISSUE_default));
    }

    public final void setNotificationBatteryIssueEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_BATTERY_ISSUE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getNotificationBatteryTipsEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_BATTERY_TIPS);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_BATTERY_TIPS_default));
    }

    public final void setNotificationBatteryTipsEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_BATTERY_TIPS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getNotificationEngineIssueEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_ENGINE_ISSUE);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_ENGINE_ISSUE_default));
    }

    public final void setNotificationEngineIssueEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_ENGINE_ISSUE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getNotificationServiceCheckEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_SERVICE_CHECK);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_SERVICE_CHECK_default));
    }

    public final void setNotificationServiceCheckEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_SERVICE_CHECK);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getNotificationLowSocEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_LOW_SOC);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_LOW_SOC_default));
    }

    public final void setNotificationLowSocEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_LOW_SOC);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getNotificationLowFuelEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_LOW_FUEL);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_LOW_FUEL_default));
    }

    public final void setNotificationLowFuelEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_LOW_FUEL);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final boolean getNotificationLowExternalTempEnabled() {
        SharedPreferences preferences2 = getPreferences();
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_LOW_EXTERNAL_TEMP);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return preferences2.getBoolean(string, context2.getResources().getBoolean(R.bool.KEY_PREF_NOTIFICATION_LOW_EXTERNAL_TEMP_default));
    }

    public final void setNotificationLowExternalTempEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_NOTIFICATION_LOW_EXTERNAL_TEMP);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final Set<String> getScheduledAutoReminderIdList() {
        Set<String> stringSet = getPreferences().getStringSet(KEY_SCHEDULED_AUTOREMINDER_ID_LIST, new HashSet());
        Intrinsics.checkNotNull(stringSet);
        return stringSet;
    }

    public final void setScheduledAutoReminderIdList(Set<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getPreferences().edit().putStringSet(KEY_SCHEDULED_AUTOREMINDER_ID_LIST, value).apply();
    }

    public final boolean getClockSyncEnabled() {
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_CLOCK_SYNC);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return getBooleanPreference(string, context2.getResources().getBoolean(R.bool.KEY_PREF_CLOCK_SYNC_default));
    }

    public final void setClockSyncEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_CLOCK_SYNC);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
        if (z) {
            DataManager.INSTANCE.setClockSyncComplete(false);
        }
    }

    public final boolean getFollowMeEnabled() {
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_FOLLOW_ME);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        return getBooleanPreference(string, context2.getResources().getBoolean(R.bool.KEY_PREF_FOLLOW_ME_default));
    }

    public final void setFollowMeEnabled(boolean z) {
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.KEY_PREF_FOLLOW_ME);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setBooleanPreference(string, z);
    }

    public final String getPreferredDealer() {
        return getStringPreference(KEY_PREFERRED_DEALER, "");
    }

    public final void setPreferredDealer(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setStringPreference(KEY_PREFERRED_DEALER, value);
    }

    public final String getPmp3PairedDeviceId() {
        return getStringPreference(KEY_PMP3_PAIRED_DEVICE_ID);
    }

    public final void setPmp3PairedDeviceId(String str) {
        setStringPreference(KEY_PMP3_PAIRED_DEVICE_ID, str);
    }

    public final boolean getVehicleServiceFirstInstall() {
        return getBooleanPreference(KEY_VEHICLE_SERVICE_FIRST_INSTALLATION, true);
    }

    public final void setVehicleServiceFirstInstall(boolean z) {
        setBooleanPreference(KEY_VEHICLE_SERVICE_FIRST_INSTALLATION, z);
    }

    public final boolean getBackupTutorialScreenShown() {
        return getBooleanPreference(KEY_BACKUP_TUTORIAL_SCREEN_SHOWN, false);
    }

    public final void setBackupTutorialScreenShown(boolean z) {
        setBooleanPreference(KEY_BACKUP_TUTORIAL_SCREEN_SHOWN, z);
    }

    public final boolean getRestoreTutorialScreenShown() {
        return getBooleanPreference(KEY_RESTORE_TUTORIAL_SCREEN_SHOWN, false);
    }

    public final void setRestoreTutorialScreenShown(boolean z) {
        setBooleanPreference(KEY_RESTORE_TUTORIAL_SCREEN_SHOWN, z);
    }

    public final boolean getRestoreRemindPopUpShown() {
        return getBooleanPreference(KEY_RESTORE_REMIND_POPUP_SHOWN, true);
    }

    public final void setRestoreRemindPopUpShown(boolean z) {
        setBooleanPreference(KEY_RESTORE_REMIND_POPUP_SHOWN, z);
    }

    public final String getSosAuthToken() {
        return getStringPreference(KEY_SOS_AUTH_TOKEN);
    }

    public final void setSosAuthToken(String str) {
        setStringPreference(KEY_SOS_AUTH_TOKEN, str);
    }

    public final String getSosUserProfile() {
        return getStringPreference(KEY_SOS_USER_PROFILE);
    }

    public final void setSosUserProfile(String str) {
        setStringPreference(KEY_SOS_USER_PROFILE, str);
    }

    public final boolean getCreateUpdateSOSProfileFail() {
        return getBooleanPreference(KEY_CREATE_UPDATE_SOS_USER_PROFILE_FAIL, false);
    }

    public final void setCreateUpdateSOSProfileFail(boolean z) {
        setBooleanPreference(KEY_CREATE_UPDATE_SOS_USER_PROFILE_FAIL, z);
    }

    public final boolean getSosTutorialScreenShown() {
        return getBooleanPreference(KEY_SOS_TUTORIAL_SCREEN_SHOWN, false);
    }

    public final void setSosTutorialScreenShown(boolean z) {
        setBooleanPreference(KEY_SOS_TUTORIAL_SCREEN_SHOWN, z);
    }

    public final boolean isHanaOnDemandFirstInstallation() {
        return getBooleanPreference(KEY_IS_HANA_ON_DEMAND_FIRST_INSTALLATION, true);
    }

    public final void setHanaOnDemandFirstInstallation(boolean z) {
        setBooleanPreference(KEY_IS_HANA_ON_DEMAND_FIRST_INSTALLATION, z);
    }
}
