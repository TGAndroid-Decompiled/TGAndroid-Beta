package defpackage;
public final class vx9 {
    public static final vx9 a;
    public static final vx9 b;
    public static final vx9 c;
    public static final vx9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new vx9[]{r0, r1, r3};
    }

    public static vx9 valueOf(String str) {
        return (vx9) Enum.valueOf(vx9.class, str);
    }

    public static vx9[] values() {
        return (vx9[]) d.clone();
    }
}
