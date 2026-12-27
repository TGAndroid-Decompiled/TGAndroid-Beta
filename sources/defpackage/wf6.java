package defpackage;
public final class wf6 {
    public static final wf6 a;
    public static final wf6 b;
    public static final wf6 c;
    public static final wf6 d;
    public static final wf6 e;
    public static final wf6[] f;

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
        f = new wf6[]{r0, r1, r3, r5, r7};
    }

    public static wf6 valueOf(String str) {
        return (wf6) Enum.valueOf(wf6.class, str);
    }

    public static wf6[] values() {
        return (wf6[]) f.clone();
    }
}
