package defpackage;

import android.content.Context;
public final class xr1 extends we2 {
    public final ov1 f;

    public xr1(ov1 ov1Var, Context context) {
        super(context);
        this.f = ov1Var;
    }

    @Override
    public final void a(boolean z) {
        ov1 ov1Var = this.f;
        ov1Var.E5();
        ov1Var.C5();
        ov1Var.F5();
        ov1Var.G5();
        us1 us1Var = ov1Var.Qb;
        if (us1Var != null) {
            us1Var.setTranslationY(ov1Var.V9 + getCurrentHeight());
        }
        if (z) {
            ov1Var.ca = true;
            ov1Var.Pc();
            return;
        }
        ov1Var.M7();
    }
}
