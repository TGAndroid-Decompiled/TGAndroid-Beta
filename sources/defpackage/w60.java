package defpackage;
public final class w60 implements sy7 {
    public static final w60 a = new Object();
    public static final ce4 b = ce4.c("requestTimeMs");
    public static final ce4 c = ce4.c("requestUptimeMs");
    public static final ce4 d = ce4.c("clientInfo");
    public static final ce4 e = ce4.c("logSource");
    public static final ce4 f = ce4.c("logSourceName");
    public static final ce4 g = ce4.c("logEvent");
    public static final ce4 h = ce4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        ak6 ak6Var = (ak6) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.g(b, ((lb0) ak6Var).a);
        lb0 lb0Var = (lb0) ak6Var;
        ty7Var.g(c, lb0Var.b);
        ty7Var.a(d, lb0Var.c);
        ty7Var.a(e, lb0Var.d);
        ty7Var.a(f, lb0Var.e);
        ty7Var.a(g, lb0Var.f);
        ty7Var.a(h, y69.a);
    }
}
