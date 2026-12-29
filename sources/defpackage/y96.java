package defpackage;
public final class y96 {
    public static final y96 a;
    public static final y96 b;
    public static final y96 c;
    public static final y96 d;
    public static final y96 e;
    public static final y96[] f;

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
        f = new y96[]{r0, r1, r3, r5, r7};
    }

    public static y96 valueOf(String str) {
        return (y96) Enum.valueOf(y96.class, str);
    }

    public static y96[] values() {
        return (y96[]) f.clone();
    }
}
