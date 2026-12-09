package defpackage;
public final class vv3 {
    public static final vv3 a;
    public static final vv3 b;
    public static final vv3 c;
    public static final vv3[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new vv3[]{r0, r1, r3};
    }

    public static vv3 valueOf(String str) {
        return (vv3) Enum.valueOf(vv3.class, str);
    }

    public static vv3[] values() {
        return (vv3[]) d.clone();
    }
}
