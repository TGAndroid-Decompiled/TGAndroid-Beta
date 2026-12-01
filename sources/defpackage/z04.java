package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class z04 extends ub9 {
    public boolean f3;
    public boolean g3;
    public final w34 h3;

    public z04(w34 w34Var, Context context) {
        super(context, null);
        this.h3 = w34Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vx2 e = vx2.e();
        w34 w34Var = this.h3;
        boolean h = e.h(motionEvent, w34Var.i0, w34Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w34 w34Var = this.h3;
        if (w34Var.r0 && w34Var.o0.H > 1) {
            this.f3 = true;
            w34Var.j0.g1(0, 0);
            w34Var.p0.setVisibility(0);
            w34Var.q0.k(0, 0);
            w34Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w34Var.k(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.g3) {
            this.h3.o0.f();
            this.g3 = true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
