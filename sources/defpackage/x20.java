package defpackage;

import android.app.Activity;
public final class x20 extends bi9 {
    public boolean f3;
    public final p30 g3;

    public x20(p30 p30Var, Activity activity) {
        super(activity, null);
        this.g3 = p30Var;
    }

    @Override
    public final boolean L0(float f) {
        p30 p30Var = this.g3;
        if (f < p30Var.t1.getY() - p30Var.n1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p30 p30Var = this.g3;
        int i5 = p30Var.h2;
        if (i5 != -1 && !p30Var.i1.o0) {
            this.f3 = true;
            p30Var.o1.g1(i5, p30Var.i2 - p30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            p30Var.h2 = -1;
        } else if (p30Var.g2) {
            p30Var.g2 = false;
            this.f3 = true;
            if (p30Var.I0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.f3 = false;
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
