package defpackage;
public final class w40 {
    public static final w40 a;
    public static final w40 b;
    public static final w40[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new w40[]{r0, r1};
    }

    public static w40 valueOf(String str) {
        return (w40) Enum.valueOf(w40.class, str);
    }

    public static w40[] values() {
        return (w40[]) c.clone();
    }
}
