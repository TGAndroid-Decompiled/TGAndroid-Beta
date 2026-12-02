package defpackage;
public final class wj {
    public static final wj a;
    public static final wj b;
    public static final wj[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new wj[]{r0, r1};
    }

    public static wj valueOf(String str) {
        return (wj) Enum.valueOf(wj.class, str);
    }

    public static wj[] values() {
        return (wj[]) c.clone();
    }
}
