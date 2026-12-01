package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zi3 extends a86 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final xk3 L;
    public final yk3 M;

    public zi3(yk3 yk3Var, xk3 xk3Var) {
        this.M = yk3Var;
        this.L = xk3Var;
    }

    @Override
    public final int Q0() {
        xk3 xk3Var = this.L;
        if (xk3Var.s == 0 && this.M.x3() && xk3Var.w == 2) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void a0(qi2 qi2Var, sc9 sc9Var) {
        boolean z = r11.a;
        try {
            super.a0(qi2Var, sc9Var);
        } catch (IndexOutOfBoundsException e) {
            zd4.g(e, true);
            gl.d3(new yi3(this.L, (byte) 0));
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
        xk3 xk3Var = this.L;
        if (xk3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new kk(this, xk3Var, (byte) 14));
            this.K.addListener(new rh2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(q53.f);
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
    public final int n0(int r23, defpackage.qi2 r24, defpackage.sc9 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi3.n0(int, qi2, sc9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, sc9 sc9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, sc9Var, i);
            return;
        }
        c86 c86Var = new c86(recyclerView.getContext(), 0);
        c86Var.a = i;
        v0(c86Var);
    }
}
