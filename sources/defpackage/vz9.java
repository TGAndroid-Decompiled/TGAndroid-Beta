package defpackage;
public final class vz9 {
    public static final vz9 a;
    public static final vz9 b;
    public static final vz9[] c;

    static {
        ?? r0 = new Enum("FRONT", 0);
        a = r0;
        ?? r1 = new Enum("BACK", 1);
        b = r1;
        c = new vz9[]{r0, r1};
    }

    public static vz9 valueOf(String str) {
        return (vz9) Enum.valueOf(vz9.class, str);
    }

    public static vz9[] values() {
        return (vz9[]) c.clone();
    }
}
