package defpackage;
public final class x26 {
    public static final x26[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    x26 EF5;

    public static x26 valueOf(String str) {
        return (x26) Enum.valueOf(x26.class, str);
    }

    public static x26[] values() {
        return (x26[]) a.clone();
    }
}
