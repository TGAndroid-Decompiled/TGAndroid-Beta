package defpackage;
public final class wzd {
    public static final wzd a;
    public static final wzd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new wzd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static wzd[] values() {
        return (wzd[]) b.clone();
    }
}
