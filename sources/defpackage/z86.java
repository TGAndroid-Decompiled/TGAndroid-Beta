package defpackage;
public final class z86 {
    public static final z86[] a = {new Enum("SYNCHRONIZED", 0), new Enum("PUBLICATION", 1), new Enum("NONE", 2)};
    z86 EF5;

    public static z86 valueOf(String str) {
        return (z86) Enum.valueOf(z86.class, str);
    }

    public static z86[] values() {
        return (z86[]) a.clone();
    }
}
