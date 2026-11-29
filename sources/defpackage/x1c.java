package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x1c extends v66 {
    public boolean I;
    public final u2c J;

    public x1c(u2c u2cVar) {
        this.J = u2cVar;
    }

    @Override
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        boolean z = f21.a;
        try {
            super.a0(vi2Var, ua9Var);
        } catch (IndexOutOfBoundsException e) {
            fd4.g(e, true);
            hm.c3(new l0c(this, (byte) 2));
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
    public final int n0(int r17, defpackage.vi2 r18, defpackage.ua9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x1c.n0(int, vi2, ua9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, ua9Var, i);
            return;
        }
        x66 x66Var = new x66(recyclerView.getContext(), 0);
        x66Var.a = i;
        v0(x66Var);
    }
}
