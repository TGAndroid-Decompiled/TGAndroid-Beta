package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class x24 extends gg9 {
    public boolean h3;
    public final p54 i3;

    public x24(p54 p54Var, Context context) {
        super(context, null);
        this.i3 = p54Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        p54 p54Var = this.i3;
        if (!p54Var.f) {
            iz2 e = iz2.e();
            x24 x24Var = p54Var.E0;
            p54Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, x24Var, p54Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p54 p54Var = this.i3;
        if (p54Var.J0 && p54Var.z0.b() > 0) {
            this.h3 = true;
            p54Var.F0.g1(0, 0);
            p54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        p54Var.n(true);
    }

    @Override
    public final void p0(int i) {
        int i2;
        p54 p54Var = this.i3;
        k54 k54Var = p54Var.A0;
        if (p54Var.D0 != null) {
            c34 c34Var = p54Var.C0;
            if (p54Var.E0.canScrollVertically(-1)) {
                i2 = bm.h1();
            } else {
                i2 = 0;
            }
            c34Var.setUnderlineHeight(i2);
        }
        if (k54Var != null && getAdapter() == k54Var && k54Var.d == 0) {
            k54 k54Var2 = k54Var.P.x;
            if (!k54Var2.R.H0.G && !k54Var2.E) {
                if (p54Var.F0.M0() + 50 > k54Var.b()) {
                    j54 j54Var = k54Var.P;
                    Objects.requireNonNull(j54Var);
                    bm.f3(new w24(j54Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
