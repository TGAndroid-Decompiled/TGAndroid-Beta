package defpackage;
public final class wt9 {
    public static final wt9 a;
    public static final wt9 b;
    public static final wt9 c;
    public static final wt9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new wt9[]{r0, r1, r3};
    }

    public static wt9 valueOf(String str) {
        return (wt9) Enum.valueOf(wt9.class, str);
    }

    public static wt9[] values() {
        return (wt9[]) d.clone();
    }
}
