package defpackage;
public final class vv5 {
    public static final vv5 a;
    public static final vv5 b;
    public static final vv5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new vv5[]{r0, r1};
    }

    public static vv5 valueOf(String str) {
        return (vv5) Enum.valueOf(vv5.class, str);
    }

    public static vv5[] values() {
        return (vv5[]) c.clone();
    }
}
