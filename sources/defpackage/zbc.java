package defpackage;
public final class zbc {
    public static final zbc d = new zbc(new b12());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = gmc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public zbc(b12 b12Var) {
        this.a = b12Var.a;
        this.b = b12Var.b;
        this.c = b12Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zbc.class == obj.getClass()) {
            zbc zbcVar = (zbc) obj;
            if (this.a == zbcVar.a && this.b == zbcVar.b && this.c == zbcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
