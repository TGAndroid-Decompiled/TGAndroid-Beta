package defpackage;
public final class xsa {
    public static final xsa a;
    public static final xsa b;
    public static final xsa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new xsa[]{r0, r1};
    }

    public static xsa valueOf(String str) {
        return (xsa) Enum.valueOf(xsa.class, str);
    }

    public static xsa[] values() {
        return (xsa[]) c.clone();
    }
}
