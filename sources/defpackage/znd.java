package defpackage;
public final class znd {
    public static final znd a;
    public static final znd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new znd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static znd[] values() {
        return (znd[]) b.clone();
    }
}
