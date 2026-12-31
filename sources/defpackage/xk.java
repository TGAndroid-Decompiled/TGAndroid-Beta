package defpackage;
public final class xk {
    public static final xk a;
    public static final xk b;
    public static final xk[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new xk[]{r0, r1};
    }

    public static xk valueOf(String str) {
        return (xk) Enum.valueOf(xk.class, str);
    }

    public static xk[] values() {
        return (xk[]) c.clone();
    }
}
