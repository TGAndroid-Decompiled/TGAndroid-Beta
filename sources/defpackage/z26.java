package defpackage;
public final class z26 {
    public static final z26[] a = {new Enum("PUBLIC", 0), new Enum("PROTECTED", 1), new Enum("INTERNAL", 2), new Enum("PRIVATE", 3)};
    z26 EF5;

    public static z26 valueOf(String str) {
        return (z26) Enum.valueOf(z26.class, str);
    }

    public static z26[] values() {
        return (z26[]) a.clone();
    }
}
