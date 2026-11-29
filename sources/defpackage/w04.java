package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class w04 extends u99 {
    public boolean f3;
    public boolean g3;
    public final t34 h3;

    public w04(t34 t34Var, Context context) {
        super(context, null);
        this.h3 = t34Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        xx2 e = xx2.e();
        t34 t34Var = this.h3;
        boolean h = e.h(motionEvent, t34Var.i0, t34Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t34 t34Var = this.h3;
        if (t34Var.r0 && t34Var.o0.H > 1) {
            this.f3 = true;
            t34Var.j0.g1(0, 0);
            t34Var.p0.setVisibility(0);
            t34Var.q0.k(0, 0);
            t34Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        t34Var.k(true);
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
