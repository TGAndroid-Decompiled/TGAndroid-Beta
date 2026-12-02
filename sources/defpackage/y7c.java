package defpackage;
public final class y7c {
    public static final y7c d = new y7c(new v02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = hic.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public y7c(v02 v02Var) {
        this.a = v02Var.a;
        this.b = v02Var.b;
        this.c = v02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y7c.class == obj.getClass()) {
            y7c y7cVar = (y7c) obj;
            if (this.a == y7cVar.a && this.b == y7cVar.b && this.c == y7cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
