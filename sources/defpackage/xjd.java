package defpackage;
public final class xjd {
    public static final xjd a;
    public static final xjd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new xjd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static xjd[] values() {
        return (xjd[]) b.clone();
    }
}
