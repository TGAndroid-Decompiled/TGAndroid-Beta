package defpackage;
public final class xnd {
    public static final xnd a;
    public static final xnd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new xnd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static xnd[] values() {
        return (xnd[]) b.clone();
    }
}
