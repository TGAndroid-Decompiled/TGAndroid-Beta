package defpackage;
public final class w60 implements gx7 {
    public static final w60 a = new Object();
    public static final ud4 b = ud4.c("identifier");
    public static final ud4 c = ud4.c("version");
    public static final ud4 d = ud4.c("displayVersion");
    public static final ud4 e = ud4.c("organization");
    public static final ud4 f = ud4.c("installationUuid");
    public static final ud4 g = ud4.c("developmentPlatform");
    public static final ud4 h = ud4.c("developmentPlatformVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        f13 f13Var = (f13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((m90) f13Var).a);
        m90 m90Var = (m90) f13Var;
        hx7Var.a(c, m90Var.b);
        hx7Var.a(d, m90Var.c);
        hx7Var.a(e, null);
        hx7Var.a(f, m90Var.d);
        hx7Var.a(g, m90Var.e);
        hx7Var.a(h, m90Var.f);
    }
}
