package defpackage;
public final class y3c {
    public static final y3c a;
    public static final y3c b;
    public static final y3c c;
    public static final y3c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new y3c[]{r0, r1, r3};
    }

    public static y3c valueOf(String str) {
        return (y3c) Enum.valueOf(y3c.class, str);
    }

    public static y3c[] values() {
        return (y3c[]) d.clone();
    }
}
