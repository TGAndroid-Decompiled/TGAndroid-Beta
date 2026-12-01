package defpackage;
public final class xt9 {
    public static final xt9 a;
    public static final xt9 b;
    public static final xt9 c;
    public static final xt9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new xt9[]{r0, r1, r3};
    }

    public static xt9 valueOf(String str) {
        return (xt9) Enum.valueOf(xt9.class, str);
    }

    public static xt9[] values() {
        return (xt9[]) d.clone();
    }
}
