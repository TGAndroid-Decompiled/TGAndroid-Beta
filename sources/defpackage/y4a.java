package defpackage;
public final class y4a {
    public static final y4a a;
    public static final y4a b;
    public static final y4a c;
    public static final y4a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new y4a[]{r0, r1, r3};
    }

    public static y4a valueOf(String str) {
        return (y4a) Enum.valueOf(y4a.class, str);
    }

    public static y4a[] values() {
        return (y4a[]) d.clone();
    }
}
