package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class yte extends tb6 {
    public boolean I;
    public final uue J;

    public yte(uue uueVar) {
        this.J = uueVar;
    }

    @Override
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        boolean z = y21.a;
        try {
            super.a0(ij2Var, hg9Var);
        } catch (IndexOutOfBoundsException e) {
            tg4.g(e, true);
            nm.h3(new ghb(this, (byte) 28));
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
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    @Override
    public final int n0(int r17, defpackage.ij2 r18, defpackage.hg9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yte.n0(int, ij2, hg9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, hg9Var, i);
            return;
        }
        vb6 vb6Var = new vb6(recyclerView.getContext(), 0);
        vb6Var.a = i;
        v0(vb6Var);
    }
}
