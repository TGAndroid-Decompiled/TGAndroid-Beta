package defpackage;

import android.content.Context;
public final class zr0 extends ds0 {
    public final es0 w;

    public zr0(es0 es0Var, Context context) {
        super(es0Var, context);
        this.w = es0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        es0 es0Var = this.w;
        if (es0Var.r.getVisibility() == 0) {
            es0Var.x.f();
        }
        gab gabVar = es0Var.E;
        if (gabVar != null) {
            zcb zcbVar = this.e;
            if (zcbVar != null && zcbVar.C) {
                z = true;
            } else {
                z = false;
            }
            gabVar.e(z, true);
        }
    }
}
