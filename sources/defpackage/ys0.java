package defpackage;

import android.content.Context;
public final class ys0 extends ct0 {
    public final dt0 s;

    public ys0(dt0 dt0Var, Context context) {
        super(dt0Var, context);
        this.s = dt0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        rkb rkbVar = this.s.s;
        if (rkbVar != null) {
            inb inbVar = this.e;
            if (inbVar != null && inbVar.C) {
                z = true;
            } else {
                z = false;
            }
            rkbVar.e(z, true);
        }
    }
}
