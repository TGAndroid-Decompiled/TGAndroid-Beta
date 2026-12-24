package defpackage;
public final class zh9 {
    public static final zh9 a;
    public static final zh9 b;
    public static final zh9[] c;
    zh9 EF0;

    static {
        Enum r0 = new Enum("FULL_BACKGROUND", 0);
        Enum r1 = new Enum("SECTION_COLOR_BACKGROUND", 1);
        ?? r3 = new Enum("OPTIMIZED_BACKGROUND", 2);
        a = r3;
        ?? r5 = new Enum("DRAW_VERTICES", 3);
        b = r5;
        c = new zh9[]{r0, r1, r3, r5};
    }

    public static zh9 valueOf(String str) {
        return (zh9) Enum.valueOf(zh9.class, str);
    }

    public static zh9[] values() {
        return (zh9[]) c.clone();
    }
}
