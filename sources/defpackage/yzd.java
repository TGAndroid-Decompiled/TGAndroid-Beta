package defpackage;
public final class yzd {
    public static final yzd a;
    public static final yzd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new yzd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static yzd[] values() {
        return (yzd[]) b.clone();
    }
}
