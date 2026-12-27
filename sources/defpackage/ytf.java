package defpackage;
public final class ytf {
    public static final ytf a;
    public static final ytf[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ytf[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ytf[] values() {
        return (ytf[]) b.clone();
    }
}
