package defpackage;
public final class zw9 {
    public static final zw9 a;
    public static final zw9 b;
    public static final zw9 c;
    public static final zw9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new zw9[]{r0, r1, r3};
    }

    public static zw9 valueOf(String str) {
        return (zw9) Enum.valueOf(zw9.class, str);
    }

    public static zw9[] values() {
        return (zw9[]) d.clone();
    }
}
