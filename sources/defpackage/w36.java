package defpackage;
public final class w36 {
    public static final w36[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    w36 EF5;

    public static w36 valueOf(String str) {
        return (w36) Enum.valueOf(w36.class, str);
    }

    public static w36[] values() {
        return (w36[]) a.clone();
    }
}
