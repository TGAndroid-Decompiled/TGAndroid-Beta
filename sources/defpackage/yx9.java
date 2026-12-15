package defpackage;
public final class yx9 {
    public static final yx9 a;
    public static final yx9 b;
    public static final yx9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new yx9[]{r0, r1};
    }

    public static yx9 valueOf(String str) {
        return (yx9) Enum.valueOf(yx9.class, str);
    }

    public static yx9[] values() {
        return (yx9[]) c.clone();
    }
}
