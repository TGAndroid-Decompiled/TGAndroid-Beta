package defpackage;
public final class yw9 {
    public static final yw9 a;
    public static final yw9 b;
    public static final yw9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new yw9[]{r0, r1};
    }

    public static yw9 valueOf(String str) {
        return (yw9) Enum.valueOf(yw9.class, str);
    }

    public static yw9[] values() {
        return (yw9[]) c.clone();
    }
}
