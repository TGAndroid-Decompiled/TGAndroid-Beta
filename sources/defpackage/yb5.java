package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class yb5 extends hc9 {
    public final byte a;
    public final rd5 b;

    public yb5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        bb9 bb9Var;
        switch (this.a) {
            case 2:
                rd5 rd5Var = this.b;
                mx mxVar = rd5Var.I1;
                if (i == 0) {
                    int M = pm.M(74.0f);
                    mxVar.getChildAt(0);
                    if ((rd5Var.r2 - M) + rd5Var.u0 < a.getCurrentActionBarHeight() && mxVar.canScrollVertically(1) && (bb9Var = (bb9) mxVar.N(0)) != null) {
                        View view = bb9Var.a;
                        if (view.getTop() > 0) {
                            mxVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                xj5 xj5Var = rd5Var.e2;
                if (xj5Var != null) {
                    xj5Var.a();
                }
                xj5 xj5Var2 = rd5Var.f2;
                if (xj5Var2 != null) {
                    xj5Var2.a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ed2 ed2Var;
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.b.invalidate();
                return;
            case 1:
                rd5Var.b.invalidate();
                rd5Var.S3.invalidate();
                return;
            default:
                if (rd5Var.I1.getChildCount() > 0 && (ed2Var = rd5Var.S2) != null) {
                    if (!ed2Var.u && !ed2Var.t && rd5Var.Q1.M0() > rd5Var.H1.J - 5) {
                        rd5Var.S2.l(false);
                    }
                    rd5Var.B1();
                    rd5Var.b.invalidate();
                    return;
                }
                return;
        }
    }
}
