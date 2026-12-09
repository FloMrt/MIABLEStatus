package org.apache.olingo.odata2.api.exception;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MessageReference {
    protected List<Object> content;
    protected final String key;

    private MessageReference(String str) {
        this(str, (List<Object>) null);
    }

    private MessageReference(String str, List<Object> list) {
        this.key = str;
        this.content = list;
    }

    public static MessageReference create(Class<? extends ODataException> cls, String str) {
        return new SimpleMessageReference(cls.getName() + Edm.DELIMITER + str);
    }

    public MessageReference create() {
        return new SingleMessageReference(this.key);
    }

    public String getKey() {
        return this.key;
    }

    public MessageReference addContent(Object... objArr) {
        if (this.content == null) {
            return new SimpleMessageReference(this.key, objArr);
        }
        ArrayList arrayList = new ArrayList(this.content.size() + objArr.length);
        arrayList.addAll(this.content);
        arrayList.addAll(Arrays.asList(objArr));
        return new SimpleMessageReference(this.key, arrayList);
    }

    public List<?> getContent() {
        List<Object> list = this.content;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return Collections.unmodifiableList(list);
    }

    private static class SimpleMessageReference extends MessageReference {
        public SimpleMessageReference(String str) {
            super(str);
        }

        public SimpleMessageReference(String str, List<Object> list) {
            super(str, list);
        }

        public SimpleMessageReference(String str, Object... objArr) {
            super(str, Arrays.asList(objArr));
        }
    }

    private static class SingleMessageReference extends MessageReference {
        public SingleMessageReference(String str) {
            super(str);
        }

        public SingleMessageReference(String str, List<Object> list) {
            super(str, list);
        }

        public SingleMessageReference(String str, Object... objArr) {
            super(str, Arrays.asList(objArr));
        }

        @Override // org.apache.olingo.odata2.api.exception.MessageReference
        public MessageReference addContent(Object... objArr) {
            if (this.content == null) {
                this.content = new ArrayList();
            }
            this.content.addAll(Arrays.asList(objArr));
            return this;
        }
    }

    public int hashCode() {
        String str = this.key;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MessageReference messageReference = (MessageReference) obj;
        String str = this.key;
        if (str == null) {
            if (messageReference.key != null) {
                return false;
            }
        } else if (!str.equals(messageReference.key)) {
            return false;
        }
        return true;
    }

    public MessageReference updateContent(List<?> list, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.addAll(Arrays.asList(objArr));
        return new SimpleMessageReference(this.key, arrayList);
    }
}
