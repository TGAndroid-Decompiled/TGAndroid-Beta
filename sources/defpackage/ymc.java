package defpackage;
public final class ymc {
    public static final ymc d = new ymc(new a32());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = ayc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public ymc(a32 a32Var) {
        this.a = a32Var.a;
        this.b = a32Var.b;
        this.c = a32Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ymc.class == obj.getClass()) {
            ymc ymcVar = (ymc) obj;
            if (this.a == ymcVar.a && this.b == ymcVar.b && this.c == ymcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
