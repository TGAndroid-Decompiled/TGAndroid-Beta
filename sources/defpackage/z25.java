package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class z25 extends lp9 {
    public final byte a;
    public final i35 b;

    public z25(i35 i35Var, byte b) {
        this.a = b;
        this.b = i35Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        i35 i35Var = this.b;
        switch (b) {
            case 0:
                i35Var.invalidate();
                return;
            default:
                t7 t7Var = i35Var.K;
                if (i35Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    cn.x1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
