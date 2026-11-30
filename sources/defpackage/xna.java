package defpackage;
public final class xna {
    public static final xna a;
    public static final xna b;
    public static final xna[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new xna[]{r0, r1};
    }

    public static xna valueOf(String str) {
        return (xna) Enum.valueOf(xna.class, str);
    }

    public static xna[] values() {
        return (xna[]) c.clone();
    }
}
