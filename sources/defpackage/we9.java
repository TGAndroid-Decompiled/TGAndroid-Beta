package defpackage;
public final class we9 {
    public static final we9 a;
    public static final we9 b;
    public static final we9[] c;
    we9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new we9[]{r0, r1, r3, r5};
    }

    public static we9 valueOf(String str) {
        return (we9) Enum.valueOf(we9.class, str);
    }

    public static we9[] values() {
        return (we9[]) c.clone();
    }
}
