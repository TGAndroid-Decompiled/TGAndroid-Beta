package defpackage;
public final class w60 implements iz7 {
    public static final w60 a = new Object();
    public static final se4 b = se4.c("eventTimeMs");
    public static final se4 c = se4.c("eventCode");
    public static final se4 d = se4.c("complianceData");
    public static final se4 e = se4.c("eventUptimeMs");
    public static final se4 f = se4.c("sourceExtension");
    public static final se4 g = se4.c("sourceExtensionJsonProto3");
    public static final se4 h = se4.c("timezoneOffsetSeconds");
    public static final se4 i = se4.c("networkConnectionInfo");
    public static final se4 j = se4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        xk6 xk6Var = (xk6) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, ((lb0) xk6Var).a);
        lb0 lb0Var = (lb0) xk6Var;
        jz7Var.a(c, lb0Var.b);
        jz7Var.a(d, lb0Var.c);
        jz7Var.g(e, lb0Var.d);
        jz7Var.a(f, lb0Var.e);
        jz7Var.a(g, lb0Var.f);
        jz7Var.g(h, lb0Var.g);
        jz7Var.a(i, lb0Var.h);
        jz7Var.a(j, lb0Var.i);
    }
}
