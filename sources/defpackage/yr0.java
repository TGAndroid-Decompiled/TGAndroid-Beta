package defpackage;

import android.content.Context;
public final class yr0 extends cs0 {
    public final ds0 w;

    public yr0(ds0 ds0Var, Context context) {
        super(ds0Var, context);
        this.w = ds0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        ds0 ds0Var = this.w;
        if (ds0Var.r.getVisibility() == 0) {
            ds0Var.x.f();
        }
        t8b t8bVar = ds0Var.E;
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
