package defpackage;

import android.content.Context;
public final class xt0 extends bu0 {
    public final cu0 s;

    public xt0(cu0 cu0Var, Context context) {
        super(cu0Var, context);
        this.s = cu0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        plb plbVar = this.s.s;
        if (plbVar != null) {
            hob hobVar = this.e;
            if (hobVar != null && hobVar.C) {
                z = true;
            } else {
                z = false;
            }
            plbVar.e(z, true);
        }
    }
}
