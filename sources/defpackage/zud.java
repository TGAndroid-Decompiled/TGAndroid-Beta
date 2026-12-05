package defpackage;
public final class zud {
    public static final zud a;
    public static final zud[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new zud[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static zud[] values() {
        return (zud[]) b.clone();
    }
}
