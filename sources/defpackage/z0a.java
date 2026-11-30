package defpackage;

import android.app.Activity;
public final class z0a extends fm3 {
    public final gk3 J0;
    public final Activity K0;
    public final mj3 L0;

    public z0a(mj3 mj3Var, Activity activity, gk3 gk3Var, int i, int i2, lc3 lc3Var, boolean z, gk3 gk3Var2, Activity activity2) {
        super(activity, gk3Var, i, i2, lc3Var, z);
        this.L0 = mj3Var;
        this.J0 = gk3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        yz9 yz9Var;
        int i = this.C0;
        super.f();
        mj3 mj3Var = this.L0;
        if (!mj3Var.L0 && (yz9Var = mj3Var.b0) != null) {
            yz9Var.y0(0);
            mj3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        mj3Var.c0.e(false, false);
    }
}
