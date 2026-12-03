package defpackage;
public final class wk2 {
    public static final wk2 a;
    public static final wk2[] b;
    wk2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new wk2[]{r0, r1};
    }

    public static wk2 valueOf(String str) {
        return (wk2) Enum.valueOf(wk2.class, str);
    }

    public static wk2[] values() {
        return (wk2[]) b.clone();
    }
}
