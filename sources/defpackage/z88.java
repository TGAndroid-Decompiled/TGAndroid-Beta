package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class z88 implements lx7, te {
    public final byte a;
    public final w98 b;

    public z88(w98 w98Var, byte b) {
        this.a = b;
        this.b = w98Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        w98 w98Var = this.b;
        w98Var.f0 = J0;
        m30 m30Var = w98Var.h.b;
        int i = J0.a;
        int paddingTop = m30Var.getPaddingTop();
        ut5 ut5Var = w98Var.f0;
        m30Var.setPadding(i, paddingTop, ut5Var.c, pm.M(72.0f) + ut5Var.d);
        m30 m30Var2 = w98Var.n.b;
        int i2 = w98Var.f0.a;
        int paddingTop2 = m30Var2.getPaddingTop();
        ut5 ut5Var2 = w98Var.f0;
        m30Var2.setPadding(i2, paddingTop2, ut5Var2.c, pm.M(72.0f) + ut5Var2.d);
        FrameLayout frameLayout = w98Var.T;
        ut5 ut5Var3 = w98Var.f0;
        frameLayout.setPadding(ut5Var3.a, 0, ut5Var3.c, ut5Var3.d);
        return qbg.b;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        w98 w98Var = this.b;
        switch (b) {
            case 1:
                w98Var.finishFragment();
                return;
            default:
                w98Var.J0();
                return;
        }
    }
}
