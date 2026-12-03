package defpackage;
public final class xj {
    public static final xj a;
    public static final xj b;
    public static final xj[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new xj[]{r0, r1};
    }

    public static xj valueOf(String str) {
        return (xj) Enum.valueOf(xj.class, str);
    }

    public static xj[] values() {
        return (xj[]) c.clone();
    }
}
