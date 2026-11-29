package defpackage;
public final class xw9 {
    public static final xw9 a;
    public static final xw9 b;
    public static final xw9 c;
    public static final xw9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new xw9[]{r0, r1, r3};
    }

    public static xw9 valueOf(String str) {
        return (xw9) Enum.valueOf(xw9.class, str);
    }

    public static xw9[] values() {
        return (xw9[]) d.clone();
    }
}
