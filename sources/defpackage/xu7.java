package defpackage;
public final class xu7 extends zd9 {
    public static final xu7 c;

    static {
        ?? exc = new Exception();
        c = exc;
        exc.setStackTrace(zd9.b);
    }

    public static xu7 a() {
        if (zd9.a) {
            return new Exception();
        }
        return c;
    }
}
