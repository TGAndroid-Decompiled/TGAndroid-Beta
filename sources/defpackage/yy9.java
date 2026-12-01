package defpackage;
public final class yy9 {
    public static final yy9 a;
    public static final yy9 b;
    public static final yy9 c;
    public static final yy9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new yy9[]{r0, r1, r3};
    }

    public static yy9 valueOf(String str) {
        return (yy9) Enum.valueOf(yy9.class, str);
    }

    public static yy9[] values() {
        return (yy9[]) d.clone();
    }
}
