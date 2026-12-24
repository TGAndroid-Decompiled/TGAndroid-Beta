package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class yx4 extends si9 {
    public final byte a;
    public final hy4 b;

    public yx4(hy4 hy4Var, byte b) {
        this.a = b;
        this.b = hy4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        hy4 hy4Var = this.b;
        switch (b) {
            case 0:
                hy4Var.invalidate();
                return;
            default:
                t7 t7Var = hy4Var.H;
                if (hy4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.x1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
