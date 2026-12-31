package defpackage;
public final class xy9 {
    public static final xy9 a;
    public static final xy9 b;
    public static final xy9[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new xy9[]{r0, r1};
    }

    public static xy9 valueOf(String str) {
        return (xy9) Enum.valueOf(xy9.class, str);
    }

    public static xy9[] values() {
        return (xy9[]) c.clone();
    }
}
