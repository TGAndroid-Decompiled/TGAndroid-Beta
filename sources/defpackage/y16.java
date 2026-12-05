package defpackage;
public final class y16 {
    public static final y16 a;
    public static final y16 b;
    public static final y16 c;
    public static final y16 d;
    public static final y16[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new y16[]{r0, r1, r3, r5};
    }

    public static y16 valueOf(String str) {
        return (y16) Enum.valueOf(y16.class, str);
    }

    public static y16[] values() {
        return (y16[]) e.clone();
    }
}
