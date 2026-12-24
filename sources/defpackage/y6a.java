package defpackage;
public final class y6a {
    public static final y6a a;
    public static final y6a b;
    public static final y6a[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new y6a[]{r0, r1};
    }

    public static y6a valueOf(String str) {
        return (y6a) Enum.valueOf(y6a.class, str);
    }

    public static y6a[] values() {
        return (y6a[]) c.clone();
    }
}
