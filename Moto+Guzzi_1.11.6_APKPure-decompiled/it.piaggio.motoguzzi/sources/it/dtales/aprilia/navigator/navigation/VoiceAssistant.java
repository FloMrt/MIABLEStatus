package it.dtales.aprilia.navigator.navigation;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import com.gigya.android.sdk.GigyaDefinitions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: VoiceAssistant.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u0000 (2\u00020\u0001:\u0002'(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\fJ\u0017\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\b\u0010 \u001a\u00020\u0010H\u0002J\u0006\u0010!\u001a\u00020\u0016J\u0006\u0010\"\u001a\u00020\u0016J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u000eH\u0016J\u0006\u0010$\u001a\u00020\u0018J\u000e\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/VoiceAssistant;", "Landroid/speech/tts/TextToSpeech$OnInitListener;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "audioAttributes", "Landroid/media/AudioAttributes;", "kotlin.jvm.PlatformType", "utteranceId", "", "messageId", "", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lit/dtales/aprilia/navigator/navigation/VoiceAssistant$VoiceAssistantListener;", "isLanguageAvailable", "", GigyaDefinitions.AccountProfileExtraFields.LOCALE, "Ljava/util/Locale;", "setLanguage", "", "speak", "speechMessage", "logTTSResponse", "error", "(Ljava/lang/Integer;)V", "handleTtsInitialization", "status", "initTtsEngine", "getDefaultLanguage", "getCurrentLanguage", "onInit", "clearInstance", "addListener", "l", "VoiceAssistantListener", "Companion", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VoiceAssistant implements TextToSpeech.OnInitListener {
    private static final String TAG = "[DEBUG TTS]";
    private static VoiceAssistant instance;
    private final AudioAttributes audioAttributes;
    private final Context context;
    private VoiceAssistantListener listener;
    private int messageId;
    private TextToSpeech textToSpeech;
    private String utteranceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean enabled = true;

    /* JADX INFO: compiled from: VoiceAssistant.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/VoiceAssistant$VoiceAssistantListener;", "", "onInitSuccess", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface VoiceAssistantListener {
        void onInitSuccess();
    }

    public VoiceAssistant(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.audioAttributes = new AudioAttributes.Builder().setUsage(12).setContentType(1).build();
        this.textToSpeech = initTtsEngine();
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean isLanguageAvailable(Locale locale) {
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech = null;
        }
        int iIsLanguageAvailable = textToSpeech.isLanguageAvailable(locale);
        Timber.INSTANCE.d("Locale " + locale + " availability " + iIsLanguageAvailable, new Object[0]);
        return iIsLanguageAvailable >= 0;
    }

    public final void setLanguage(Locale locale) {
        if (locale == null) {
            return;
        }
        Timber.INSTANCE.d("Set tts voice Locale " + locale, new Object[0]);
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech = null;
        }
        logTTSResponse(Integer.valueOf(textToSpeech.setLanguage(locale)));
    }

    public final void speak(String speechMessage) {
        Intrinsics.checkNotNullParameter(speechMessage, "speechMessage");
        if (enabled) {
            Timber.INSTANCE.d("Voice message: " + speechMessage, new Object[0]);
            int i = this.messageId;
            this.messageId = i + 1;
            this.utteranceId = TAG + i;
            final AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(3).setAudioAttributes(this.audioAttributes).setAcceptsDelayedFocusGain(false).setWillPauseWhenDucked(false).build();
            Object systemService = this.context.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            final AudioManager audioManager = (AudioManager) systemService;
            audioManager.requestAudioFocus(audioFocusRequestBuild);
            TextToSpeech textToSpeech = this.textToSpeech;
            if (textToSpeech == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
                textToSpeech = null;
            }
            textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: it.dtales.aprilia.navigator.navigation.VoiceAssistant.speak.1
                @Override // android.speech.tts.UtteranceProgressListener
                public void onError(String uId) {
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onStart(String uId) {
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onDone(String uId) {
                    if (Intrinsics.areEqual(VoiceAssistant.this.utteranceId, uId)) {
                        audioManager.abandonAudioFocusRequest(audioFocusRequestBuild);
                    }
                }
            });
            TextToSpeech textToSpeech2 = this.textToSpeech;
            if (textToSpeech2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
                textToSpeech2 = null;
            }
            int iSpeak = textToSpeech2.speak(speechMessage, 0, null, this.utteranceId);
            if (iSpeak <= -1) {
                Timber.INSTANCE.e("Error when speaking using Android's TextToSpeech: " + iSpeak, new Object[0]);
            }
        }
    }

    private final void logTTSResponse(Integer error) {
        if (error != null && error.intValue() == 0) {
            Timber.INSTANCE.d("Language Available", new Object[0]);
            return;
        }
        if (error != null && error.intValue() == -2) {
            Timber.INSTANCE.e("Language not available", new Object[0]);
            return;
        }
        if (error != null && error.intValue() == 1) {
            Timber.INSTANCE.d("Language is available for the language and country specified by the locale, but not the variant", new Object[0]);
            return;
        }
        if (error != null && error.intValue() == 2) {
            Timber.INSTANCE.d("Language is available exactly as specified by the locale", new Object[0]);
        } else if (error != null && error.intValue() == -1) {
            Timber.INSTANCE.e("Language missing data", new Object[0]);
        }
    }

    private final void handleTtsInitialization(int status) {
        Locale locale;
        if (status == -1) {
            Timber.INSTANCE.d("ERROR: Initialization of Android's TextToSpeech failed.", new Object[0]);
            return;
        }
        if (status != 0) {
            return;
        }
        Timber.INSTANCE.d("SUCCESS: Initialization of Android's TextToSpeech success.", new Object[0]);
        Timber.Companion companion = Timber.INSTANCE;
        TextToSpeech textToSpeech = this.textToSpeech;
        String language = null;
        if (textToSpeech == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech = null;
        }
        companion.d("Available languages: " + textToSpeech.getAvailableLanguages(), new Object[0]);
        Timber.Companion companion2 = Timber.INSTANCE;
        TextToSpeech textToSpeech2 = this.textToSpeech;
        if (textToSpeech2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech2 = null;
        }
        Voice voice = textToSpeech2.getVoice();
        companion2.d("default language: " + (voice != null ? voice.getLocale() : null), new Object[0]);
        Timber.Companion companion3 = Timber.INSTANCE;
        TextToSpeech textToSpeech3 = this.textToSpeech;
        if (textToSpeech3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech3 = null;
        }
        Voice voice2 = textToSpeech3.getVoice();
        if (voice2 != null && (locale = voice2.getLocale()) != null) {
            language = locale.getLanguage();
        }
        companion3.d("default language: " + language, new Object[0]);
    }

    private final TextToSpeech initTtsEngine() {
        boolean z;
        TextToSpeech textToSpeech;
        List<TextToSpeech.EngineInfo> engines = new TextToSpeech(this.context, null).getEngines();
        Timber.INSTANCE.d("Available TTS engines:", new Object[0]);
        Intrinsics.checkNotNull(engines);
        List<TextToSpeech.EngineInfo> list = engines;
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Timber.INSTANCE.d(((TextToSpeech.EngineInfo) it2.next()).name, new Object[0]);
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                }
                if (Intrinsics.areEqual(((TextToSpeech.EngineInfo) it3.next()).name, "com.google.android.tts")) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Timber.INSTANCE.d(z ? "Google TTS is available, using it as the TTS engine." : "Google TTS is not available, using the default TTS engine.", new Object[0]);
        if (z) {
            textToSpeech = new TextToSpeech(this.context, this, "com.google.android.tts");
        } else {
            textToSpeech = new TextToSpeech(this.context, this);
        }
        Timber.INSTANCE.d("Set TTS audio attributes", new Object[0]);
        textToSpeech.setAudioAttributes(this.audioAttributes);
        return textToSpeech;
    }

    public final Locale getDefaultLanguage() {
        Locale locale;
        Timber.Companion companion = Timber.INSTANCE;
        TextToSpeech textToSpeech = this.textToSpeech;
        TextToSpeech textToSpeech2 = null;
        if (textToSpeech == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech = null;
        }
        Voice defaultVoice = textToSpeech.getDefaultVoice();
        companion.d("Default voice language is " + (defaultVoice != null ? defaultVoice.getLocale() : null), new Object[0]);
        TextToSpeech textToSpeech3 = this.textToSpeech;
        if (textToSpeech3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
        } else {
            textToSpeech2 = textToSpeech3;
        }
        Voice defaultVoice2 = textToSpeech2.getDefaultVoice();
        if (defaultVoice2 != null && (locale = defaultVoice2.getLocale()) != null) {
            return locale;
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        return locale2;
    }

    public final Locale getCurrentLanguage() {
        Locale locale;
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech = null;
        }
        Voice voice = textToSpeech.getVoice();
        if (voice != null && (locale = voice.getLocale()) != null) {
            return locale;
        }
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        return locale2;
    }

    /* JADX INFO: compiled from: VoiceAssistant.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/VoiceAssistant$Companion;", "", "<init>", "()V", "TAG", "", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "instance", "Lit/dtales/aprilia/navigator/navigation/VoiceAssistant;", "getSharedInstance", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getEnabled() {
            return VoiceAssistant.enabled;
        }

        public final void setEnabled(boolean z) {
            VoiceAssistant.enabled = z;
        }

        public final VoiceAssistant getSharedInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (VoiceAssistant.instance == null) {
                VoiceAssistant.instance = new VoiceAssistant(context);
            }
            VoiceAssistant voiceAssistant = VoiceAssistant.instance;
            Intrinsics.checkNotNull(voiceAssistant);
            return voiceAssistant;
        }
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int status) {
        VoiceAssistantListener voiceAssistantListener;
        handleTtsInitialization(status);
        if (status != 0 || (voiceAssistantListener = this.listener) == null) {
            return;
        }
        voiceAssistantListener.onInitSuccess();
    }

    public final void clearInstance() {
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textToSpeech");
            textToSpeech = null;
        }
        textToSpeech.shutdown();
        instance = null;
    }

    public final void addListener(VoiceAssistantListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.listener = l;
    }
}
