package defpackage;

import android.os.Build;
public final class wp6 implements Runnable {
    public final byte a;
    public final bq6 b;

    public wp6(bq6 bq6Var, byte b) {
        this.a = b;
        this.b = bq6Var;
    }

    @Override
    public final void run() {
        p55 p55Var;
        s55[] s55VarArr;
        byte b = this.a;
        bq6 bq6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (p55Var = bq6Var.X) != null) {
                    p55Var.c.d = 0L;
                    bq6Var.Y.c.d = 0L;
                    bq6Var.e0();
                    return;
                }
                return;
            case 1:
                bm.E2(bq6Var.U);
                return;
            case 2:
                bq6Var.q0();
                return;
            case 3:
                wa1.l0(bq6Var);
                return;
            case 4:
                bq6Var.r0();
                return;
            case 5:
                new hs7(bq6Var, bq6Var.getParentActivity()).show();
                return;
            case 6:
                bq6Var.presentFragment(new wa1(zu2.j("needFinishFragment", false)));
                return;
            case 7:
                bq6Var.i0();
                return;
            case 8:
                bq6Var.j0(false);
                return;
            default:
                if (bq6Var.getParentActivity() != null && (s55VarArr = bq6Var.O) != null) {
                    s55 s55Var = s55VarArr[5];
                    float width = ((s55Var.getWidth() / 2.0f) + (bq6Var.b.getWidth() - ((s55Var.getX() + bq6Var.J.getX()) + s55Var.getWidth()))) / bm.p;
                    xm5 xm5Var = new xm5(bq6Var.getParentActivity(), 3);
                    bq6Var.U = xm5Var;
                    xm5Var.setTranslationY(bm.M(4.0f) + (-bq6Var.P));
                    bq6Var.U.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    bq6Var.U.q(false);
                    bq6Var.U.j(true);
                    bq6Var.U.u(ki6.M0(2131743857, null));
                    bq6Var.U.o(1.0f, (-width) + 7.33f);
                    bq6Var.b.addView(bq6Var.U, l3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    xm5 xm5Var2 = bq6Var.U;
                    xm5Var2.r0 = new wp6(bq6Var, (byte) 1);
                    xm5Var2.d = 8000L;
                    xm5Var2.w();
                    zm5.r.b();
                    return;
                }
                return;
        }
    }
}
