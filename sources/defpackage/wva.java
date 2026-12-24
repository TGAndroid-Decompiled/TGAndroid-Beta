package defpackage;
public final class wva {
    public static final wva a;
    public static final wva b;
    public static final wva[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new wva[]{r0, r1};
    }

    public static wva valueOf(String str) {
        return (wva) Enum.valueOf(wva.class, str);
    }

    public static wva[] values() {
        return (wva[]) c.clone();
    }
}
