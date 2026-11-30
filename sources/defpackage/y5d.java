package defpackage;
public final class y5d {
    public static final y5d a;
    public static final y5d b;
    public static final y5d c;
    public static final y5d d;
    public static final y5d e;
    public static final y5d f;
    public static final y5d h;
    public static final y5d n;
    public static final y5d r;
    public static final y5d[] s;

    static {
        ?? r0 = new Enum("INT", 0);
        a = r0;
        ?? r1 = new Enum("LONG", 1);
        b = r1;
        ?? r3 = new Enum("FLOAT", 2);
        c = r3;
        ?? r5 = new Enum("DOUBLE", 3);
        d = r5;
        ?? r7 = new Enum("BOOLEAN", 4);
        e = r7;
        ?? r9 = new Enum("STRING", 5);
        f = r9;
        o51 o51Var = o51.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new y5d[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static y5d valueOf(String str) {
        return (y5d) Enum.valueOf(y5d.class, str);
    }

    public static y5d[] values() {
        return (y5d[]) s.clone();
    }
}
