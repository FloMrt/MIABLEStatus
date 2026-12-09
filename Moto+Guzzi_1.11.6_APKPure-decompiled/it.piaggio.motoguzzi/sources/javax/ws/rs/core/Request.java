package javax.ws.rs.core;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface Request {
    Response.ResponseBuilder evaluatePreconditions();

    Response.ResponseBuilder evaluatePreconditions(Date date);

    Response.ResponseBuilder evaluatePreconditions(Date date, EntityTag entityTag);

    Response.ResponseBuilder evaluatePreconditions(EntityTag entityTag);

    String getMethod();

    Variant selectVariant(List<Variant> list) throws IllegalArgumentException;
}
