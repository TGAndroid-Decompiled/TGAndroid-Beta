package defpackage;
public final class zm9 {
    public static final zm9 a;
    public static final zm9 b;
    public static final zm9[] c;
    zm9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new zm9[]{r0, r1, r3, r5};
    }

    public static zm9 valueOf(String str) {
        return (zm9) Enum.valueOf(zm9.class, str);
    }

    public static zm9[] values() {
        return (zm9[]) c.clone();
    }
}
