package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class w24 extends di9 {
    public boolean g3;
    public final n54 h3;

    public w24(n54 n54Var, Context context) {
        super(context, null);
        this.h3 = n54Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.m2.g();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n54 n54Var = this.h3;
        if (!n54Var.f) {
            fz2 e = fz2.e();
            w24 w24Var = n54Var.E0;
            n54Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, w24Var, n54Var.g2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n54 n54Var = this.h3;
        if (n54Var.J0 && n54Var.z0.b() > 0) {
            this.g3 = true;
            n54Var.F0.g1(0, 0);
            n54Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n54Var.n(true);
    }

    @Override
    public final void q0(int i) {
        int i2;
        n54 n54Var = this.h3;
        i54 i54Var = n54Var.A0;
        if (n54Var.D0 != null) {
            b34 b34Var = n54Var.C0;
            if (n54Var.E0.canScrollVertically(-1)) {
                i2 = bm.i1();
            } else {
                i2 = 0;
            }
            b34Var.setUnderlineHeight(i2);
        }
        if (i54Var != null && getAdapter() == i54Var && i54Var.d == 0) {
            i54 i54Var2 = i54Var.P.x;
            if (!i54Var2.R.H0.G && !i54Var2.E) {
                if (n54Var.F0.M0() + 50 > i54Var.b()) {
                    h54 h54Var = i54Var.P;
                    Objects.requireNonNull(h54Var);
                    bm.g3(new v24(h54Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
