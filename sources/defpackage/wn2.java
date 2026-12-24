package defpackage;
public final class wn2 {
    public static final wn2 a;
    public static final wn2[] b;
    wn2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new wn2[]{r0, r1};
    }

    public static wn2 valueOf(String str) {
        return (wn2) Enum.valueOf(wn2.class, str);
    }

    public static wn2[] values() {
        return (wn2[]) b.clone();
    }
}
