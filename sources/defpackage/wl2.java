package defpackage;
public final class wl2 {
    public static final wl2 a;
    public static final wl2[] b;
    wl2 EF0;

    static {
        Enum r0 = new Enum("NONE", 0);
        Enum r1 = new Enum("ALL_JSON_OBJECTS", 1);
        ?? r3 = new Enum("POLYMORPHIC", 2);
        a = r3;
        b = new wl2[]{r0, r1, r3};
    }

    public static wl2 valueOf(String str) {
        return (wl2) Enum.valueOf(wl2.class, str);
    }

    public static wl2[] values() {
        return (wl2[]) b.clone();
    }
}
