package defpackage;
public abstract class wdh {
    public static fz2 a(fz2 fz2Var, gz2 gz2Var) {
        gz2Var.getClass();
        if (uy5.a(fz2Var.getKey(), gz2Var)) {
            return fz2Var;
        }
        return null;
    }

    public static hz2 b(fz2 fz2Var, gz2 gz2Var) {
        gz2Var.getClass();
        if (uy5.a(fz2Var.getKey(), gz2Var)) {
            return z54.a;
        }
        return fz2Var;
    }

    public static hz2 c(fz2 fz2Var, hz2 hz2Var) {
        hz2Var.getClass();
        if (hz2Var == z54.a) {
            return fz2Var;
        }
        return (hz2) hz2Var.fold(fz2Var, new to2((byte) 1));
    }
}
