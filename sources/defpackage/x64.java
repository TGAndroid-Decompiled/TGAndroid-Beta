package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class x64 extends wn9 {
    public boolean j3;
    public final n94 k3;

    public x64(n94 n94Var, Context context) {
        super(context, null);
        this.k3 = n94Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.k3.p2.g();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n94 n94Var = this.k3;
        if (!n94Var.f) {
            n13 e = n13.e();
            x64 x64Var = n94Var.H0;
            n94Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, x64Var, n94Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n94 n94Var = this.k3;
        if (n94Var.M0 && n94Var.C0.b() > 0) {
            this.j3 = true;
            n94Var.I0.g1(0, 0);
            n94Var.M0 = false;
            this.j3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n94Var.n(true);
    }

    @Override
    public final void q0(int i) {
        int i2;
        n94 n94Var = this.k3;
        i94 i94Var = n94Var.D0;
        if (n94Var.G0 != null) {
            b74 b74Var = n94Var.F0;
            if (n94Var.H0.canScrollVertically(-1)) {
                i2 = cn.i1();
            } else {
                i2 = 0;
            }
            b74Var.setUnderlineHeight(i2);
        }
        if (i94Var != null && getAdapter() == i94Var && i94Var.d == 0) {
            i94 i94Var2 = i94Var.S.x;
            if (!i94Var2.U.K0.J && !i94Var2.H) {
                if (n94Var.I0.M0() + 50 > i94Var.b()) {
                    h94 h94Var = i94Var.S;
                    Objects.requireNonNull(h94Var);
                    cn.g3(new w64(h94Var, (byte) 0));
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
