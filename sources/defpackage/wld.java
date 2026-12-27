package defpackage;
public final class wld {
    public static final wld a;
    public static final wld b;
    public static final wld c;
    public static final wld[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new wld[]{r0, r1, r3};
    }

    public static wld valueOf(String str) {
        return (wld) Enum.valueOf(wld.class, str);
    }

    public static wld[] values() {
        return (wld[]) d.clone();
    }
}
