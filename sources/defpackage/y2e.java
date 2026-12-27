package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class y2e extends xh6 {
    public boolean I;
    public final u3e J;

    public y2e(u3e u3eVar) {
        this.J = u3eVar;
    }

    @Override
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        boolean z = a41.a;
        try {
            super.a0(vl2Var, mp9Var);
        } catch (IndexOutOfBoundsException e) {
            mk4.g(e, true);
            an.h3(new oub(this, (byte) 25));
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
    public final int n0(int r17, defpackage.vl2 r18, defpackage.mp9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2e.n0(int, vl2, mp9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, mp9Var, i);
            return;
        }
        zh6 zh6Var = new zh6(recyclerView.getContext(), 0);
        zh6Var.a = i;
        v0(zh6Var);
    }
}
