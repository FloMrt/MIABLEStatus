package org.apache.olingo.odata2.core.exception;

import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import org.apache.olingo.odata2.api.exception.MessageReference;

/* JADX INFO: loaded from: classes5.dex */
public class MessageService {
    private static final String BUNDLE_NAME = "i18n";
    private static final Map<Locale, MessageService> LOCALE_2_MESSAGE_SERVICE = new HashMap();
    private final Locale requestedLocale;
    private final ResourceBundle resourceBundle;

    private MessageService(Locale locale) {
        this.requestedLocale = locale;
        this.resourceBundle = createResourceBundle(locale);
    }

    private ResourceBundle createResourceBundle(Locale locale) {
        try {
            if (locale == null) {
                throw new IllegalArgumentException("Parameter locale MUST NOT be NULL.");
            }
            return ResourceBundle.getBundle(BUNDLE_NAME, locale);
        } catch (Exception e) {
            return new ResourceBundle() { // from class: org.apache.olingo.odata2.core.exception.MessageService.1
                @Override // java.util.ResourceBundle
                protected Object handleGetObject(String str) {
                    return "MessageService could not be created because of exception '" + e.getClass().getSimpleName() + " with message '" + e.getMessage() + "'.";
                }

                @Override // java.util.ResourceBundle
                public Locale getLocale() {
                    return Locale.ENGLISH;
                }

                @Override // java.util.ResourceBundle
                public Enumeration<String> getKeys() {
                    return (Enumeration) Collections.EMPTY_SET;
                }
            };
        }
    }

    public static class Message {
        private final Locale locale;
        private final String localizedText;

        public Message(Locale locale, String str) {
            this.localizedText = str;
            this.locale = locale;
        }

        public String getText() {
            return this.localizedText;
        }

        public Locale getLocale() {
            return this.locale;
        }

        public String getLang() {
            Locale locale = getLocale();
            if (locale.getCountry().isEmpty()) {
                return locale.getLanguage();
            }
            return locale.getLanguage() + "-" + locale.getCountry();
        }
    }

    public static MessageService getInstance(Locale locale) {
        Map<Locale, MessageService> map = LOCALE_2_MESSAGE_SERVICE;
        MessageService messageService = map.get(locale);
        if (messageService != null) {
            return messageService;
        }
        MessageService messageService2 = new MessageService(locale);
        map.put(locale, messageService2);
        return messageService2;
    }

    public static boolean isLocaleSupported(Locale locale) {
        if (locale == null) {
            return false;
        }
        return getInstance(locale).getLocale().equals(locale);
    }

    public static Locale getSupportedLocale(List<Locale> list) {
        return getSupportedLocale(list, null);
    }

    public static Locale getSupportedLocale(List<Locale> list, Locale locale) {
        for (Locale locale2 : list) {
            if (isLocaleSupported(locale2)) {
                return locale2;
            }
        }
        return locale;
    }

    public static MessageService getInstance(List<Locale> list) {
        MessageService messageService = null;
        for (Locale locale : list) {
            MessageService messageService2 = getInstance(locale);
            if (messageService2.getLocale().equals(locale)) {
                return messageService2;
            }
            messageService = messageService2;
        }
        return messageService;
    }

    public static Message getMessage(Locale locale, MessageReference messageReference) {
        return getMessage(locale, messageReference.getKey(), messageReference.getContent().toArray(new Object[0]));
    }

    public static Message getMessage(Locale locale, String str, Object... objArr) {
        return getInstance(locale).getMessage(str, objArr);
    }

    private Message getMessage(String str, Object... objArr) {
        String string = null;
        try {
            string = this.resourceBundle.getString(str);
            StringBuilder sb = new StringBuilder();
            Formatter formatter = new Formatter(sb, this.requestedLocale);
            formatter.format(string, objArr);
            formatter.close();
            return new Message(getLocale(), sb.toString());
        } catch (MissingFormatArgumentException unused) {
            return new Message(Locale.ENGLISH, "Missing replacement for place holder in message '" + string + "' for following arguments '" + Arrays.toString(objArr) + "'!");
        } catch (MissingResourceException unused2) {
            return new Message(Locale.ENGLISH, "Missing message for key '" + str + "'!");
        }
    }

    public Locale getLocale() {
        return this.resourceBundle.getLocale();
    }

    public Enumeration<String> getKeys() {
        return this.resourceBundle.getKeys();
    }
}
