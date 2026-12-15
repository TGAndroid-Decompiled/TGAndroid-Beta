package defpackage;
public final class zx9 {
    public static final zx9 a;
    public static final zx9 b;
    public static final zx9 c;
    public static final zx9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new zx9[]{r0, r1, r3};
    }

    public static zx9 valueOf(String str) {
        return (zx9) Enum.valueOf(zx9.class, str);
    }

    public static zx9[] values() {
        return (zx9[]) d.clone();
    }
}
