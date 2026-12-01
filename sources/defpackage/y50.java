package defpackage;
public final class y50 implements hv7 {
    public static final y50 a = new Object();
    public static final pc4 b = pc4.c("requestTimeMs");
    public static final pc4 c = pc4.c("requestUptimeMs");
    public static final pc4 d = pc4.c("clientInfo");
    public static final pc4 e = pc4.c("logSource");
    public static final pc4 f = pc4.c("logSourceName");
    public static final pc4 g = pc4.c("logEvent");
    public static final pc4 h = pc4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        kh6 kh6Var = (kh6) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.g(b, ((na0) kh6Var).a);
        na0 na0Var = (na0) kh6Var;
        iv7Var.g(c, na0Var.b);
        iv7Var.a(d, na0Var.c);
        iv7Var.a(e, na0Var.d);
        iv7Var.a(f, na0Var.e);
        iv7Var.a(g, na0Var.f);
        iv7Var.a(h, h39.a);
    }
}
