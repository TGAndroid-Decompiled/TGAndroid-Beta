package defpackage;
public final class w3a {
    public static final w3a a;
    public static final w3a b;
    public static final w3a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new w3a[]{r0, r1};
    }

    public static w3a valueOf(String str) {
        return (w3a) Enum.valueOf(w3a.class, str);
    }

    public static w3a[] values() {
        return (w3a[]) c.clone();
    }
}
