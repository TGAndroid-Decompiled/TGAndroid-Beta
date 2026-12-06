package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class yg6 extends ue9 {
    public final byte a;
    public final lh6 b;

    public yg6(lh6 lh6Var, byte b) {
        this.a = b;
        this.b = lh6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        lh6 lh6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && lh6Var.u0 && lh6Var.v0) {
                    ul.v1(lh6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                lh6Var.N = z;
                if (!z && lh6Var.I != null) {
                    lh6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                lh6 lh6Var = this.b;
                lh6Var.N0(false);
                if (lh6Var.I != null) {
                    lh6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
