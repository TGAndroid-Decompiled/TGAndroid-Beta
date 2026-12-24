package defpackage;
public final class y31 {
    public static final y31 a;
    public static final y31 b;
    public static final y31 c;
    public static final y31[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new y31[]{r0, r1, r3};
    }

    public static y31 valueOf(String str) {
        return (y31) Enum.valueOf(y31.class, str);
    }

    public static y31[] values() {
        return (y31[]) d.clone();
    }
}
