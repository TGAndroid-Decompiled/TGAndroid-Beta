package defpackage;
public final class yf9 {
    public static final yf9 a;
    public static final yf9 b;
    public static final yf9[] c;
    yf9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new yf9[]{r0, r1, r3, r5};
    }

    public static yf9 valueOf(String str) {
        return (yf9) Enum.valueOf(yf9.class, str);
    }

    public static yf9[] values() {
        return (yf9[]) c.clone();
    }
}
