package defpackage;
public final class z60 implements xv7 {
    public static final z60 a = new Object();
    public static final ld4 b = ld4.c("generator");
    public static final ld4 c = ld4.c("identifier");
    public static final ld4 d = ld4.c("appQualitySessionId");
    public static final ld4 e = ld4.c("startedAt");
    public static final ld4 f = ld4.c("endedAt");
    public static final ld4 g = ld4.c("crashed");
    public static final ld4 h = ld4.c("app");
    public static final ld4 i = ld4.c("user");
    public static final ld4 j = ld4.c("os");
    public static final ld4 k = ld4.c("device");
    public static final ld4 l = ld4.c("events");
    public static final ld4 m = ld4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        y13 y13Var = (y13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((l90) y13Var).a);
        l90 l90Var = (l90) y13Var;
        yv7Var.a(c, l90Var.b.getBytes(z13.a));
        yv7Var.a(d, l90Var.c);
        yv7Var.g(e, l90Var.d);
        yv7Var.a(f, l90Var.e);
        yv7Var.d(g, l90Var.f);
        yv7Var.a(h, l90Var.g);
        yv7Var.a(i, l90Var.h);
        yv7Var.a(j, l90Var.i);
        yv7Var.a(k, l90Var.j);
        yv7Var.a(l, l90Var.k);
        yv7Var.e(m, l90Var.l);
    }
}
