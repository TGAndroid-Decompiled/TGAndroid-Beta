package defpackage;
public final class wz9 {
    public static final wz9 a;
    public static final wz9 b;
    public static final wz9 c;
    public static final wz9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new wz9[]{r0, r1, r3};
    }

    public static wz9 valueOf(String str) {
        return (wz9) Enum.valueOf(wz9.class, str);
    }

    public static wz9[] values() {
        return (wz9[]) d.clone();
    }
}
