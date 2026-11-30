package defpackage;
public final class z04 extends yo {
    public final x24 c;

    public z04(x24 x24Var) {
        this.c = x24Var;
    }

    @Override
    public final int i(int i) {
        x24 x24Var = this.c;
        h14 h14Var = x24Var.S;
        y04 y04Var = x24Var.R;
        r99 adapter = x24Var.Q.getAdapter();
        x14 x14Var = x24Var.T;
        if (adapter == x14Var) {
            int d = x14Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return y04Var.J;
            }
        } else if ((x24Var.e0 && i == 0) || i == h14Var.d || i == h14Var.c || i == h14Var.f || h14Var.r.indexOfKey(i) >= 0 || h14Var.w.indexOfKey(i) >= 0) {
            return y04Var.J;
        }
        return 1;
    }
}
