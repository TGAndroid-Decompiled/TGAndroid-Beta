package defpackage;
public abstract class w4f {
    public static to8 a(to8 to8Var, to8 to8Var2) {
        if (to8Var != null) {
            ho4 ho4Var = to8Var.a;
            if (to8Var2 != null) {
                so8 so8Var = new so8();
                for (int i = 0; i < ho4Var.a.size(); i++) {
                    if (to8Var2.a(ho4Var.a(i))) {
                        so8Var.a.b(ho4Var.a(i));
                    }
                }
                return so8Var.b();
            }
        }
        return to8.b;
    }

    public static void b(xo8 xo8Var, b37 b37Var) {
        int i = b37Var.b;
        long j = b37Var.c;
        yu5 yu5Var = b37Var.a;
        if (i == -1) {
            if (xo8Var.m0(20)) {
                xo8Var.N0(yu5Var);
            } else if (!yu5Var.isEmpty()) {
                xo8Var.D0((kz6) yu5Var.get(0));
            }
        } else if (xo8Var.m0(20)) {
            xo8Var.T(yu5Var, b37Var.b, j);
        } else if (!yu5Var.isEmpty()) {
            xo8Var.r((kz6) yu5Var.get(0), j);
        }
    }
}
