package defpackage;
public final class z8c {
    public static final z8c a;
    public static final z8c b;
    public static final z8c c;
    public static final z8c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new z8c[]{r0, r1, r3};
    }

    public static z8c valueOf(String str) {
        return (z8c) Enum.valueOf(z8c.class, str);
    }

    public static z8c[] values() {
        return (z8c[]) d.clone();
    }
}
