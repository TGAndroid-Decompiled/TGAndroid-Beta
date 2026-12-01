package defpackage;
public final class wt9 {
    public static final wt9 a;
    public static final wt9 b;
    public static final wt9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new wt9[]{r0, r1};
    }

    public static wt9 valueOf(String str) {
        return (wt9) Enum.valueOf(wt9.class, str);
    }

    public static wt9[] values() {
        return (wt9[]) c.clone();
    }
}
