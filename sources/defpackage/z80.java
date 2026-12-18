package defpackage;
public final class z80 implements j58 {
    public static final z80 a = new Object();
    public static final fi4 b = new fi4("eventsDroppedCount", y40.o(y40.n(nc9.class, new yy(1))));
    public static final fi4 c = new fi4("reason", y40.o(y40.n(nc9.class, new yy(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        eq6 eq6Var = (eq6) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, eq6Var.a);
        k58Var.a(c, eq6Var.b);
    }
}
