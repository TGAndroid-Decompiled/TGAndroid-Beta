package defpackage;
public final class xt3 {
    public static final xt3 a;
    public static final xt3 b;
    public static final xt3 c;
    public static final xt3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new xt3[]{r0, r1, r3};
    }

    public static xt3 valueOf(String str) {
        return (xt3) Enum.valueOf(xt3.class, str);
    }

    public static xt3[] values() {
        return (xt3[]) d.clone();
    }
}
