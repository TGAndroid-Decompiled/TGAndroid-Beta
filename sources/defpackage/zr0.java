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
        t8b t8bVar = es0Var.E;
        if (t8bVar != null) {
            kbb kbbVar = this.e;
            if (kbbVar != null && kbbVar.C) {
                z = true;
            } else {
                z = false;
            }
            t8bVar.e(z, true);
        }
    }
}
