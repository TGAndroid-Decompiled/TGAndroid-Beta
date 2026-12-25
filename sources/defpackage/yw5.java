package defpackage;
public final class yw5 {
    public static final yw5 a;
    public static final yw5 b;
    public static final yw5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new yw5[]{r0, r1};
    }

    public static yw5 valueOf(String str) {
        return (yw5) Enum.valueOf(yw5.class, str);
    }

    public static yw5[] values() {
        return (yw5[]) c.clone();
    }
}
