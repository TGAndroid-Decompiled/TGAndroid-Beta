package defpackage;
public final class xf9 {
    public static final xf9 a;
    public static final xf9 b;
    public static final xf9 c;
    public static final xf9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new xf9[]{r0, r1, r3};
    }

    public static xf9 valueOf(String str) {
        return (xf9) Enum.valueOf(xf9.class, str);
    }

    public static xf9[] values() {
        return (xf9[]) d.clone();
    }
}
