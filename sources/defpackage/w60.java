package defpackage;
public final class w60 implements fy7 {
    public static final w60 a = new Object();
    public static final be4 b = be4.c("requestTimeMs");
    public static final be4 c = be4.c("requestUptimeMs");
    public static final be4 d = be4.c("clientInfo");
    public static final be4 e = be4.c("logSource");
    public static final be4 f = be4.c("logSourceName");
    public static final be4 g = be4.c("logEvent");
    public static final be4 h = be4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        zj6 zj6Var = (zj6) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.g(b, ((lb0) zj6Var).a);
        lb0 lb0Var = (lb0) zj6Var;
        gy7Var.g(c, lb0Var.b);
        gy7Var.a(d, lb0Var.c);
        gy7Var.a(e, lb0Var.d);
        gy7Var.a(f, lb0Var.e);
        gy7Var.a(g, lb0Var.f);
        gy7Var.a(h, o69.a);
    }
}
