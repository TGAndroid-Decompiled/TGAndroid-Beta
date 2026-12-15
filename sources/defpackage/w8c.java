package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class w8c extends lb6 {
    public boolean I;
    public final s9c J;

    public w8c(s9c s9cVar) {
        this.J = s9cVar;
    }

    @Override
    public final void a0(yj2 yj2Var, yg9 yg9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, yg9Var);
        } catch (IndexOutOfBoundsException e) {
            zf4.g(e, true);
            bm.f3(new vtb(this, (byte) 16));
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
    public final int n0(int r17, defpackage.yj2 r18, defpackage.yg9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8c.n0(int, yj2, yg9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, yg9Var, i);
            return;
        }
        nb6 nb6Var = new nb6(recyclerView.getContext(), 0);
        nb6Var.a = i;
        v0(nb6Var);
    }
}
