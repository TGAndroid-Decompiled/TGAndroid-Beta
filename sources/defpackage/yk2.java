package defpackage;
public final class yk2 {
    public static final yk2 a;
    public static final yk2[] b;
    yk2 EF0;

    static {
        Enum r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        a = r1;
        b = new yk2[]{r0, r1};
    }

    public static yk2 valueOf(String str) {
        return (yk2) Enum.valueOf(yk2.class, str);
    }

    public static yk2[] values() {
        return (yk2[]) b.clone();
    }
}
