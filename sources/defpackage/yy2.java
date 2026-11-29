package defpackage;
public final class yy2 {
    public static final yy2 a;
    public static final yy2 b;
    public static final yy2 c;
    public static final yy2 d;
    public static final yy2 e;
    public static final yy2[] f;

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
        f = new yy2[]{r0, r1, r3, r5, r7};
    }

    public static yy2 valueOf(String str) {
        return (yy2) Enum.valueOf(yy2.class, str);
    }

    public static yy2[] values() {
        return (yy2[]) f.clone();
    }
}
