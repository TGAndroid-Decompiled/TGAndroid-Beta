package defpackage;
public final class y1a {
    public static final y1a a;
    public static final y1a b;
    public static final y1a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new y1a[]{r0, r1};
    }

    public static y1a valueOf(String str) {
        return (y1a) Enum.valueOf(y1a.class, str);
    }

    public static y1a[] values() {
        return (y1a[]) c.clone();
    }
}
