package defpackage;
public final class xq7 extends r99 {
    public static final xq7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(r99.b);
    }

    public static xq7 a() {
        if (r99.a) {
            return new Exception();
        }
        return c;
    }
}
