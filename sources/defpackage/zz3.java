package defpackage;
public final class zz3 {
    public static final zz3 a;
    public static final zz3 b;
    public static final zz3 c;
    public static final zz3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new zz3[]{r0, r1, r3};
    }

    public static zz3 valueOf(String str) {
        return (zz3) Enum.valueOf(zz3.class, str);
    }

    public static zz3[] values() {
        return (zz3[]) d.clone();
    }
}
