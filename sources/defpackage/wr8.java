package defpackage;
public final class wr8 {
    public static final wr8 a;
    public static final wr8 b;
    public static final wr8 c;
    public static final wr8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new wr8[]{r0, r1, r3};
    }

    public static wr8 valueOf(String str) {
        return (wr8) Enum.valueOf(wr8.class, str);
    }

    public static wr8[] values() {
        return (wr8[]) d.clone();
    }
}
