package defpackage;
public final class zz2 {
    public static final zz2 a;
    public static final zz2[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new zz2[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static zz2 valueOf(String str) {
        return (zz2) Enum.valueOf(zz2.class, str);
    }

    public static zz2[] values() {
        return (zz2[]) b.clone();
    }
}
