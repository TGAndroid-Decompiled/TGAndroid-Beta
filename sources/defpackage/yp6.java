package defpackage;

import android.os.Build;
public final class yp6 implements Runnable {
    public final byte a;
    public final dq6 b;

    public yp6(dq6 dq6Var, byte b) {
        this.a = b;
        this.b = dq6Var;
    }

    @Override
    public final void run() {
        d75 d75Var;
        g75[] g75VarArr;
        byte b = this.a;
        dq6 dq6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (d75Var = dq6Var.a0) != null) {
                    d75Var.c.d = 0L;
                    dq6Var.b0.c.d = 0L;
                    dq6Var.l0();
                    return;
                }
                return;
            case 1:
                nm.F2(dq6Var.X);
                return;
            case 2:
                dq6Var.x0();
                return;
            case 3:
                za1.s0(dq6Var);
                return;
            case 4:
                dq6Var.y0();
                return;
            case 5:
                new ls7(dq6Var, dq6Var.getParentActivity()).show();
                return;
            case 6:
                dq6Var.presentFragment(new za1(du2.m("needFinishFragment", false)));
                return;
            case 7:
                dq6Var.p0();
                return;
            case 8:
                dq6Var.q0(false);
                return;
            default:
                if (dq6Var.getParentActivity() != null && (g75VarArr = dq6Var.R) != null) {
                    g75 g75Var = g75VarArr[5];
                    float width = ((g75Var.getWidth() / 2.0f) + (dq6Var.b.getWidth() - ((g75Var.getX() + dq6Var.M.getX()) + g75Var.getWidth()))) / nm.p;
                    ym5 ym5Var = new ym5(dq6Var.getParentActivity(), 3);
                    dq6Var.X = ym5Var;
                    ym5Var.setTranslationY(nm.M(4.0f) + (-dq6Var.S));
                    dq6Var.X.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                    dq6Var.X.r(false);
                    dq6Var.X.j(true);
                    dq6Var.X.v(ki6.M0(2131743750, null));
                    dq6Var.X.p(1.0f, (-width) + 7.33f);
                    dq6Var.b.addView(dq6Var.X, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ym5 ym5Var2 = dq6Var.X;
                    ym5Var2.u0 = new yp6(dq6Var, (byte) 1);
                    ym5Var2.d = 8000L;
                    ym5Var2.y();
                    an5.r.b();
                    return;
                }
                return;
        }
    }
}
