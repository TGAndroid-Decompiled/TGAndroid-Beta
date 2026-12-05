package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class wc5 extends ke9 {
    public final nd5 a;

    public wc5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        dd9 dd9Var;
        nd5 nd5Var = this.a;
        vc5 vc5Var = nd5Var.F1;
        if (i == 0) {
            int M = pl.M(74.0f);
            vc5Var.getChildAt(0);
            if ((nd5Var.o2 - M) + nd5Var.r0 < a.getCurrentActionBarHeight() && vc5Var.canScrollVertically(1) && (dd9Var = (dd9) vc5Var.L(0)) != null) {
                View view = dd9Var.a;
                if (view.getTop() > 0) {
                    vc5Var.A0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        pk5 pk5Var = nd5Var.b2;
        if (pk5Var != null) {
            pk5Var.a();
        }
        pk5 pk5Var2 = nd5Var.c2;
        if (pk5Var2 != null) {
            pk5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        le2 le2Var;
        nd5 nd5Var = this.a;
        if (nd5Var.F1.getChildCount() > 0 && (le2Var = nd5Var.P2) != null) {
            if (!le2Var.u && !le2Var.t && nd5Var.N1.M0() > nd5Var.E1.G - 5) {
                nd5Var.P2.l(false);
            }
            nd5Var.A1();
            nd5Var.b.invalidate();
        }
    }
}
