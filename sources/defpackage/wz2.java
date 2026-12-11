package defpackage;
public final class wz2 {
    public static final wz2 a;
    public static final wz2 b;
    public static final wz2 c;
    public static final wz2 d;
    public static final wz2 e;
    public static final wz2[] f;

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
        f = new wz2[]{r0, r1, r3, r5, r7};
    }

    public static wz2 valueOf(String str) {
        return (wz2) Enum.valueOf(wz2.class, str);
    }

    public static wz2[] values() {
        return (wz2[]) f.clone();
    }
}
