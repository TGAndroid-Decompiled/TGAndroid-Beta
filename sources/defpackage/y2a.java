package defpackage;
public final class y2a {
    public static final y2a a;
    public static final y2a b;
    public static final y2a c;
    public static final y2a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new y2a[]{r0, r1, r3};
    }

    public static y2a valueOf(String str) {
        return (y2a) Enum.valueOf(y2a.class, str);
    }

    public static y2a[] values() {
        return (y2a[]) d.clone();
    }
}
