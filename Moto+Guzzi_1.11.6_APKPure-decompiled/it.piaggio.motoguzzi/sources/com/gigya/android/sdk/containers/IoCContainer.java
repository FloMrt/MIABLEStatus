package com.gigya.android.sdk.containers;

import com.gigya.android.sdk.GigyaLogger;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.MissingResourceException;

/* JADX INFO: loaded from: classes3.dex */
public class IoCContainer {
    private static final String LOG_TAG = "IoCContainer";
    private Map<Class<?>, BindInfo> _bindings = new HashMap();

    public static class BindInfo<T> {
        boolean asSingleton;
        Class<T> concrete;
        public T instance;

        BindInfo(Class<T> cls, boolean z) {
            this.concrete = cls;
            this.asSingleton = z;
        }

        BindInfo(T t) {
            this.concrete = (Class<T>) t.getClass();
            this.asSingleton = true;
            this.instance = t;
        }
    }

    public <I, C extends I> IoCContainer bind(Class<I> cls, Class<C> cls2, boolean z) {
        StringBuilder sb = new StringBuilder("Binding ");
        sb.append(cls.getCanonicalName());
        sb.append(" to ");
        sb.append(cls2.getCanonicalName());
        sb.append(" as ");
        sb.append(z ? "singleton" : "factory");
        GigyaLogger.ioc(LOG_TAG, sb.toString());
        this._bindings.put(cls, new BindInfo(cls2, z));
        return this;
    }

    public <I, C extends I> IoCContainer bind(Class<I> cls, C c) {
        GigyaLogger.ioc(LOG_TAG, "binding " + cls.getCanonicalName() + " to instance (of type " + c.getClass().getCanonicalName() + Constants.CLOSER);
        this._bindings.put(cls, new BindInfo(c));
        return this;
    }

    public <T> T get(Class<T> cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        GigyaLogger.ioc(LOG_TAG, "Trying to get: " + cls.getCanonicalName());
        if (!isBound(cls)) {
            GigyaLogger.ioc(LOG_TAG, "Contract was not registered");
            return null;
        }
        BindInfo bindInfo = this._bindings.get(cls);
        if (bindInfo == null) {
            GigyaLogger.ioc(LOG_TAG, "Contract was not registered = null");
            return null;
        }
        if (bindInfo.instance != null) {
            return bindInfo.instance;
        }
        T t = (T) createInstance(bindInfo.concrete);
        if (bindInfo.asSingleton) {
            bindInfo.instance = t;
        }
        return t;
    }

    public <T> T createInstance(Class<T> cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        return (T) createInstance(cls, false);
    }

    public <T> T createInstance(Class<T> cls, boolean z) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        GigyaLogger.ioc(LOG_TAG, "Trying to create new instance for: " + cls.getCanonicalName());
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors.length == 0) {
            GigyaLogger.ioc(LOG_TAG, "Default constructor - creating instance");
            return cls.newInstance();
        }
        for (Constructor<?> constructor : declaredConstructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            GigyaLogger.ioc(LOG_TAG, "For constructor with params #: " + parameterTypes.length);
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls2 : parameterTypes) {
                GigyaLogger.ioc(LOG_TAG, "Getting required param: " + cls2.getCanonicalName());
                Object objCreateInstance = get(cls2);
                if (objCreateInstance == null && z) {
                    objCreateInstance = createInstance(cls2);
                }
                if (objCreateInstance == null) {
                    break;
                }
                arrayList.add(objCreateInstance);
            }
            if (arrayList.size() == parameterTypes.length) {
                GigyaLogger.ioc(LOG_TAG, "Creating new instance for " + cls.getCanonicalName());
                if (Modifier.isProtected(constructor.getModifiers())) {
                    GigyaLogger.ioc(LOG_TAG, "Constructor is protected");
                    constructor.setAccessible(true);
                }
                return (T) constructor.newInstance(arrayList.toArray());
            }
            GigyaLogger.ioc(LOG_TAG, "Constructor wasn't suitable");
        }
        throw new MissingResourceException("Concrete class missing dependencies", cls.getName(), "iocContainer");
    }

    public boolean isBound(Class cls) {
        return this._bindings.containsKey(cls);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IoCContainer m629clone() {
        IoCContainer ioCContainer = new IoCContainer();
        ioCContainer._bindings = new HashMap(this._bindings);
        return ioCContainer;
    }

    public void dispose() {
        this._bindings.clear();
        this._bindings = null;
    }

    public void clear() {
        this._bindings.clear();
    }
}
