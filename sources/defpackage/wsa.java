package defpackage;
public final class wsa {
    public static final wsa a;
    public static final wsa b;
    public static final wsa[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new wsa[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static wsa valueOf(String str) {
        return (wsa) Enum.valueOf(wsa.class, str);
    }

    public static wsa[] values() {
        return (wsa[]) c.clone();
    }
}
