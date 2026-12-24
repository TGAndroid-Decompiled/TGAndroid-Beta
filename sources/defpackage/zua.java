package defpackage;
public final class zua {
    public static final zua a;
    public static final zua b;
    public static final zua[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new zua[]{r0, r1};
    }

    public static zua valueOf(String str) {
        return (zua) Enum.valueOf(zua.class, str);
    }

    public static zua[] values() {
        return (zua[]) c.clone();
    }
}
