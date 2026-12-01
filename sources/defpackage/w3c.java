package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class w3c extends a86 {
    public boolean I;
    public final t4c J;

    public w3c(t4c t4cVar) {
        this.J = t4cVar;
    }

    @Override
    public final void a0(qi2 qi2Var, sc9 sc9Var) {
        boolean z = r11.a;
        try {
            super.a0(qi2Var, sc9Var);
        } catch (IndexOutOfBoundsException e) {
            zd4.g(e, true);
            gl.d3(new cxb(this, (byte) 5));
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
    public final int n0(int r17, defpackage.qi2 r18, defpackage.sc9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3c.n0(int, qi2, sc9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, sc9 sc9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, sc9Var, i);
            return;
        }
        c86 c86Var = new c86(recyclerView.getContext(), 0);
        c86Var.a = i;
        v0(c86Var);
    }
}
