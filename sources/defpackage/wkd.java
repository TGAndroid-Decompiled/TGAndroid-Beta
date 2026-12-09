package defpackage;
public final class wkd {
    public static final wkd a;
    public static final wkd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new wkd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static wkd[] values() {
        return (wkd[]) b.clone();
    }
}
