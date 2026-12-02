package defpackage;
public final class w19 {
    public static final w19 a;
    public static final w19[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new w19[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static w19 valueOf(String str) {
        return (w19) Enum.valueOf(w19.class, str);
    }

    public static w19[] values() {
        return (w19[]) b.clone();
    }
}
