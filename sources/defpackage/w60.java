package defpackage;
public final class w60 implements m08 {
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
        jl6 jl6Var = (jl6) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ((lb0) jl6Var).a);
        lb0 lb0Var = (lb0) jl6Var;
        n08Var.a(c, lb0Var.b);
        n08Var.a(d, lb0Var.c);
        n08Var.g(e, lb0Var.d);
        n08Var.a(f, lb0Var.e);
        n08Var.a(g, lb0Var.f);
        n08Var.g(h, lb0Var.g);
        n08Var.a(i, lb0Var.h);
        n08Var.a(j, lb0Var.i);
    }
}
