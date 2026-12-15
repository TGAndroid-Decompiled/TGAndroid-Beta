package defpackage;
public final class zta {
    public static final zta a;
    public static final zta b;
    public static final zta[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new zta[]{r0, r1};
    }

    public static zta valueOf(String str) {
        return (zta) Enum.valueOf(zta.class, str);
    }

    public static zta[] values() {
        return (zta[]) c.clone();
    }
}
