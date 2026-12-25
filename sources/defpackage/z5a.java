package defpackage;
public final class z5a {
    public static final z5a a;
    public static final z5a b;
    public static final z5a c;
    public static final z5a[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new z5a[]{r0, r1, r3};
    }

    public static z5a valueOf(String str) {
        return (z5a) Enum.valueOf(z5a.class, str);
    }

    public static z5a[] values() {
        return (z5a[]) d.clone();
    }
}
