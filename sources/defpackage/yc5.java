package defpackage;
public final class yc5 extends yp {
    public final vf5 c;

    public yc5(vf5 vf5Var) {
        this.c = vf5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        qf5 qf5Var;
        int i3;
        int i4;
        int i5;
        if (vf5.q5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!vf5.r5 && i >= (i3 = (qf5Var = this.c.E1).H) && i < (i4 = qf5Var.I)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (vf5.q5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (vf5.q5) {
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
