package defpackage;
public final class zw3 {
    public static final zw3 a;
    public static final zw3 b;
    public static final zw3 c;
    public static final zw3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new zw3[]{r0, r1, r3};
    }

    public static zw3 valueOf(String str) {
        return (zw3) Enum.valueOf(zw3.class, str);
    }

    public static zw3[] values() {
        return (zw3[]) d.clone();
    }
}
