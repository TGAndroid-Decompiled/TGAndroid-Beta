package defpackage;
public final class zk2 {
    public static final zk2 a;
    public static final zk2[] b;
    zk2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new zk2[]{r0, r1};
    }

    public static zk2 valueOf(String str) {
        return (zk2) Enum.valueOf(zk2.class, str);
    }

    public static zk2[] values() {
        return (zk2[]) b.clone();
    }
}
