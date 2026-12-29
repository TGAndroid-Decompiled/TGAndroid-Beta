package defpackage;
public final class ww8 {
    public static final ww8 a;
    public static final ww8 b;
    public static final ww8 c;
    public static final ww8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new ww8[]{r0, r1, r3};
    }

    public static ww8 valueOf(String str) {
        return (ww8) Enum.valueOf(ww8.class, str);
    }

    public static ww8[] values() {
        return (ww8[]) d.clone();
    }
}
