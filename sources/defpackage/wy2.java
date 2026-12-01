package defpackage;
public final class wy2 {
    public static final wy2 a;
    public static final wy2 b;
    public static final wy2 c;
    public static final wy2 d;
    public static final wy2 e;
    public static final wy2[] f;

    static {
        ?? r0 = new Enum("CPU_ACQUIRED", 0);
        a = r0;
        ?? r1 = new Enum("BLOCKING", 1);
        b = r1;
        ?? r3 = new Enum("PARKING", 2);
        c = r3;
        ?? r5 = new Enum("DORMANT", 3);
        d = r5;
        ?? r7 = new Enum("TERMINATED", 4);
        e = r7;
        f = new wy2[]{r0, r1, r3, r5, r7};
    }

    public static wy2 valueOf(String str) {
        return (wy2) Enum.valueOf(wy2.class, str);
    }

    public static wy2[] values() {
        return (wy2[]) f.clone();
    }
}
