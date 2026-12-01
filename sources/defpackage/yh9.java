package defpackage;
public final class yh9 {
    public static final yh9 a;
    public static final yh9 b;
    public static final yh9 c;
    public static final yh9[] d;

    static {
        ?? r0 = new Enum("BY_PRICE", 0);
        a = r0;
        ?? r1 = new Enum("BY_DATE", 1);
        b = r1;
        ?? r3 = new Enum("BY_NUMBER", 2);
        c = r3;
        d = new yh9[]{r0, r1, r3};
    }

    public static yh9 valueOf(String str) {
        return (yh9) Enum.valueOf(yh9.class, str);
    }

    public static yh9[] values() {
        return (yh9[]) d.clone();
    }
}
