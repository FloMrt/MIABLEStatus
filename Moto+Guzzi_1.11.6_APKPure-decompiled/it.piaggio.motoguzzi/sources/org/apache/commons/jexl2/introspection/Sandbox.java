package org.apache.commons.jexl2.introspection;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class Sandbox {
    private static final Permissions ALL_WHITE;
    private static final Names WHITE_NAMES;
    private final Map<String, Permissions> sandbox;

    public static abstract class Names {
        public abstract boolean add(String str);

        public boolean alias(String str, String str2) {
            return false;
        }

        public String get(String str) {
            return str;
        }
    }

    public Sandbox() {
        this(new HashMap());
    }

    protected Sandbox(Map<String, Permissions> map) {
        this.sandbox = map;
    }

    public String read(Class<?> cls, String str) {
        return read(cls.getName(), str);
    }

    public String read(String str, String str2) {
        Permissions permissions = this.sandbox.get(str);
        return permissions == null ? str2 : permissions.read().get(str2);
    }

    public String write(Class<?> cls, String str) {
        return write(cls.getName(), str);
    }

    public String write(String str, String str2) {
        Permissions permissions = this.sandbox.get(str);
        return permissions == null ? str2 : permissions.write().get(str2);
    }

    public String execute(Class<?> cls, String str) {
        return execute(cls.getName(), str);
    }

    public String execute(String str, String str2) {
        Permissions permissions = this.sandbox.get(str);
        return permissions == null ? str2 : permissions.execute().get(str2);
    }

    static {
        Names names = new Names() { // from class: org.apache.commons.jexl2.introspection.Sandbox.1
            @Override // org.apache.commons.jexl2.introspection.Sandbox.Names
            public boolean add(String str) {
                return false;
            }
        };
        WHITE_NAMES = names;
        ALL_WHITE = new Permissions(names, names, names);
    }

    public static final class WhiteSet extends Names {
        private Map<String, String> names = null;

        @Override // org.apache.commons.jexl2.introspection.Sandbox.Names
        public boolean add(String str) {
            if (this.names == null) {
                this.names = new HashMap();
            }
            return this.names.put(str, str) == null;
        }

        @Override // org.apache.commons.jexl2.introspection.Sandbox.Names
        public boolean alias(String str, String str2) {
            if (this.names == null) {
                this.names = new HashMap();
            }
            return this.names.put(str2, str) == null;
        }

        @Override // org.apache.commons.jexl2.introspection.Sandbox.Names
        public String get(String str) {
            Map<String, String> map = this.names;
            return map == null ? str : map.get(str);
        }
    }

    public static final class BlackSet extends Names {
        private Set<String> names = null;

        @Override // org.apache.commons.jexl2.introspection.Sandbox.Names
        public boolean add(String str) {
            if (this.names == null) {
                this.names = new HashSet();
            }
            return this.names.add(str);
        }

        @Override // org.apache.commons.jexl2.introspection.Sandbox.Names
        public String get(String str) {
            Set<String> set = this.names;
            if (set == null || set.contains(str)) {
                return null;
            }
            return str;
        }
    }

    public static final class Permissions {
        private final Names execute;
        private final Names read;
        private final Names write;

        Permissions(boolean z, boolean z2, boolean z3) {
            this(z ? new WhiteSet() : new BlackSet(), z2 ? new WhiteSet() : new BlackSet(), z3 ? new WhiteSet() : new BlackSet());
        }

        Permissions(Names names, Names names2, Names names3) {
            this.read = names == null ? Sandbox.WHITE_NAMES : names;
            this.write = names2 == null ? Sandbox.WHITE_NAMES : names2;
            this.execute = names3 == null ? Sandbox.WHITE_NAMES : names3;
        }

        public Permissions read(String... strArr) {
            for (String str : strArr) {
                this.read.add(str);
            }
            return this;
        }

        public Permissions write(String... strArr) {
            for (String str : strArr) {
                this.write.add(str);
            }
            return this;
        }

        public Permissions execute(String... strArr) {
            for (String str : strArr) {
                this.execute.add(str);
            }
            return this;
        }

        public Names read() {
            return this.read;
        }

        public Names write() {
            return this.write;
        }

        public Names execute() {
            return this.execute;
        }
    }

    public Permissions permissions(String str, boolean z, boolean z2, boolean z3) {
        Permissions permissions = new Permissions(z, z2, z3);
        this.sandbox.put(str, permissions);
        return permissions;
    }

    public Permissions white(String str) {
        return permissions(str, true, true, true);
    }

    public Permissions black(String str) {
        return permissions(str, false, false, false);
    }

    public Permissions get(String str) {
        Permissions permissions = this.sandbox.get(str);
        return permissions == null ? ALL_WHITE : permissions;
    }
}
