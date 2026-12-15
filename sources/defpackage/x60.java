package defpackage;
public final class x60 implements cz7 {
    public static final x60 a = new Object();
    public static final pe4 b = pe4.c("requestTimeMs");
    public static final pe4 c = pe4.c("requestUptimeMs");
    public static final pe4 d = pe4.c("clientInfo");
    public static final pe4 e = pe4.c("logSource");
    public static final pe4 f = pe4.c("logSourceName");
    public static final pe4 g = pe4.c("logEvent");
    public static final pe4 h = pe4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        vk6 vk6Var = (vk6) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, ((mb0) vk6Var).a);
        mb0 mb0Var = (mb0) vk6Var;
        dz7Var.g(c, mb0Var.b);
        dz7Var.a(d, mb0Var.c);
        dz7Var.a(e, mb0Var.d);
        dz7Var.a(f, mb0Var.e);
        dz7Var.a(g, mb0Var.f);
        dz7Var.a(h, p79.a);
    }
}
