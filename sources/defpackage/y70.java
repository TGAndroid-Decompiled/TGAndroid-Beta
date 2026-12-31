package defpackage;
public final class y70 implements lw7 {
    public static final y70 a = new Object();
    public static final hd4 b = hd4.c("generator");
    public static final hd4 c = hd4.c("identifier");
    public static final hd4 d = hd4.c("appQualitySessionId");
    public static final hd4 e = hd4.c("startedAt");
    public static final hd4 f = hd4.c("endedAt");
    public static final hd4 g = hd4.c("crashed");
    public static final hd4 h = hd4.c("app");
    public static final hd4 i = hd4.c("user");
    public static final hd4 j = hd4.c("os");
    public static final hd4 k = hd4.c("device");
    public static final hd4 l = hd4.c("events");
    public static final hd4 m = hd4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        i03 i03Var = (i03) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((ka0) i03Var).a);
        ka0 ka0Var = (ka0) i03Var;
        mw7Var.a(c, ka0Var.b.getBytes(j03.a));
        mw7Var.a(d, ka0Var.c);
        mw7Var.g(e, ka0Var.d);
        mw7Var.a(f, ka0Var.e);
        mw7Var.d(g, ka0Var.f);
        mw7Var.a(h, ka0Var.g);
        mw7Var.a(i, ka0Var.h);
        mw7Var.a(j, ka0Var.i);
        mw7Var.a(k, ka0Var.j);
        mw7Var.a(l, ka0Var.k);
        mw7Var.e(m, ka0Var.l);
    }
}
