package defpackage;
public final class wpd {
    public static final wpd a;
    public static final wpd b;
    public static final wpd c;
    public static final wpd d;
    public static final wpd e;
    public static final wpd f;
    public static final wpd h;
    public static final wpd n;
    public static final wpd r;
    public static final wpd[] s;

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
        o81 o81Var = o81.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new wpd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static wpd valueOf(String str) {
        return (wpd) Enum.valueOf(wpd.class, str);
    }

    public static wpd[] values() {
        return (wpd[]) s.clone();
    }
}
