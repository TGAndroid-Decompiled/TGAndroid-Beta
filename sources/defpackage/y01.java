package defpackage;
public final class y01 {
    public static final y01 a;
    public static final y01 b;
    public static final y01 c;
    public static final y01[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new y01[]{r0, r1, r3};
    }

    public static y01 valueOf(String str) {
        return (y01) Enum.valueOf(y01.class, str);
    }

    public static y01[] values() {
        return (y01[]) d.clone();
    }
}
