package defpackage;
public final class x4b {
    public static final x4b a;
    public static final x4b b;
    public static final x4b[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new x4b[]{r0, r1};
    }

    public static x4b valueOf(String str) {
        return (x4b) Enum.valueOf(x4b.class, str);
    }

    public static x4b[] values() {
        return (x4b[]) c.clone();
    }
}
