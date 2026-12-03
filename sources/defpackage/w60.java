package defpackage;
public final class w60 implements xv7 {
    public static final w60 a = new Object();
    public static final ld4 b = ld4.c("identifier");
    public static final ld4 c = ld4.c("version");
    public static final ld4 d = ld4.c("displayVersion");
    public static final ld4 e = ld4.c("organization");
    public static final ld4 f = ld4.c("installationUuid");
    public static final ld4 g = ld4.c("developmentPlatform");
    public static final ld4 h = ld4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((m90) g13Var).a);
        m90 m90Var = (m90) g13Var;
        yv7Var.a(c, m90Var.b);
        yv7Var.a(d, m90Var.c);
        yv7Var.a(e, null);
        yv7Var.a(f, m90Var.d);
        yv7Var.a(g, m90Var.e);
        yv7Var.a(h, m90Var.f);
    }
}
