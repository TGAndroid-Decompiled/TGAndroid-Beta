package defpackage;
public final class xr8 {
    public static final xr8 a;
    public static final xr8 b;
    public static final xr8 c;
    public static final xr8[] d;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        b = r1;
        ?? r3 = new Enum("HIGHEST", 2);
        c = r3;
        d = new xr8[]{r0, r1, r3};
    }

    public static xr8 valueOf(String str) {
        return (xr8) Enum.valueOf(xr8.class, str);
    }

    public static xr8[] values() {
        return (xr8[]) d.clone();
    }
}
