package defpackage;
public final class y5a {
    public static final y5a a;
    public static final y5a b;
    public static final y5a[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new y5a[]{r0, r1};
    }

    public static y5a valueOf(String str) {
        return (y5a) Enum.valueOf(y5a.class, str);
    }

    public static y5a[] values() {
        return (y5a[]) c.clone();
    }
}
