package defpackage;
public final class xc5 extends yp {
    public final uf5 c;

    public xc5(uf5 uf5Var) {
        this.c = uf5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        pf5 pf5Var;
        int i3;
        int i4;
        int i5;
        if (uf5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!uf5.r5 && i >= (i3 = (pf5Var = this.c.E1).H) && i < (i4 = pf5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (uf5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (uf5.q5) {
                if (i6 == 1) {
                    return 6;
                }
                if (i6 != 2) {
                    return 2;
                }
                return 3;
            }
            return i5;
        }
        return i2;
    }
}
