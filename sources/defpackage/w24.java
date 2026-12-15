package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class w24 extends fg9 {
    public boolean h3;
    public final o54 i3;

    public w24(o54 o54Var, Context context) {
        super(context, null);
        this.i3 = o54Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.i3;
        if (!o54Var.f) {
            iz2 e = iz2.e();
            w24 w24Var = o54Var.E0;
            o54Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, w24Var, o54Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o54 o54Var = this.i3;
        if (o54Var.J0 && o54Var.z0.b() > 0) {
            this.h3 = true;
            o54Var.F0.g1(0, 0);
            o54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        o54Var.n(true);
    }

    @Override
    public final void p0(int i) {
        int i2;
        o54 o54Var = this.i3;
        j54 j54Var = o54Var.A0;
        if (o54Var.D0 != null) {
            b34 b34Var = o54Var.C0;
            if (o54Var.E0.canScrollVertically(-1)) {
                i2 = bm.h1();
            } else {
                i2 = 0;
            }
            b34Var.setUnderlineHeight(i2);
        }
        if (j54Var != null && getAdapter() == j54Var && j54Var.d == 0) {
            j54 j54Var2 = j54Var.P.x;
            if (!j54Var2.R.H0.G && !j54Var2.E) {
                if (o54Var.F0.M0() + 50 > j54Var.b()) {
                    i54 i54Var = j54Var.P;
                    Objects.requireNonNull(i54Var);
                    bm.f3(new v24(i54Var, (byte) 0));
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
