package defpackage;
public final class ypb {
    public static final ypb a;
    public static final ypb b;
    public static final ypb c;
    public static final ypb[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new ypb[]{r0, r1, r3};
    }

    public static ypb valueOf(String str) {
        return (ypb) Enum.valueOf(ypb.class, str);
    }

    public static ypb[] values() {
        return (ypb[]) d.clone();
    }
}
