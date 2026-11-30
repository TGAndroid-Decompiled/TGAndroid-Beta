package defpackage;
public final class wz5 {
    public static final wz5 a;
    public static final wz5 b;
    public static final wz5 c;
    public static final wz5 d;
    public static final wz5[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new wz5[]{r0, r1, r3, r5};
    }

    public static wz5 valueOf(String str) {
        return (wz5) Enum.valueOf(wz5.class, str);
    }

    public static wz5[] values() {
        return (wz5[]) e.clone();
    }
}
