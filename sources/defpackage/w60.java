package defpackage;
public final class w60 implements cz7 {
    public static final w60 a = new Object();
    public static final pe4 b = pe4.c("eventTimeMs");
    public static final pe4 c = pe4.c("eventCode");
    public static final pe4 d = pe4.c("complianceData");
    public static final pe4 e = pe4.c("eventUptimeMs");
    public static final pe4 f = pe4.c("sourceExtension");
    public static final pe4 g = pe4.c("sourceExtensionJsonProto3");
    public static final pe4 h = pe4.c("timezoneOffsetSeconds");
    public static final pe4 i = pe4.c("networkConnectionInfo");
    public static final pe4 j = pe4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        sk6 sk6Var = (sk6) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, ((lb0) sk6Var).a);
        lb0 lb0Var = (lb0) sk6Var;
        dz7Var.a(c, lb0Var.b);
        dz7Var.a(d, lb0Var.c);
        dz7Var.g(e, lb0Var.d);
        dz7Var.a(f, lb0Var.e);
        dz7Var.a(g, lb0Var.f);
        dz7Var.g(h, lb0Var.g);
        dz7Var.a(i, lb0Var.h);
        dz7Var.a(j, lb0Var.i);
    }
}
