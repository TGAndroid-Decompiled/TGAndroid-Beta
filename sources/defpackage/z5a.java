package defpackage;

import android.app.Activity;
public final class z5a extends lo3 {
    public final nm3 J0;
    public final Activity K0;
    public final ul3 L0;

    public z5a(ul3 ul3Var, Activity activity, nm3 nm3Var, int i, int i2, ve3 ve3Var, boolean z, nm3 nm3Var2, Activity activity2) {
        super(activity, nm3Var, i, i2, ve3Var, z);
        this.L0 = ul3Var;
        this.J0 = nm3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        tc9 tc9Var;
        int i = this.C0;
        super.f();
        ul3 ul3Var = this.L0;
        if (!ul3Var.L0 && (tc9Var = ul3Var.b0) != null) {
            tc9Var.A0(0);
            ul3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        ul3Var.c0.e(false, false);
    }
}
