package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class yi6 extends rg9 {
    public final byte a;
    public final lj6 b;

    public yi6(lj6 lj6Var, byte b) {
        this.a = b;
        this.b = lj6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        lj6 lj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && lj6Var.u0 && lj6Var.v0) {
                    bm.w1(lj6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                lj6Var.N = z;
                if (!z && lj6Var.I != null) {
                    lj6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                lj6 lj6Var = this.b;
                lj6Var.O0(false);
                if (lj6Var.I != null) {
                    lj6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
