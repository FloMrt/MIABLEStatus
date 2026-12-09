package javax.ws.rs;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface BindingPriority {
    public static final int AUTHENTICATION = 2000;
    public static final int AUTHORIZATION = 3000;
    public static final int ENTITY_CODER = 6000;
    public static final int HEADER_DECORATOR = 5000;
    public static final int USER = 7000;

    int value();
}
