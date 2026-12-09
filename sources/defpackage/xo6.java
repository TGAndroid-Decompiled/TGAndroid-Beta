package defpackage;

import android.os.Build;
public final class xo6 implements Runnable {
    public final byte a;
    public final cp6 b;

    public xo6(cp6 cp6Var, byte b) {
        this.a = b;
        this.b = cp6Var;
    }

    @Override
    public final void run() {
        v45 v45Var;
        y45[] y45VarArr;
        byte b = this.a;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (v45Var = cp6Var.X) != null) {
                    v45Var.c.d = 0L;
                    cp6Var.Y.c.d = 0L;
                    cp6Var.d0();
                    return;
                }
                return;
            case 1:
                bm.E2(cp6Var.U);
                return;
            case 2:
                cp6Var.p0();
                return;
            case 3:
                ta1.k0(cp6Var);
                return;
            case 4:
                cp6Var.q0();
                return;
            case 5:
                new sr7(cp6Var, cp6Var.getParentActivity()).show();
                return;
            case 6:
                cp6Var.presentFragment(new ta1(lu2.k("needFinishFragment", false)));
                return;
            case 7:
                cp6Var.h0();
                return;
            case 8:
                cp6Var.i0(false);
                return;
            default:
                if (cp6Var.getParentActivity() != null && (y45VarArr = cp6Var.O) != null) {
                    y45 y45Var = y45VarArr[5];
                    float width = ((y45Var.getWidth() / 2.0f) + (cp6Var.b.getWidth() - ((y45Var.getX() + cp6Var.J.getX()) + y45Var.getWidth()))) / bm.p;
                    yl5 yl5Var = new yl5(cp6Var.getParentActivity(), 3);
                    cp6Var.U = yl5Var;
                    yl5Var.setTranslationY(bm.M(4.0f) + (-cp6Var.P));
                    cp6Var.U.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    cp6Var.U.q(false);
                    cp6Var.U.j(true);
                    cp6Var.U.u(kh6.M0(2131743887, null));
                    cp6Var.U.o(1.0f, (-width) + 7.33f);
                    cp6Var.b.addView(cp6Var.U, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    yl5 yl5Var2 = cp6Var.U;
                    yl5Var2.r0 = new xo6(cp6Var, (byte) 1);
                    yl5Var2.d = 8000L;
                    yl5Var2.w();
                    am5.r.b();
                    return;
                }
                return;
        }
    }
}
