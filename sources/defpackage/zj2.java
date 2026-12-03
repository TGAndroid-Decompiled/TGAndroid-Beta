package defpackage;
public final class zj2 {
    public static final zj2 a;
    public static final zj2[] b;
    zj2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new zj2[]{r0, r1, r3};
    }

    public static zj2 valueOf(String str) {
        return (zj2) Enum.valueOf(zj2.class, str);
    }

    public static zj2[] values() {
        return (zj2[]) b.clone();
    }
}
