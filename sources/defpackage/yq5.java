package defpackage;
public final class yq5 {
    public static final yq5 a;
    public static final yq5 b;
    public static final yq5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new yq5[]{r0, r1};
    }

    public static yq5 valueOf(String str) {
        return (yq5) Enum.valueOf(yq5.class, str);
    }

    public static yq5[] values() {
        return (yq5[]) c.clone();
    }
}
