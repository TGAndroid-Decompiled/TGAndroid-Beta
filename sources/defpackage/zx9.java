package defpackage;
public final class zx9 {
    public static final zx9 a;
    public static final zx9 b;
    public static final zx9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new zx9[]{r0, r1};
    }

    public static zx9 valueOf(String str) {
        return (zx9) Enum.valueOf(zx9.class, str);
    }

    public static zx9[] values() {
        return (zx9[]) c.clone();
    }
}
