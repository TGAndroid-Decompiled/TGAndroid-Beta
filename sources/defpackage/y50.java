package defpackage;
public final class y50 implements dv7 {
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
        ev7 ev7Var = (ev7) obj2;
        ev7Var.g(b, ((na0) kh6Var).a);
        na0 na0Var = (na0) kh6Var;
        ev7Var.g(c, na0Var.b);
        ev7Var.a(d, na0Var.c);
        ev7Var.a(e, na0Var.d);
        ev7Var.a(f, na0Var.e);
        ev7Var.a(g, na0Var.f);
        ev7Var.a(h, d39.a);
    }
}
