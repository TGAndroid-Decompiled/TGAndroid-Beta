package defpackage;
public final class wx9 {
    public static final wx9 a;
    public static final wx9 b;
    public static final wx9 c;
    public static final wx9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new wx9[]{r0, r1, r3};
    }

    public static wx9 valueOf(String str) {
        return (wx9) Enum.valueOf(wx9.class, str);
    }

    public static wx9[] values() {
        return (wx9[]) d.clone();
    }
}
