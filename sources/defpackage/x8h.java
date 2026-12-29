package defpackage;
public final class x8h implements s08 {
    public static final x8h a = new Object();
    public static final lf4 b = new lf4("logEventKey", h50.o(zkg.h(gog.class, new bmg(1))));
    public static final lf4 c = new lf4("eventCount", h50.o(zkg.h(gog.class, new bmg(2))));
    public static final lf4 d = new lf4("inferenceDurationStats", h50.o(zkg.h(gog.class, new bmg(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        ryg rygVar = (ryg) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, rygVar.a);
        t08Var.a(c, rygVar.b);
        t08Var.a(d, rygVar.c);
    }
}
