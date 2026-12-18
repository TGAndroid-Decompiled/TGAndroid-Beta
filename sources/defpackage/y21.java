package defpackage;
public final class y21 {
    public static final y21 a;
    public static final y21 b;
    public static final y21 c;
    public static final y21[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new y21[]{r0, r1, r3};
    }

    public static y21 valueOf(String str) {
        return (y21) Enum.valueOf(y21.class, str);
    }

    public static y21[] values() {
        return (y21[]) d.clone();
    }
}
