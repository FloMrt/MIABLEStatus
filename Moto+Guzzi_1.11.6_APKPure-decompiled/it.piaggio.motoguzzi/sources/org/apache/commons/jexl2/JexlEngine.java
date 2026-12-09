package org.apache.commons.jexl2;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.lang.ref.SoftReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.jexl2.introspection.JexlMethod;
import org.apache.commons.jexl2.introspection.Uberspect;
import org.apache.commons.jexl2.introspection.UberspectImpl;
import org.apache.commons.jexl2.parser.ASTArrayAccess;
import org.apache.commons.jexl2.parser.ASTIdentifier;
import org.apache.commons.jexl2.parser.ASTJexlScript;
import org.apache.commons.jexl2.parser.ASTReference;
import org.apache.commons.jexl2.parser.JexlNode;
import org.apache.commons.jexl2.parser.ParseException;
import org.apache.commons.jexl2.parser.Parser;
import org.apache.commons.jexl2.parser.TokenMgrError;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: loaded from: classes5.dex */
public class JexlEngine {
    public static final JexlContext EMPTY_CONTEXT = new JexlContext() { // from class: org.apache.commons.jexl2.JexlEngine.1
        @Override // org.apache.commons.jexl2.JexlContext
        public Object get(String str) {
            return null;
        }

        @Override // org.apache.commons.jexl2.JexlContext
        public boolean has(String str) {
            return false;
        }

        @Override // org.apache.commons.jexl2.JexlContext
        public void set(String str, Object obj) {
            throw new UnsupportedOperationException("Not supported in void context.");
        }
    };
    private static final float LOAD_FACTOR = 0.75f;
    protected final JexlArithmetic arithmetic;
    protected SoftCache<String, ASTJexlScript> cache;
    protected volatile boolean debug;
    protected Map<String, Object> functions;
    protected final Log logger;
    protected final Parser parser;
    protected volatile boolean silent;
    protected final Uberspect uberspect;

    private static final class UberspectHolder {
        private static final Uberspect UBERSPECT = new UberspectImpl(LogFactory.getLog(JexlEngine.class));

        private UberspectHolder() {
        }
    }

    public JexlEngine() {
        this(null, null, null, null);
    }

    public JexlEngine(Uberspect uberspect, JexlArithmetic jexlArithmetic, Map<String, Object> map, Log log) {
        this.parser = new Parser(new StringReader(";"));
        this.silent = false;
        this.debug = true;
        this.functions = Collections.EMPTY_MAP;
        this.cache = null;
        this.uberspect = uberspect == null ? getUberspect(log) : uberspect;
        this.logger = log == null ? LogFactory.getLog(JexlEngine.class) : log;
        this.arithmetic = jexlArithmetic == null ? new JexlArithmetic(true) : jexlArithmetic;
        if (map != null) {
            this.functions = map;
        }
    }

    public static Uberspect getUberspect(Log log) {
        if (log == null || log.equals(LogFactory.getLog(JexlEngine.class))) {
            return UberspectHolder.UBERSPECT;
        }
        return new UberspectImpl(log);
    }

    public Uberspect getUberspect() {
        return this.uberspect;
    }

    public JexlArithmetic getArithmetic() {
        return this.arithmetic;
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public void setSilent(boolean z) {
        this.silent = z;
    }

    public boolean isSilent() {
        return this.silent;
    }

    public void setLenient(boolean z) {
        JexlArithmetic jexlArithmetic = this.arithmetic;
        if (jexlArithmetic instanceof JexlThreadedArithmetic) {
            JexlThreadedArithmetic.setLenient(Boolean.valueOf(z));
        } else {
            jexlArithmetic.setLenient(z);
        }
    }

    public boolean isLenient() {
        return this.arithmetic.isLenient();
    }

    public final void setStrict(boolean z) {
        setLenient(!z);
    }

    public final boolean isStrict() {
        return !isLenient();
    }

    public void setClassLoader(ClassLoader classLoader) {
        this.uberspect.setClassLoader(classLoader);
    }

    public void setCache(int i) {
        synchronized (this.parser) {
            try {
                if (i <= 0) {
                    this.cache = null;
                } else {
                    SoftCache<String, ASTJexlScript> softCache = this.cache;
                    if (softCache == null || softCache.size() != i) {
                        this.cache = new SoftCache<>(i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setFunctions(Map<String, Object> map) {
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        this.functions = map;
    }

    public Map<String, Object> getFunctions() {
        return this.functions;
    }

    protected Expression createExpression(ASTJexlScript aSTJexlScript, String str) {
        return new ExpressionImpl(this, str, aSTJexlScript);
    }

    public Expression createExpression(String str) {
        return createExpression(str, (JexlInfo) null);
    }

    public Expression createExpression(String str, JexlInfo jexlInfo) {
        ASTJexlScript aSTJexlScript = parse(str, jexlInfo, null);
        if (aSTJexlScript.jjtGetNumChildren() > 1) {
            this.logger.warn("The JEXL Expression created will be a reference to the first expression from the supplied script: \"" + str + "\" ");
        }
        return createExpression(aSTJexlScript, str);
    }

    public Script createScript(String str) {
        return createScript(str, null, null);
    }

    @Deprecated
    public Script createScript(String str, JexlInfo jexlInfo) {
        if (str == null) {
            throw new NullPointerException("scriptText is null");
        }
        return createScript(parse(str, jexlInfo), str);
    }

    public Script createScript(String str, String... strArr) {
        return createScript(str, null, strArr);
    }

    public Script createScript(String str, JexlInfo jexlInfo, String[] strArr) {
        if (str == null) {
            throw new NullPointerException("scriptText is null");
        }
        return createScript(parse(str, jexlInfo, new Scope(strArr)), str);
    }

    protected Script createScript(ASTJexlScript aSTJexlScript, String str) {
        return new ExpressionImpl(this, str, aSTJexlScript);
    }

    public Script createScript(File file) throws IOException {
        if (file == null) {
            throw new NullPointerException("scriptFile is null");
        }
        if (!file.canRead()) {
            throw new IOException("Can't read scriptFile (" + file.getCanonicalPath() + Constants.CLOSER);
        }
        return createScript(readerToString(new BufferedReader(new FileReader(file))), this.debug ? createInfo(file.getName(), 0, 0) : null, null);
    }

    public Script createScript(URL url) throws IOException {
        if (url == null) {
            throw new NullPointerException("scriptUrl is null");
        }
        return createScript(readerToString(new BufferedReader(new InputStreamReader(url.openConnection().getInputStream()))), this.debug ? createInfo(url.toString(), 0, 0) : null, null);
    }

    public Object getProperty(Object obj, String str) {
        return getProperty(null, obj, str);
    }

    public Object getProperty(JexlContext jexlContext, Object obj, String str) {
        if (jexlContext == null) {
            jexlContext = EMPTY_CONTEXT;
        }
        StringBuilder sb = new StringBuilder("#0");
        sb.append(str.charAt(0) == '[' ? "" : Edm.DELIMITER);
        sb.append(str);
        sb.append(";");
        String string = sb.toString();
        try {
            try {
                this.parser.ALLOW_REGISTERS = true;
                ASTJexlScript aSTJexlScript = parse(string, null, new Scope("#0"));
                JexlNode jexlNodeJjtGetChild = aSTJexlScript.jjtGetChild(0);
                Interpreter interpreterCreateInterpreter = createInterpreter(jexlContext);
                interpreterCreateInterpreter.setFrame(aSTJexlScript.createFrame(obj));
                Object objJjtAccept = jexlNodeJjtGetChild.jjtAccept(interpreterCreateInterpreter, null);
                this.parser.ALLOW_REGISTERS = false;
                return objJjtAccept;
            } catch (JexlException e) {
                if (this.silent) {
                    this.logger.warn(e.getMessage(), e.getCause());
                    this.parser.ALLOW_REGISTERS = false;
                    return null;
                }
                throw e;
            }
        } catch (Throwable th) {
            this.parser.ALLOW_REGISTERS = false;
            throw th;
        }
    }

    public void setProperty(Object obj, String str, Object obj2) {
        setProperty(null, obj, str, obj2);
    }

    public void setProperty(JexlContext jexlContext, Object obj, String str, Object obj2) {
        if (jexlContext == null) {
            jexlContext = EMPTY_CONTEXT;
        }
        StringBuilder sb = new StringBuilder("#0");
        sb.append(str.charAt(0) == '[' ? "" : Edm.DELIMITER);
        sb.append(str);
        sb.append("=#1;");
        String string = sb.toString();
        try {
            try {
                this.parser.ALLOW_REGISTERS = true;
                ASTJexlScript aSTJexlScript = parse(string, null, new Scope("#0", "#1"));
                JexlNode jexlNodeJjtGetChild = aSTJexlScript.jjtGetChild(0);
                Interpreter interpreterCreateInterpreter = createInterpreter(jexlContext);
                interpreterCreateInterpreter.setFrame(aSTJexlScript.createFrame(obj, obj2));
                jexlNodeJjtGetChild.jjtAccept(interpreterCreateInterpreter, null);
            } catch (JexlException e) {
                if (this.silent) {
                    this.logger.warn(e.getMessage(), e.getCause());
                } else {
                    throw e;
                }
            }
            this.parser.ALLOW_REGISTERS = false;
        } catch (Throwable th) {
            this.parser.ALLOW_REGISTERS = false;
            throw th;
        }
    }

    public Object invokeMethod(Object obj, String str, Object... objArr) {
        JexlException jexlException;
        Object objInvoke;
        JexlInfo jexlInfoDebugInfo = debugInfo();
        try {
            JexlMethod method = this.uberspect.getMethod(obj, str, objArr, jexlInfoDebugInfo);
            if (method == null && this.arithmetic.narrowArguments(objArr)) {
                method = this.uberspect.getMethod(obj, str, objArr, jexlInfoDebugInfo);
            }
            if (method != null) {
                objInvoke = method.invoke(obj, objArr);
                jexlException = null;
            } else {
                jexlException = new JexlException(jexlInfoDebugInfo, "failed finding method " + str);
                objInvoke = null;
            }
            if (jexlException == null) {
                return objInvoke;
            }
            if (this.silent) {
                this.logger.warn(jexlException.getMessage(), jexlException.getCause());
                return null;
            }
            throw jexlException;
        } catch (Exception e) {
            JexlException jexlException2 = new JexlException(jexlInfoDebugInfo, "failed executing method " + str, e);
            if (this.silent) {
                this.logger.warn(jexlException2.getMessage(), jexlException2.getCause());
                return null;
            }
            throw jexlException2;
        }
    }

    public <T> T newInstance(Class<? extends T> cls, Object... objArr) {
        return cls.cast(doCreateInstance(cls, objArr));
    }

    public Object newInstance(String str, Object... objArr) {
        return doCreateInstance(str, objArr);
    }

    protected Object doCreateInstance(Object obj, Object... objArr) {
        Log log;
        String message;
        Throwable cause;
        JexlException jexlException;
        Object objInvoke;
        JexlInfo jexlInfoDebugInfo = debugInfo();
        try {
            JexlMethod constructorMethod = this.uberspect.getConstructorMethod(obj, objArr, jexlInfoDebugInfo);
            if (constructorMethod == null && this.arithmetic.narrowArguments(objArr)) {
                constructorMethod = this.uberspect.getConstructorMethod(obj, objArr, jexlInfoDebugInfo);
            }
            if (constructorMethod != null) {
                objInvoke = constructorMethod.invoke(obj, objArr);
                jexlException = null;
            } else {
                jexlException = new JexlException(jexlInfoDebugInfo, "failed finding constructor for " + obj.toString());
                objInvoke = null;
            }
            if (jexlException == null) {
                return objInvoke;
            }
            if (this.silent) {
                log = this.logger;
                message = jexlException.getMessage();
                cause = jexlException.getCause();
                log.warn(message, cause);
                return null;
            }
            throw jexlException;
        } catch (Exception e) {
            JexlException jexlException2 = new JexlException(jexlInfoDebugInfo, "failed executing constructor for " + obj.toString(), e);
            if (this.silent) {
                log = this.logger;
                message = jexlException2.getMessage();
                cause = jexlException2.getCause();
            } else {
                throw jexlException2;
            }
        }
    }

    protected Interpreter createInterpreter(JexlContext jexlContext) {
        return createInterpreter(jexlContext, isStrict(), isSilent());
    }

    protected Interpreter createInterpreter(JexlContext jexlContext, boolean z, boolean z2) {
        if (jexlContext == null) {
            jexlContext = EMPTY_CONTEXT;
        }
        return new Interpreter(this, jexlContext, z, z2);
    }

    protected class SoftCache<K, V> {
        private SoftReference<Map<K, V>> ref = null;
        private final int size;

        SoftCache(int i) {
            this.size = i;
        }

        int size() {
            return this.size;
        }

        void clear() {
            this.ref = null;
        }

        Set<Map.Entry<K, V>> entrySet() {
            SoftReference<Map<K, V>> softReference = this.ref;
            Map<K, V> map = softReference != null ? softReference.get() : null;
            return map != null ? map.entrySet() : Collections.EMPTY_SET;
        }

        V get(K k) {
            SoftReference<Map<K, V>> softReference = this.ref;
            Map<K, V> map = softReference != null ? softReference.get() : null;
            if (map != null) {
                return map.get(k);
            }
            return null;
        }

        void put(K k, V v) {
            SoftReference<Map<K, V>> softReference = this.ref;
            Map<K, V> mapCreateCache = softReference != null ? softReference.get() : null;
            if (mapCreateCache == null) {
                mapCreateCache = JexlEngine.this.createCache(this.size);
                this.ref = new SoftReference<>(mapCreateCache);
            }
            mapCreateCache.put(k, v);
        }
    }

    protected <K, V> Map<K, V> createCache(final int i) {
        return new LinkedHashMap<K, V>(i, 0.75f, true) { // from class: org.apache.commons.jexl2.JexlEngine.2
            private static final long serialVersionUID = 1;

            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
                return size() > i;
            }
        };
    }

    public void clearCache() {
        synchronized (this.parser) {
            this.cache.clear();
        }
    }

    public Set<List<String>> getVariables(Script script) {
        if (script instanceof ExpressionImpl) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            getVariables(((ExpressionImpl) script).script, linkedHashSet, null);
            return linkedHashSet;
        }
        return Collections.EMPTY_SET;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    protected void getVariables(JexlNode jexlNode, Set<List<String>> set, List<String> list) {
        boolean z = jexlNode instanceof ASTArrayAccess;
        boolean z2 = jexlNode instanceof ASTReference;
        int iJjtGetNumChildren = jexlNode.jjtGetNumChildren();
        if (!z && !z2) {
            for (int i = 0; i < iJjtGetNumChildren; i++) {
                getVariables(jexlNode.jjtGetChild(i), set, null);
            }
            return;
        }
        List<String> arrayList = list != null ? list : new ArrayList<>();
        boolean z3 = true;
        for (int i2 = 0; i2 < iJjtGetNumChildren; i2++) {
            JexlNode jexlNodeJjtGetChild = jexlNode.jjtGetChild(i2);
            if (z) {
                if ((jexlNodeJjtGetChild instanceof ASTReference) && jexlNodeJjtGetChild.jjtGetNumChildren() == 1) {
                    JexlNode jexlNodeJjtGetChild2 = jexlNodeJjtGetChild.jjtGetChild(0);
                    if (z3 && jexlNodeJjtGetChild2.isConstant()) {
                        String str = jexlNodeJjtGetChild2.image;
                        if (str == null) {
                            arrayList.add(new Debugger().data(jexlNodeJjtGetChild2));
                        } else {
                            arrayList.add(str);
                        }
                    } else if (jexlNodeJjtGetChild2 instanceof ASTIdentifier) {
                        if (((ASTIdentifier) jexlNodeJjtGetChild2).getRegister() < 0) {
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(jexlNodeJjtGetChild2.image);
                            set.add(arrayList2);
                        }
                        arrayList = new ArrayList<>();
                        z3 = false;
                    }
                } else if (jexlNodeJjtGetChild instanceof ASTIdentifier) {
                    if (i2 == 0 && ((ASTIdentifier) jexlNodeJjtGetChild).getRegister() < 0) {
                        arrayList.add(jexlNodeJjtGetChild.image);
                    }
                } else {
                    getVariables(jexlNodeJjtGetChild, set, arrayList);
                }
            } else if (jexlNodeJjtGetChild instanceof ASTIdentifier) {
                if (((ASTIdentifier) jexlNodeJjtGetChild).getRegister() < 0) {
                    arrayList.add(jexlNodeJjtGetChild.image);
                }
            } else {
                getVariables(jexlNodeJjtGetChild, set, arrayList);
            }
        }
        if (arrayList.isEmpty() || arrayList == list) {
            return;
        }
        set.add(arrayList);
    }

    protected String[] getParameters(Script script) {
        if (script instanceof ExpressionImpl) {
            return ((ExpressionImpl) script).getParameters();
        }
        return new String[0];
    }

    protected String[] getLocalVariables(Script script) {
        if (script instanceof ExpressionImpl) {
            return ((ExpressionImpl) script).getLocalVariables();
        }
        return new String[0];
    }

    public static final class Scope {
        private Map<String, Integer> namedRegisters;
        private final int parms;

        public Scope(String... strArr) {
            this.namedRegisters = null;
            if (strArr != null) {
                this.parms = strArr.length;
                this.namedRegisters = new LinkedHashMap();
                for (int i = 0; i < this.parms; i++) {
                    this.namedRegisters.put(strArr[i], Integer.valueOf(i));
                }
                return;
            }
            this.parms = 0;
        }

        public int hashCode() {
            Map<String, Integer> map = this.namedRegisters;
            if (map == null) {
                return 0;
            }
            return this.parms ^ map.hashCode();
        }

        public boolean equals(Object obj) {
            return (obj instanceof Scope) && equals((Scope) obj);
        }

        public boolean equals(Scope scope) {
            if (this == scope) {
                return true;
            }
            if (scope == null || this.parms != scope.parms) {
                return false;
            }
            Map<String, Integer> map = this.namedRegisters;
            if (map == null) {
                return scope.namedRegisters == null;
            }
            return map.equals(scope.namedRegisters);
        }

        public Integer getRegister(String str) {
            Map<String, Integer> map = this.namedRegisters;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }

        public Integer declareVariable(String str) {
            if (this.namedRegisters == null) {
                this.namedRegisters = new LinkedHashMap();
            }
            Integer num = this.namedRegisters.get(str);
            if (num != null) {
                return num;
            }
            Integer numValueOf = Integer.valueOf(this.namedRegisters.size());
            this.namedRegisters.put(str, numValueOf);
            return numValueOf;
        }

        public Frame createFrame(Object... objArr) {
            Map<String, Integer> map = this.namedRegisters;
            if (map == null) {
                return null;
            }
            Object[] objArr2 = new Object[map.size()];
            if (objArr != null) {
                System.arraycopy(objArr, 0, objArr2, 0, Math.min(this.parms, objArr.length));
            }
            return new Frame(objArr2, (String[]) this.namedRegisters.keySet().toArray(new String[0]));
        }

        public int getArgCount() {
            return this.parms;
        }

        public String[] getRegisters() {
            Map<String, Integer> map = this.namedRegisters;
            return map != null ? (String[]) map.keySet().toArray(new String[0]) : new String[0];
        }

        public String[] getParameters() {
            int i;
            Map<String, Integer> map = this.namedRegisters;
            if (map == null || (i = this.parms) <= 0) {
                return null;
            }
            String[] strArr = new String[i];
            int i2 = 0;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getValue().intValue() < this.parms) {
                    strArr[i2] = entry.getKey();
                    i2++;
                }
            }
            return strArr;
        }

        public String[] getLocalVariables() {
            int i;
            Map<String, Integer> map = this.namedRegisters;
            if (map == null || (i = this.parms) <= 0) {
                return null;
            }
            String[] strArr = new String[i];
            int i2 = 0;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getValue().intValue() >= this.parms) {
                    strArr[i2] = entry.getKey();
                    i2++;
                }
            }
            return strArr;
        }
    }

    public static final class Frame {
        private String[] parameters;
        private Object[] registers;

        Frame(Object[] objArr, String[] strArr) {
            this.registers = objArr;
            this.parameters = strArr;
        }

        public Object[] getRegisters() {
            return this.registers;
        }

        public String[] getParameters() {
            return this.parameters;
        }
    }

    @Deprecated
    protected ASTJexlScript parse(CharSequence charSequence, JexlInfo jexlInfo) {
        return parse(charSequence, jexlInfo, null);
    }

    protected ASTJexlScript parse(CharSequence charSequence, JexlInfo jexlInfo, Scope scope) {
        JexlInfo jexlInfo2;
        JexlInfo jexlInfo3;
        JexlInfo jexlInfoDebugInfo;
        ASTJexlScript aSTJexlScript;
        Scope scope2;
        String strCleanExpression = cleanExpression(charSequence);
        synchronized (this.parser) {
            SoftCache<String, ASTJexlScript> softCache = this.cache;
            if (softCache != null && (aSTJexlScript = softCache.get(strCleanExpression)) != null && (((scope2 = aSTJexlScript.getScope()) == null && scope == null) || (scope2 != null && scope2.equals(scope)))) {
                return aSTJexlScript;
            }
            try {
                try {
                    StringReader stringReader = new StringReader(strCleanExpression);
                    if (jexlInfo == null) {
                        jexlInfoDebugInfo = debugInfo();
                    } else {
                        jexlInfoDebugInfo = jexlInfo.debugInfo();
                    }
                    try {
                        this.parser.setFrame(scope);
                        ASTJexlScript aSTJexlScript2 = this.parser.parse(stringReader, jexlInfoDebugInfo);
                        Scope frame = this.parser.getFrame();
                        if (frame != null) {
                            aSTJexlScript2.setScope(frame);
                        }
                        SoftCache<String, ASTJexlScript> softCache2 = this.cache;
                        if (softCache2 != null) {
                            softCache2.put(strCleanExpression, aSTJexlScript2);
                        }
                        this.parser.setFrame(null);
                        return aSTJexlScript2;
                    } catch (ParseException e) {
                        jexlInfo3 = jexlInfoDebugInfo;
                        e = e;
                        throw new JexlException.Parsing(jexlInfo3, charSequence, e);
                    } catch (TokenMgrError e2) {
                        jexlInfo2 = jexlInfoDebugInfo;
                        e = e2;
                        throw new JexlException.Tokenization(jexlInfo2, charSequence, e);
                    }
                } catch (Throwable th) {
                    this.parser.setFrame(null);
                    throw th;
                }
            } catch (ParseException e3) {
                e = e3;
                jexlInfo3 = null;
            } catch (TokenMgrError e4) {
                e = e4;
                jexlInfo2 = null;
            }
        }
    }

    protected JexlInfo createInfo(String str, int i, int i2) {
        return new DebugInfo(str, i, i2);
    }

    protected JexlInfo debugInfo() {
        StackTraceElement stackTraceElement;
        if (this.debug) {
            Throwable th = new Throwable();
            th.fillInStackTrace();
            StackTraceElement[] stackTrace = th.getStackTrace();
            Class<?> cls = getClass();
            int i = 1;
            while (true) {
                if (i >= stackTrace.length) {
                    stackTraceElement = null;
                    break;
                }
                stackTraceElement = stackTrace[i];
                String className = stackTraceElement.getClassName();
                if (!className.equals(cls.getName())) {
                    cls = JexlEngine.class;
                    if (!className.equals(cls.getName())) {
                        if (!className.equals(UnifiedJEXL.class.getName())) {
                            break;
                        }
                        cls = UnifiedJEXL.class;
                    } else {
                        continue;
                    }
                }
                i++;
            }
            if (stackTraceElement != null) {
                return createInfo(stackTraceElement.getClassName() + Edm.DELIMITER + stackTraceElement.getMethodName(), stackTraceElement.getLineNumber(), 0).debugInfo();
            }
        }
        return null;
    }

    public static String cleanExpression(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        int length = charSequence.length();
        if (length > 0) {
            int i = 0;
            while (i < length && charSequence.charAt(i) == ' ') {
                i++;
            }
            while (length > 0 && charSequence.charAt(length - 1) == ' ') {
                length--;
            }
            return charSequence.subSequence(i, length).toString();
        }
        return "";
    }

    public static String readerToString(Reader reader) throws IOException {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        if (reader instanceof BufferedReader) {
            bufferedReader = (BufferedReader) reader;
        } else {
            bufferedReader = new BufferedReader(reader);
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append('\n');
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                throw th;
            }
        }
        String string = sb.toString();
        try {
            bufferedReader.close();
        } catch (IOException unused2) {
        }
        return string;
    }
}
