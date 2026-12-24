package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class z64 extends wo9 {
    public boolean j3;
    public final p94 k3;

    public z64(p94 p94Var, Context context) {
        super(context, null);
        this.k3 = p94Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.k3.p2.g();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        p94 p94Var = this.k3;
        if (!p94Var.f) {
            p13 e = p13.e();
            z64 z64Var = p94Var.H0;
            p94Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, z64Var, p94Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p94 p94Var = this.k3;
        if (p94Var.M0 && p94Var.C0.b() > 0) {
            this.j3 = true;
            p94Var.I0.g1(0, 0);
            p94Var.M0 = false;
            this.j3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        p94Var.n(true);
    }

    @Override
    public final void q0(int i) {
        int i2;
        p94 p94Var = this.k3;
        k94 k94Var = p94Var.D0;
        if (p94Var.G0 != null) {
            d74 d74Var = p94Var.F0;
            if (p94Var.H0.canScrollVertically(-1)) {
                i2 = cn.i1();
            } else {
                i2 = 0;
            }
            d74Var.setUnderlineHeight(i2);
        }
        if (k94Var != null && getAdapter() == k94Var && k94Var.d == 0) {
            k94 k94Var2 = k94Var.S.x;
            if (!k94Var2.U.K0.J && !k94Var2.H) {
                if (p94Var.I0.M0() + 50 > k94Var.b()) {
                    j94 j94Var = k94Var.S;
                    Objects.requireNonNull(j94Var);
                    cn.g3(new y64(j94Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.j3) {
            return;
        }
        super.requestLayout();
    }
}
