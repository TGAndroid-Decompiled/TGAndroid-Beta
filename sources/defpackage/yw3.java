package defpackage;
public final class yw3 {
    public static final yw3 a;
    public static final yw3 b;
    public static final yw3 c;
    public static final yw3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new yw3[]{r0, r1, r3};
    }

    public static yw3 valueOf(String str) {
        return (yw3) Enum.valueOf(yw3.class, str);
    }

    public static yw3[] values() {
        return (yw3[]) d.clone();
    }
}
