package defpackage;
public final class w50 {
    public static final w50 a;
    public static final w50 b;
    public static final w50[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new w50[]{r0, r1};
    }

    public static w50 valueOf(String str) {
        return (w50) Enum.valueOf(w50.class, str);
    }

    public static w50[] values() {
        return (w50[]) c.clone();
    }
}
