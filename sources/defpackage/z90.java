package defpackage;
public final class z90 implements t68 {
    public static final z90 a = new Object();
    public static final cj4 b = new cj4("projectNumber", w50.o(w50.n(be9.class, new wz(1))));
    public static final cj4 c = new cj4("messageId", w50.o(w50.n(be9.class, new wz(2))));
    public static final cj4 d = new cj4("instanceId", w50.o(w50.n(be9.class, new wz(3))));
    public static final cj4 e = new cj4("messageType", w50.o(w50.n(be9.class, new wz(4))));
    public static final cj4 f = new cj4("sdkPlatform", w50.o(w50.n(be9.class, new wz(5))));
    public static final cj4 g = new cj4("packageName", w50.o(w50.n(be9.class, new wz(6))));
    public static final cj4 h = new cj4("collapseKey", w50.o(w50.n(be9.class, new wz(7))));
    public static final cj4 i = new cj4("priority", w50.o(w50.n(be9.class, new wz(8))));
    public static final cj4 j = new cj4("ttl", w50.o(w50.n(be9.class, new wz(9))));
    public static final cj4 k = new cj4("topic", w50.o(w50.n(be9.class, new wz(10))));
    public static final cj4 l = new cj4("bulkId", w50.o(w50.n(be9.class, new wz(11))));
    public static final cj4 m = new cj4("event", w50.o(w50.n(be9.class, new wz(12))));
    public static final cj4 n = new cj4("analyticsLabel", w50.o(w50.n(be9.class, new wz(13))));
    public static final cj4 o = new cj4("campaignId", w50.o(w50.n(be9.class, new wz(14))));
    public static final cj4 p = new cj4("composerLabel", w50.o(w50.n(be9.class, new wz(15))));

    @Override
    public final void a(Object obj, Object obj2) {
        ft7 ft7Var = (ft7) obj;
        u68 u68Var = (u68) obj2;
        u68Var.g(b, ft7Var.a);
        u68Var.a(c, ft7Var.b);
        u68Var.a(d, ft7Var.c);
        u68Var.a(e, ft7Var.d);
        u68Var.a(f, et7.ANDROID);
        u68Var.a(g, ft7Var.e);
        u68Var.a(h, ft7Var.f);
        u68Var.e(i, ft7Var.g);
        u68Var.e(j, ft7Var.h);
        u68Var.a(k, ft7Var.i);
        u68Var.g(l, 0L);
        u68Var.a(m, ct7.MESSAGE_DELIVERED);
        u68Var.a(n, ft7Var.j);
        u68Var.g(o, 0L);
        u68Var.a(p, ft7Var.k);
    }
}
