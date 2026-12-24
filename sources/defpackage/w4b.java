package defpackage;
public final class w4b {
    public static final w4b a;
    public static final w4b b;
    public static final w4b[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new w4b[]{r0, r1};
    }

    public static w4b valueOf(String str) {
        return (w4b) Enum.valueOf(w4b.class, str);
    }

    public static w4b[] values() {
        return (w4b[]) c.clone();
    }
}
