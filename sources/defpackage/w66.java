package defpackage;
public final class w66 {
    public static final w66 a;
    public static final w66 b;
    public static final w66 c;
    public static final w66 d;
    public static final w66 e;
    public static final w66[] f;

    static {
        ?? r0 = new Enum("DESTROYED", 0);
        a = r0;
        ?? r1 = new Enum("INITIALIZED", 1);
        b = r1;
        ?? r3 = new Enum("CREATED", 2);
        c = r3;
        ?? r5 = new Enum("STARTED", 3);
        d = r5;
        ?? r7 = new Enum("RESUMED", 4);
        e = r7;
        f = new w66[]{r0, r1, r3, r5, r7};
    }

    public static w66 valueOf(String str) {
        return (w66) Enum.valueOf(w66.class, str);
    }

    public static w66[] values() {
        return (w66[]) f.clone();
    }
}
