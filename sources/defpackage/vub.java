package defpackage;
public final class vub {
    public static final vub a;
    public static final vub b;
    public static final vub c;
    public static final vub[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new vub[]{r0, r1, r3};
    }

    public static vub valueOf(String str) {
        return (vub) Enum.valueOf(vub.class, str);
    }

    public static vub[] values() {
        return (vub[]) d.clone();
    }
}
