package defpackage;

import android.view.View;
public final class wo1 implements View.OnLongClickListener {
    public final byte a;
    public final yv1 b;

    public wo1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        dc7 dc7Var;
        dc7 dc7Var2;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                return yv1Var.X9();
            case 1:
                yv1 yv1Var2 = this.b;
                byte b2 = yv1Var2.wc;
                if (b2 == 1 && (dc7Var2 = yv1Var2.M5) != null) {
                    yv1Var2.l(dc7Var2.j1(), 0, true, 0, true, 0);
                    return true;
                } else if (yv1Var2.C5 == null || b2 != 2 || (dc7Var = yv1Var2.K5) == null) {
                    return false;
                } else {
                    yv1Var2.l(dc7Var.j1(), 0, true, 0, true, 0);
                    return true;
                }
            default:
                dc7 dc7Var3 = yv1Var.A5;
                if (dc7Var3 == null) {
                    return false;
                }
                if (!nm.g(dc7Var3.T0)) {
                    return true;
                }
                new v41(i31.a(yv1Var.getParentActivity()), yv1Var.Na).k(false).j();
                return true;
        }
    }
}
