package defpackage;
public final class zy2 {
    public static final zy2 a;
    public static final zy2[] b;

    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        a = r0;
        b = new zy2[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static zy2 valueOf(String str) {
        return (zy2) Enum.valueOf(zy2.class, str);
    }

    public static zy2[] values() {
        return (zy2[]) b.clone();
    }
}
