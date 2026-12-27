package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class zk5 extends fp9 {
    public final pl5 a;

    public zk5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yn9 yn9Var;
        pl5 pl5Var = this.a;
        yk5 yk5Var = pl5Var.I1;
        if (i == 0) {
            int M = an.M(74.0f);
            yk5Var.getChildAt(0);
            if ((pl5Var.r2 - M) + pl5Var.u0 < a.getCurrentActionBarHeight() && yk5Var.canScrollVertically(1) && (yn9Var = (yn9) yk5Var.N(0)) != null) {
                View view = yn9Var.a;
                if (view.getTop() > 0) {
                    yk5Var.C0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        os5 os5Var = pl5Var.e2;
        if (os5Var != null) {
            os5Var.a();
        }
        os5 os5Var2 = pl5Var.f2;
        if (os5Var2 != null) {
            os5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wg2 wg2Var;
        pl5 pl5Var = this.a;
        if (pl5Var.I1.getChildCount() > 0 && (wg2Var = pl5Var.S2) != null) {
            if (!wg2Var.u && !wg2Var.t && pl5Var.Q1.M0() > pl5Var.H1.J - 5) {
                pl5Var.S2.l(false);
            }
            pl5Var.B1();
            pl5Var.b.invalidate();
        }
    }
}
