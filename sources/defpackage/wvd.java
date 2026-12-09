package defpackage;
public final class wvd {
    public static final wvd a;
    public static final wvd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new wvd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static wvd[] values() {
        return (wvd[]) b.clone();
    }
}
