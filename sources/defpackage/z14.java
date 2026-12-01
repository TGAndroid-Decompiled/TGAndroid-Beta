package defpackage;
public final class z14 extends xo {
    public final x34 c;

    public z14(x34 x34Var) {
        this.c = x34Var;
    }

    @Override
    public final int i(int i) {
        x34 x34Var = this.c;
        h24 h24Var = x34Var.S;
        y14 y14Var = x34Var.R;
        bc9 adapter = x34Var.Q.getAdapter();
        x24 x24Var = x34Var.T;
        if (adapter == x24Var) {
            int d = x24Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return y14Var.J;
            }
        } else if ((x34Var.e0 && i == 0) || i == h24Var.d || i == h24Var.c || i == h24Var.f || h24Var.r.indexOfKey(i) >= 0 || h24Var.w.indexOfKey(i) >= 0) {
            return y14Var.J;
        }
        return 1;
    }
}
