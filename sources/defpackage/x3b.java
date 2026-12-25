package defpackage;
public final class x3b {
    public static final x3b a;
    public static final x3b b;
    public static final x3b[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new x3b[]{r0, r1};
    }

    public static x3b valueOf(String str) {
        return (x3b) Enum.valueOf(x3b.class, str);
    }

    public static x3b[] values() {
        return (x3b[]) c.clone();
    }
}
