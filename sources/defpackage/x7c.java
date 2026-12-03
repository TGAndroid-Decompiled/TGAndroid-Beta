package defpackage;
public final class x7c {
    public static final x7c d = new x7c(new v02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = gic.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public x7c(v02 v02Var) {
        this.a = v02Var.a;
        this.b = v02Var.b;
        this.c = v02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x7c.class == obj.getClass()) {
            x7c x7cVar = (x7c) obj;
            if (this.a == x7cVar.a && this.b == x7cVar.b && this.c == x7cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
