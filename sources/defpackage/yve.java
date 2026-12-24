package defpackage;
public final class yve implements m08 {
    public static final yve a = new Object();
    public static final pe4 b = new pe4("detectorOptions", o40.o(m0c.q(q3e.class, new i2e(1))));
    public static final pe4 c = new pe4("errorCodes", o40.o(m0c.q(q3e.class, new i2e(2))));
    public static final pe4 d = new pe4("totalInitializationMs", o40.o(m0c.q(q3e.class, new i2e(3))));
    public static final pe4 e = new pe4("loggingInitializationMs", o40.o(m0c.q(q3e.class, new i2e(4))));
    public static final pe4 f = new pe4("otherErrors", o40.o(m0c.q(q3e.class, new i2e(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        egf egfVar = (egf) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, egfVar.a);
        n08Var.a(c, egfVar.b);
        n08Var.a(d, null);
        n08Var.a(e, null);
        n08Var.a(f, null);
    }
}
