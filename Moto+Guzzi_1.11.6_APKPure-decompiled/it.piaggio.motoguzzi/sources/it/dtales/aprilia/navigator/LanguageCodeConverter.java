package it.dtales.aprilia.navigator;

import com.here.sdk.core.LanguageCode;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: LanguageCodeConverter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0006R\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lit/dtales/aprilia/navigator/LanguageCodeConverter;", "", "<init>", "()V", "LANGUAGE_CODE_MAP", "", "Lcom/here/sdk/core/LanguageCode;", "Ljava/util/Locale;", "kotlin.jvm.PlatformType", "getLocale", "languageCode", "getLanguageCode", "localeInput", "getLatinLanguageCode", "language", "", "getLanguageName", "getPreferredLanguageCode", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LanguageCodeConverter {
    public static final LanguageCodeConverter INSTANCE = new LanguageCodeConverter();
    private static final Map<LanguageCode, Locale> LANGUAGE_CODE_MAP = MapsKt.mapOf(TuplesKt.to(LanguageCode.EN_US, new Locale("en", "US")), TuplesKt.to(LanguageCode.AF_ZA, new Locale("af", "ZA")), TuplesKt.to(LanguageCode.SQ_AL, new Locale("sq", "AL")), TuplesKt.to(LanguageCode.AM_ET, new Locale("am", "ET")), TuplesKt.to(LanguageCode.AR_SA, new Locale("ar", "SA")), TuplesKt.to(LanguageCode.HY_AM, new Locale("hy", "AM")), TuplesKt.to(LanguageCode.AS_IN, new Locale("as", "IN")), TuplesKt.to(LanguageCode.AZ_LATN_AZ, new Locale("az", "LATN_AZ")), TuplesKt.to(LanguageCode.BN_BD, new Locale("bn", "BD")), TuplesKt.to(LanguageCode.BN_IN, new Locale("bn", "IN")), TuplesKt.to(LanguageCode.EU_ES, new Locale("eu", "ES")), TuplesKt.to(LanguageCode.BE_BY, new Locale("be", "BY")), TuplesKt.to(LanguageCode.BS_LATN_BA, new Locale("bs", "LATN_BA")), TuplesKt.to(LanguageCode.BG_BG, new Locale("bg", "BG")), TuplesKt.to(LanguageCode.CA_ES, new Locale("ca", "ES")), TuplesKt.to(LanguageCode.KU_ARAB, new Locale("ku", "ARAB")), TuplesKt.to(LanguageCode.ZH_CN, new Locale.Builder().setLanguage("zh").setRegion("CN").setScript("Hans").build()), TuplesKt.to(LanguageCode.ZH_HK, new Locale.Builder().setLanguage("zh").setRegion("HK").setScript("Hant").build()), TuplesKt.to(LanguageCode.ZH_TW, new Locale.Builder().setLanguage("zh").setRegion("TW").setScript("Hant").build()), TuplesKt.to(LanguageCode.HR_HR, new Locale("hr", "HR")), TuplesKt.to(LanguageCode.CS_CZ, new Locale("cs", "CZ")), TuplesKt.to(LanguageCode.DA_DK, new Locale("da", "DK")), TuplesKt.to(LanguageCode.PRS_ARAB_AF, new Locale("prs", "ARAB_AF")), TuplesKt.to(LanguageCode.NL_NL, new Locale("nl", "NL")), TuplesKt.to(LanguageCode.NL_BE, new Locale("nl", "BE")), TuplesKt.to(LanguageCode.EN_GB, new Locale("en", "GB")), TuplesKt.to(LanguageCode.ET_EE, new Locale("et", "EE")), TuplesKt.to(LanguageCode.FA_IR, new Locale("fa", "IR")), TuplesKt.to(LanguageCode.FIL_PH, new Locale("fil", "PH")), TuplesKt.to(LanguageCode.FI_FI, new Locale("fi", "FI")), TuplesKt.to(LanguageCode.FR_FR, new Locale("fr", "FR")), TuplesKt.to(LanguageCode.FR_CA, new Locale("fr", "CA")), TuplesKt.to(LanguageCode.GL_ES, new Locale("gl", "ES")), TuplesKt.to(LanguageCode.KA_GE, new Locale("ka", "GE")), TuplesKt.to(LanguageCode.DE_DE, new Locale("de", "DE")), TuplesKt.to(LanguageCode.EL_GR, new Locale("el", "GR")), TuplesKt.to(LanguageCode.GU_IN, new Locale("gu", "IN")), TuplesKt.to(LanguageCode.HA_LATN_NG, new Locale("ha", "LATN_NG")), TuplesKt.to(LanguageCode.HE_IL, new Locale("he", "IL")), TuplesKt.to(LanguageCode.HI_IN, new Locale("hi", "IN")), TuplesKt.to(LanguageCode.HU_HU, new Locale("hu", "HU")), TuplesKt.to(LanguageCode.IS_IS, new Locale("is", "IS")), TuplesKt.to(LanguageCode.IG_LATN_NG, new Locale("ig", "LATN_NG")), TuplesKt.to(LanguageCode.ID_ID, new Locale("id", "ID")), TuplesKt.to(LanguageCode.GA_IE, new Locale("ga", "IE")), TuplesKt.to(LanguageCode.XH, new Locale("xh")), TuplesKt.to(LanguageCode.ZU_ZA, new Locale("zu", "ZA")), TuplesKt.to(LanguageCode.IT_IT, new Locale("it", "IT")), TuplesKt.to(LanguageCode.JA_JP, new Locale("ja", "JP")), TuplesKt.to(LanguageCode.KN_IN, new Locale("kn", "IN")), TuplesKt.to(LanguageCode.KK_KZ, new Locale("kk", "KZ")), TuplesKt.to(LanguageCode.KM_KH, new Locale("km", "KH")), TuplesKt.to(LanguageCode.QUC_LATN_GT, new Locale("quc", "LATN_GT")), TuplesKt.to(LanguageCode.RW_RW, new Locale("rw", "RW")), TuplesKt.to(LanguageCode.SW, new Locale("sw")), TuplesKt.to(LanguageCode.KOK_IN, new Locale("kok", "IN")), TuplesKt.to(LanguageCode.KO_KR, new Locale("ko", "KR")), TuplesKt.to(LanguageCode.KY_CYRL_KG, new Locale("ky", "CYRL_KG")), TuplesKt.to(LanguageCode.LV_LV, new Locale("lv", "LV")), TuplesKt.to(LanguageCode.LT_LT, new Locale("lt", "LT")), TuplesKt.to(LanguageCode.LB_LU, new Locale("lb", "LU")), TuplesKt.to(LanguageCode.MK_MK, new Locale("mk", "MK")), TuplesKt.to(LanguageCode.MS_MY, new Locale("ms", "MY")), TuplesKt.to(LanguageCode.ML_IN, new Locale("ml", "IN")), TuplesKt.to(LanguageCode.MT_MT, new Locale("mt", "MT")), TuplesKt.to(LanguageCode.MI_LATN_NZ, new Locale("mi", "LATN_NZ")), TuplesKt.to(LanguageCode.MR_IN, new Locale("mr", "IN")), TuplesKt.to(LanguageCode.MN_CYRL_MN, new Locale("mn", "CYRL_MN")), TuplesKt.to(LanguageCode.NE_NP, new Locale("ne", "NP")), TuplesKt.to(LanguageCode.NB_NO, new Locale("nb", "NO")), TuplesKt.to(LanguageCode.NN_NO, new Locale("nn", "NO")), TuplesKt.to(LanguageCode.OR_IN, new Locale(Constants.COMBINER_OR, "IN")), TuplesKt.to(LanguageCode.PL_PL, new Locale("pl", "PL")), TuplesKt.to(LanguageCode.PT_BR, new Locale("pt", "BR")), TuplesKt.to(LanguageCode.PT_PT, new Locale("pt", "PT")), TuplesKt.to(LanguageCode.PA_GURU, new Locale("pa", "GURU")), TuplesKt.to(LanguageCode.PA_ARAB, new Locale("pa", "ARAB")), TuplesKt.to(LanguageCode.QU_LATN_PE, new Locale("qu", "LATN_PE")), TuplesKt.to(LanguageCode.RO_RO, new Locale("ro", "RO")), TuplesKt.to(LanguageCode.RU_RU, new Locale("ru", "RU")), TuplesKt.to(LanguageCode.GD_LATN_GB, new Locale("gd", "LATN_GB")), TuplesKt.to(LanguageCode.SR_CYRL_BA, new Locale("sr", "CYRL_BA")), TuplesKt.to(LanguageCode.SR_CYRL_RS, new Locale("sr", "CYRL_RS")), TuplesKt.to(LanguageCode.SR_LATN_RS, new Locale("sr", "LATN_RS")), TuplesKt.to(LanguageCode.NSO_ZA, new Locale("nso", "ZA")), TuplesKt.to(LanguageCode.TN, new Locale("tn")), TuplesKt.to(LanguageCode.SD_ARAB, new Locale("sd", "ARAB")), TuplesKt.to(LanguageCode.SI_LK, new Locale("si", "LK")), TuplesKt.to(LanguageCode.SK_SK, new Locale("sk", "SK")), TuplesKt.to(LanguageCode.SL_SI, new Locale("sl", "SI")), TuplesKt.to(LanguageCode.ES_MX, new Locale("es", "MX")), TuplesKt.to(LanguageCode.ES_ES, new Locale("es", "ES")), TuplesKt.to(LanguageCode.ES_AR, new Locale("es", "AR")), TuplesKt.to(LanguageCode.SV_SE, new Locale("sv", "SE")), TuplesKt.to(LanguageCode.TG_CYRL_TJ, new Locale("tg", "CYRL_TJ")), TuplesKt.to(LanguageCode.TA, new Locale("ta")), TuplesKt.to(LanguageCode.TT_CYRL_RU, new Locale("tt", "CYRL_RU")), TuplesKt.to(LanguageCode.TE_IN, new Locale("te", "IN")), TuplesKt.to(LanguageCode.TH_TH, new Locale("th", "TH")), TuplesKt.to(LanguageCode.TI_ET, new Locale("ti", "ET")), TuplesKt.to(LanguageCode.TR_TR, new Locale("tr", "TR")), TuplesKt.to(LanguageCode.TK_LATN_TM, new Locale("tk", "LATN_TM")), TuplesKt.to(LanguageCode.UK_UA, new Locale("uk", "UA")), TuplesKt.to(LanguageCode.UR, new Locale("ur")), TuplesKt.to(LanguageCode.UG_ARAB, new Locale("ug", "ARAB")), TuplesKt.to(LanguageCode.UZ_CYRL_UZ, new Locale("uz", "CYRL_UZ")), TuplesKt.to(LanguageCode.UZ_LATN_UZ, new Locale("uz", "LATN_UZ")), TuplesKt.to(LanguageCode.CAT_ES, new Locale("cat", "ES")), TuplesKt.to(LanguageCode.VI_VN, new Locale("vi", "VN")), TuplesKt.to(LanguageCode.CY_GB, new Locale("cy", "GB")), TuplesKt.to(LanguageCode.WO_LATN, new Locale("wo", "LATN")), TuplesKt.to(LanguageCode.YO_LATN, new Locale("yo", "LATN")));

    private LanguageCodeConverter() {
    }

    public final Locale getLocale(LanguageCode languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Locale locale = LANGUAGE_CODE_MAP.get(languageCode);
        return locale == null ? new Locale("en", "US") : locale;
    }

    public final LanguageCode getLanguageCode(Locale localeInput) {
        Intrinsics.checkNotNullParameter(localeInput, "localeInput");
        String language = localeInput.getLanguage();
        String country = localeInput.getCountry();
        LanguageCode languageCode = null;
        for (Map.Entry<LanguageCode, Locale> entry : LANGUAGE_CODE_MAP.entrySet()) {
            LanguageCode key = entry.getKey();
            Locale value = entry.getValue();
            if (Intrinsics.areEqual(value.getLanguage(), language)) {
                if (Intrinsics.areEqual(value.getCountry(), country)) {
                    return key;
                }
                if (languageCode == null) {
                    languageCode = key;
                }
            }
        }
        if (languageCode != null) {
            return languageCode;
        }
        Timber.INSTANCE.d("[WARN]: LanguageCode not found. Falling back to enUs.", new Object[0]);
        return LanguageCode.EN_US;
    }

    public final LanguageCode getLatinLanguageCode(LanguageCode languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        if (LanguageCodeConverterKt.isLatin(languageCode)) {
            return languageCode;
        }
        Timber.INSTANCE.d("[WARN]: Non-Latin script or unspecified script not in the Latin list. Defaulting to English.", new Object[0]);
        return LanguageCode.EN_US;
    }

    public final LanguageCode getLanguageCode(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        for (Map.Entry<LanguageCode, Locale> entry : LANGUAGE_CODE_MAP.entrySet()) {
            LanguageCode key = entry.getKey();
            if (Intrinsics.areEqual(language, entry.getValue().getLanguage())) {
                return key;
            }
        }
        Timber.INSTANCE.d("[WARN]: LanguageCode not found. Falling back to enUs.", new Object[0]);
        return LanguageCode.EN_US;
    }

    public final String getLanguageName(LanguageCode languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        String displayLanguage = getLocale(languageCode).getDisplayLanguage();
        Intrinsics.checkNotNullExpressionValue(displayLanguage, "getDisplayLanguage(...)");
        return displayLanguage;
    }

    public final LanguageCode getPreferredLanguageCode() {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return getLanguageCode(locale);
    }
}
