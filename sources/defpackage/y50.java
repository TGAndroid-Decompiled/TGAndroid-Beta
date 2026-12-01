package defpackage;
public final class y50 implements gv7 {
    public static final y50 a = new Object();
    public static final qc4 b = qc4.c("requestTimeMs");
    public static final qc4 c = qc4.c("requestUptimeMs");
    public static final qc4 d = qc4.c("clientInfo");
    public static final qc4 e = qc4.c("logSource");
    public static final qc4 f = qc4.c("logSourceName");
    public static final qc4 g = qc4.c("logEvent");
    public static final qc4 h = qc4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        lh6 lh6Var = (lh6) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.g(b, ((na0) lh6Var).a);
        na0 na0Var = (na0) lh6Var;
        hv7Var.g(c, na0Var.b);
        hv7Var.a(d, na0Var.c);
        hv7Var.a(e, na0Var.d);
        hv7Var.a(f, na0Var.e);
        hv7Var.a(g, na0Var.f);
        hv7Var.a(h, g39.a);
    }
}
