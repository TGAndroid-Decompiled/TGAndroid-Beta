package defpackage;
public abstract class xgh {
    public static final Object a(long j, uy2 uy2Var) {
        if (j > 0) {
            lc1 lc1Var = new lc1(1, dph.a(uy2Var));
            lc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(lc1Var.e).b(j, lc1Var);
            }
            Object q = lc1Var.q();
            if (q == qz2.a) {
                return q;
            }
        }
        return j4f.a;
    }

    public static final gh3 b(hz2 hz2Var) {
        gh3 gh3Var;
        fz2 fz2Var = hz2Var.get(dm5.b);
        if (fz2Var instanceof gh3) {
            gh3Var = (gh3) fz2Var;
        } else {
            gh3Var = null;
        }
        if (gh3Var == null) {
            return qd3.a;
        }
        return gh3Var;
    }
}
