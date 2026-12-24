package defpackage;
public final class z3g {
    public static final z3g c;
    public static final z3g d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (h4g.d) {
            d = null;
            c = null;
            return;
        }
        d = new z3g(false, null);
        c = new z3g(true, null);
    }

    public z3g(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
