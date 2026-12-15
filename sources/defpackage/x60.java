package defpackage;
public final class x60 implements gz7 {
    public static final x60 a = new Object();
    public static final se4 b = se4.c("requestTimeMs");
    public static final se4 c = se4.c("requestUptimeMs");
    public static final se4 d = se4.c("clientInfo");
    public static final se4 e = se4.c("logSource");
    public static final se4 f = se4.c("logSourceName");
    public static final se4 g = se4.c("logEvent");
    public static final se4 h = se4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        yk6 yk6Var = (yk6) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, ((mb0) yk6Var).a);
        mb0 mb0Var = (mb0) yk6Var;
        hz7Var.g(c, mb0Var.b);
        hz7Var.a(d, mb0Var.c);
        hz7Var.a(e, mb0Var.d);
        hz7Var.a(f, mb0Var.e);
        hz7Var.a(g, mb0Var.f);
        hz7Var.a(h, t79.a);
    }
}
