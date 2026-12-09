package defpackage;
public final class x49 {
    public static final x49 a;
    public static final x49[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new x49[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static x49 valueOf(String str) {
        return (x49) Enum.valueOf(x49.class, str);
    }

    public static x49[] values() {
        return (x49[]) b.clone();
    }
}
