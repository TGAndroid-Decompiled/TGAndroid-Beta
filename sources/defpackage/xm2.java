package defpackage;
public final class xm2 {
    public static final xm2 a;
    public static final xm2[] b;
    xm2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new xm2[]{r0, r1, r3};
    }

    public static xm2 valueOf(String str) {
        return (xm2) Enum.valueOf(xm2.class, str);
    }

    public static xm2[] values() {
        return (xm2[]) b.clone();
    }
}
