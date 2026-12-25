package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class x25 extends lo9 {
    public final byte a;
    public final g35 b;

    public x25(g35 g35Var, byte b) {
        this.a = b;
        this.b = g35Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        g35 g35Var = this.b;
        switch (b) {
            case 0:
                g35Var.invalidate();
                return;
            default:
                t7 t7Var = g35Var.K;
                if (g35Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    cn.x1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
