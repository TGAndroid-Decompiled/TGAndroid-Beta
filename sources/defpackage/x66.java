package defpackage;
public final class x66 {
    public static final x66 a;
    public static final x66 b;
    public static final x66 c;
    public static final x66 d;
    public static final x66 e;
    public static final x66[] f;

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
        f = new x66[]{r0, r1, r3, r5, r7};
    }

    public static x66 valueOf(String str) {
        return (x66) Enum.valueOf(x66.class, str);
    }

    public static x66[] values() {
        return (x66[]) f.clone();
    }
}
