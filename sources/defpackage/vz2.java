package defpackage;
public final class vz2 {
    public static final vz2 a;
    public static final vz2 b;
    public static final vz2[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new vz2[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static vz2 valueOf(String str) {
        return (vz2) Enum.valueOf(vz2.class, str);
    }

    public static vz2[] values() {
        return (vz2[]) c.clone();
    }
}
