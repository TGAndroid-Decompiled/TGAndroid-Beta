package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class z14 extends pc9 {
    public boolean g3;
    public final r44 h3;

    public z14(r44 r44Var, Context context) {
        super(context, null);
        this.h3 = r44Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        r44 r44Var = this.h3;
        m44 m44Var = r44Var.A0;
        if (r44Var.D0 != null) {
            e24 e24Var = r44Var.C0;
            if (r44Var.E0.canScrollVertically(-1)) {
                i2 = ol.f1();
            } else {
                i2 = 0;
            }
            e24Var.setUnderlineHeight(i2);
        }
        if (m44Var != null && getAdapter() == m44Var && m44Var.d == 0) {
            m44 m44Var2 = m44Var.P.x;
            if (!m44Var2.R.H0.G && !m44Var2.E) {
                if (r44Var.F0.M0() + 50 > m44Var.b()) {
                    l44 l44Var = m44Var.P;
                    Objects.requireNonNull(l44Var);
                    ol.d3(new y14(l44Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        r44 r44Var = this.h3;
        if (!r44Var.f) {
            oy2 e = oy2.e();
            z14 z14Var = r44Var.E0;
            r44Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, z14Var, r44Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r44 r44Var = this.h3;
        if (r44Var.J0 && r44Var.z0.b() > 0) {
            this.g3 = true;
            r44Var.F0.g1(0, 0);
            r44Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        r44Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
