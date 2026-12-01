package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class z3c extends b86 {
    public boolean I;
    public final w4c J;

    public z3c(w4c w4cVar) {
        this.J = w4cVar;
    }

    @Override
    public final void a0(qi2 qi2Var, vc9 vc9Var) {
        boolean z = r11.a;
        try {
            super.a0(qi2Var, vc9Var);
        } catch (IndexOutOfBoundsException e) {
            ae4.g(e, true);
            gl.d3(new ixb(this, (byte) 3));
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
    public final int n0(int r17, defpackage.qi2 r18, defpackage.vc9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3c.n0(int, qi2, vc9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, vc9Var, i);
            return;
        }
        d86 d86Var = new d86(recyclerView.getContext(), 0);
        d86Var.a = i;
        v0(d86Var);
    }
}
