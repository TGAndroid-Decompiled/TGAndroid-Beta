package defpackage;
public final class xwg {
    public static final xwg c;
    public static final xwg d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (oxg.f) {
            d = null;
            c = null;
            return;
        }
        d = new xwg(false, null);
        c = new xwg(true, null);
    }

    public xwg(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
