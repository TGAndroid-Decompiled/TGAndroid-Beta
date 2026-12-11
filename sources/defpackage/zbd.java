package defpackage;
public final class zbd {
    public static final zbd a;
    public static final zbd b;
    public static final zbd c;
    public static final zbd d;
    public static final zbd e;
    public static final zbd f;
    public static final zbd h;
    public static final zbd n;
    public static final zbd r;
    public static final zbd[] s;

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
        w61 w61Var = w61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new zbd[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static zbd valueOf(String str) {
        return (zbd) Enum.valueOf(zbd.class, str);
    }

    public static zbd[] values() {
        return (zbd[]) s.clone();
    }
}
