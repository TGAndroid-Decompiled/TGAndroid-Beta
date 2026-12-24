package defpackage;

import android.content.Context;
public final class yt0 extends cu0 {
    public final du0 s;

    public yt0(du0 du0Var, Context context) {
        super(du0Var, context);
        this.s = du0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        omb ombVar = this.s.s;
        if (ombVar != null) {
            gpb gpbVar = this.e;
            if (gpbVar != null && gpbVar.C) {
                z = true;
            } else {
                z = false;
            }
            ombVar.e(z, true);
        }
    }
}
