package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class wbc extends cc6 {
    public boolean I;
    public final scc J;

    public wbc(scc sccVar) {
        this.J = sccVar;
    }

    @Override
    public final void a0(yj2 yj2Var, zi9 zi9Var) {
        boolean z = l21.a;
        try {
            super.a0(yj2Var, zi9Var);
        } catch (IndexOutOfBoundsException e) {
            zf4.g(e, true);
            bm.g3(new eyb(this, (byte) 14));
        }
    }

    @Override
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    @Override
    public final int n0(int r17, defpackage.yj2 r18, defpackage.zi9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbc.n0(int, yj2, zi9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, zi9Var, i);
            return;
        }
        ec6 ec6Var = new ec6(recyclerView.getContext(), 0);
        ec6Var.a = i;
        v0(ec6Var);
    }
}
