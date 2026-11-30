package defpackage;
public final class y5c {
    public static final y5c d = new y5c(new xz1());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = egc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public y5c(xz1 xz1Var) {
        this.a = xz1Var.a;
        this.b = xz1Var.b;
        this.c = xz1Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y5c.class == obj.getClass()) {
            y5c y5cVar = (y5c) obj;
            if (this.a == y5cVar.a && this.b == y5cVar.b && this.c == y5cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
