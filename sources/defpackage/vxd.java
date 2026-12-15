package defpackage;
public final class vxd {
    public static final vxd a;
    public static final vxd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new vxd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static vxd[] values() {
        return (vxd[]) b.clone();
    }
}
