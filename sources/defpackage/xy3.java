package defpackage;
public final class xy3 {
    public static final xy3 a;
    public static final xy3 b;
    public static final xy3 c;
    public static final xy3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new xy3[]{r0, r1, r3};
    }

    public static xy3 valueOf(String str) {
        return (xy3) Enum.valueOf(xy3.class, str);
    }

    public static xy3[] values() {
        return (xy3[]) d.clone();
    }
}
