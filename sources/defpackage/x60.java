package defpackage;
public final class x60 implements iz7 {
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
        al6 al6Var = (al6) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, ((mb0) al6Var).a);
        mb0 mb0Var = (mb0) al6Var;
        jz7Var.g(c, mb0Var.b);
        jz7Var.a(d, mb0Var.c);
        jz7Var.a(e, mb0Var.d);
        jz7Var.a(f, mb0Var.e);
        jz7Var.a(g, mb0Var.f);
        jz7Var.a(h, v79.a);
    }
}
