package defpackage;
public final class yta {
    public static final yta a;
    public static final yta b;
    public static final yta[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new yta[]{r0, r1};
    }

    public static yta valueOf(String str) {
        return (yta) Enum.valueOf(yta.class, str);
    }

    public static yta[] values() {
        return (yta[]) c.clone();
    }
}
