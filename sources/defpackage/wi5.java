package defpackage;
public final class wi5 extends zq {
    public final ul5 c;

    public wi5(ul5 ul5Var) {
        this.c = ul5Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        pl5 pl5Var;
        int i3;
        int i4;
        int i5;
        if (ul5.t5) {
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (!ul5.u5 && i >= (i3 = (pl5Var = this.c.H1).K) && i < (i4 = pl5Var.L)) {
            int i6 = i4 - i3;
            if (i == i4 - 1 && (ul5.t5 || i6 % 2 != 0)) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            if (ul5.t5) {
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
