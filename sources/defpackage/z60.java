package defpackage;
public final class z60 implements gx7 {
    public static final z60 a = new Object();
    public static final ud4 b = ud4.c("generator");
    public static final ud4 c = ud4.c("identifier");
    public static final ud4 d = ud4.c("appQualitySessionId");
    public static final ud4 e = ud4.c("startedAt");
    public static final ud4 f = ud4.c("endedAt");
    public static final ud4 g = ud4.c("crashed");
    public static final ud4 h = ud4.c("app");
    public static final ud4 i = ud4.c("user");
    public static final ud4 j = ud4.c("os");
    public static final ud4 k = ud4.c("device");
    public static final ud4 l = ud4.c("events");
    public static final ud4 m = ud4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        x13 x13Var = (x13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((l90) x13Var).a);
        l90 l90Var = (l90) x13Var;
        hx7Var.a(c, l90Var.b.getBytes(y13.a));
        hx7Var.a(d, l90Var.c);
        hx7Var.g(e, l90Var.d);
        hx7Var.a(f, l90Var.e);
        hx7Var.d(g, l90Var.f);
        hx7Var.a(h, l90Var.g);
        hx7Var.a(i, l90Var.h);
        hx7Var.a(j, l90Var.i);
        hx7Var.a(k, l90Var.j);
        hx7Var.a(l, l90Var.k);
        hx7Var.e(m, l90Var.l);
    }
}
