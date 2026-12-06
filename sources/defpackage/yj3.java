package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class yj3 extends l96 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final wl3 L;
    public final xl3 M;

    public yj3(xl3 xl3Var, wl3 wl3Var) {
        this.M = xl3Var;
        this.L = wl3Var;
    }

    @Override
    public final int Q0() {
        wl3 wl3Var = this.L;
        if (wl3Var.s == 0 && this.M.x3() && wl3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        boolean z = j21.a;
        try {
            super.a0(ij2Var, bf9Var);
        } catch (IndexOutOfBoundsException e) {
            if4.g(e, true);
            ul.e3(new xj3(this.L, (byte) 0));
        }
    }

    @Override
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        wl3 wl3Var = this.L;
        if (wl3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new zk(this, wl3Var, (byte) 14));
            this.K.addListener(new ji2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(n63.f);
            this.K.start();
        }
    }

    @Override
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    @Override
    public final int n0(int r23, defpackage.ij2 r24, defpackage.bf9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj3.n0(int, ij2, bf9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, bf9Var, i);
            return;
        }
        n96 n96Var = new n96(recyclerView.getContext(), 0);
        n96Var.a = i;
        v0(n96Var);
    }
}
