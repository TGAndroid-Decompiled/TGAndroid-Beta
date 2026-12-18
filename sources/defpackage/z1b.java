package defpackage;
public final class z1b {
    public static final z1b a;
    public static final z1b b;
    public static final z1b[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new z1b[]{r0, r1};
    }

    public static z1b valueOf(String str) {
        return (z1b) Enum.valueOf(z1b.class, str);
    }

    public static z1b[] values() {
        return (z1b[]) c.clone();
    }
}
