package defpackage;
public final class w31 {
    public static final w31 a;
    public static final w31 b;
    public static final w31 c;
    public static final w31[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new w31[]{r0, r1, r3};
    }

    public static w31 valueOf(String str) {
        return (w31) Enum.valueOf(w31.class, str);
    }

    public static w31[] values() {
        return (w31[]) d.clone();
    }
}
