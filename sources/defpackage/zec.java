package defpackage;
public final class zec {
    public static final zec d = new zec(new u02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = spc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public zec(u02 u02Var) {
        this.a = u02Var.a;
        this.b = u02Var.b;
        this.c = u02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zec.class == obj.getClass()) {
            zec zecVar = (zec) obj;
            if (this.a == zecVar.a && this.b == zecVar.b && this.c == zecVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
