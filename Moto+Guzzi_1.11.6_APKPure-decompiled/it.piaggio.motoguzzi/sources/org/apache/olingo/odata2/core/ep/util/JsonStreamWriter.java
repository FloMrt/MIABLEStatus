package org.apache.olingo.odata2.core.ep.util;

import java.io.IOException;
import java.io.Writer;
import kotlin.text.Typography;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes5.dex */
public class JsonStreamWriter {
    private final Writer writer;

    public JsonStreamWriter(Writer writer) {
        this.writer = writer;
    }

    public JsonStreamWriter beginObject() throws IOException {
        this.writer.append('{');
        return this;
    }

    public JsonStreamWriter endObject() throws IOException {
        this.writer.append('}');
        return this;
    }

    public JsonStreamWriter beginArray() throws IOException {
        this.writer.append('[');
        return this;
    }

    public JsonStreamWriter endArray() throws IOException {
        this.writer.append(']');
        return this;
    }

    public JsonStreamWriter name(String str) throws IOException {
        this.writer.append(Typography.quote).append((CharSequence) str).append(Typography.quote).append(':');
        return this;
    }

    public JsonStreamWriter unquotedValue(String str) throws IOException {
        Writer writer = this.writer;
        if (str == null) {
            str = "null";
        }
        writer.append((CharSequence) str);
        return this;
    }

    public JsonStreamWriter stringValueRaw(String str) throws IOException {
        if (str == null) {
            this.writer.append((CharSequence) "null");
            return this;
        }
        this.writer.append(Typography.quote).append((CharSequence) str).append(Typography.quote);
        return this;
    }

    public JsonStreamWriter stringValue(String str) throws IOException {
        if (str == null) {
            this.writer.append((CharSequence) "null");
            return this;
        }
        this.writer.append(Typography.quote);
        escape(str);
        this.writer.append(Typography.quote);
        return this;
    }

    public JsonStreamWriter namedStringValueRaw(String str, String str2) throws IOException {
        name(str);
        stringValueRaw(str2);
        return this;
    }

    public JsonStreamWriter namedStringValue(String str, String str2) throws IOException {
        name(str);
        stringValue(str2);
        return this;
    }

    public JsonStreamWriter separator() throws IOException {
        this.writer.append(',');
        return this;
    }

    protected void escape(String str) throws IOException {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\"') {
                if (cCharAt == '\\') {
                    this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append(cCharAt);
                } else {
                    switch (cCharAt) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 11:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            int i2 = cCharAt % 16;
                            this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append('u').append('0').append('0').append(cCharAt >= 16 ? '1' : '0').append((char) ((i2 > 9 ? 65 : 48) + (i2 % 10)));
                            break;
                        case '\b':
                            this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append('b');
                            break;
                        case '\t':
                            this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append('t');
                            break;
                        case '\n':
                            this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append('n');
                            break;
                        case '\f':
                            this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append('f');
                            break;
                        case '\r':
                            this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append('r');
                            break;
                        default:
                            this.writer.append(cCharAt);
                            break;
                    }
                }
            } else {
                this.writer.append(IOUtils.DIR_SEPARATOR_WINDOWS).append(cCharAt);
            }
        }
    }
}
