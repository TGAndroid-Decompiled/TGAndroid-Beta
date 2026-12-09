package defpackage;
public final class zz2 {
    public static final zz2 a;
    public static final zz2 b;
    public static final zz2 c;
    public static final zz2 d;
    public static final zz2 e;
    public static final zz2[] f;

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
        f = new zz2[]{r0, r1, r3, r5, r7};
    }

    public static zz2 valueOf(String str) {
        return (zz2) Enum.valueOf(zz2.class, str);
    }

    public static zz2[] values() {
        return (zz2[]) f.clone();
    }
}
