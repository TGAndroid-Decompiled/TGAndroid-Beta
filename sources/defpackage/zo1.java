package defpackage;

import android.view.View;
public final class zo1 implements View.OnLongClickListener {
    public final byte a;
    public final cw1 b;

    public zo1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        u87 u87Var;
        u87 u87Var2;
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                return cw1Var.M9();
            case 1:
                cw1 cw1Var2 = this.b;
                byte b2 = cw1Var2.hc;
                if (b2 == 1 && (u87Var2 = cw1Var2.H5) != null) {
                    cw1Var2.k(u87Var2.f1(), 0, true, 0, true, 0);
                    return true;
                } else if (cw1Var2.x5 == null || b2 != 2 || (u87Var = cw1Var2.F5) == null) {
                    return false;
                } else {
                    cw1Var2.k(u87Var.f1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                u87 u87Var3 = cw1Var.v5;
                if (u87Var3 == null) {
                    return false;
                }
                if (!pl.g(u87Var3.T0)) {
                    return true;
                }
                new c41(n21.a(cw1Var.getParentActivity()), cw1Var.Da).k(false).j();
                return true;
        }
    }
}
