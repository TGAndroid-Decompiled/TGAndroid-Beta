package defpackage;
public final class wna {
    public static final wna a;
    public static final wna b;
    public static final wna[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new wna[]{r0, r1};
    }

    public static wna valueOf(String str) {
        return (wna) Enum.valueOf(wna.class, str);
    }

    public static wna[] values() {
        return (wna[]) c.clone();
    }
}
