package defpackage;
public final class x11 {
    public static final x11 a;
    public static final x11 b;
    public static final x11 c;
    public static final x11[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new x11[]{r0, r1, r3};
    }

    public static x11 valueOf(String str) {
        return (x11) Enum.valueOf(x11.class, str);
    }

    public static x11[] values() {
        return (x11[]) d.clone();
    }
}
