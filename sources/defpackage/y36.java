package defpackage;
public final class y36 {
    public static final y36[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    y36 EF5;

    public static y36 valueOf(String str) {
        return (y36) Enum.valueOf(y36.class, str);
    }

    public static y36[] values() {
        return (y36[]) a.clone();
    }
}
