package defpackage;
public abstract class xme {
    public static rz2 a(rz2 rz2Var, sz2 sz2Var) {
        sz2Var.getClass();
        if (hx5.a(rz2Var.getKey(), sz2Var)) {
            return rz2Var;
        }
        return null;
    }

    public static tz2 b(rz2 rz2Var, sz2 sz2Var) {
        sz2Var.getClass();
        if (hx5.a(rz2Var.getKey(), sz2Var)) {
            return g54.a;
        }
        return rz2Var;
    }

    public static tz2 c(rz2 rz2Var, tz2 tz2Var) {
        tz2Var.getClass();
        if (tz2Var == g54.a) {
            return rz2Var;
        }
        return (tz2) tz2Var.fold(rz2Var, new xo2((byte) 1));
    }
}
