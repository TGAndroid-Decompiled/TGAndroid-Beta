package defpackage;
public final class x0e {
    public static final x0e a;
    public static final x0e[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new x0e[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static x0e[] values() {
        return (x0e[]) b.clone();
    }
}
