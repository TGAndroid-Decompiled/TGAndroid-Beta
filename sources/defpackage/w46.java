package defpackage;
public final class w46 {
    public static final w46 a;
    public static final w46 b;
    public static final w46 c;
    public static final w46 d;
    public static final w46 e;
    public static final w46[] f;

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
        f = new w46[]{r0, r1, r3, r5, r7};
    }

    public static w46 valueOf(String str) {
        return (w46) Enum.valueOf(w46.class, str);
    }

    public static w46[] values() {
        return (w46[]) f.clone();
    }
}
