package defpackage;

import android.os.Build;
public final class zm6 implements Runnable {
    public final byte a;
    public final en6 b;

    public zm6(en6 en6Var, byte b) {
        this.a = b;
        this.b = en6Var;
    }

    @Override
    public final void run() {
        a35 a35Var;
        d35[] d35VarArr;
        byte b = this.a;
        en6 en6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (a35Var = en6Var.X) != null) {
                    a35Var.c.d = 0L;
                    en6Var.Y.c.d = 0L;
                    en6Var.d0();
                    return;
                }
                return;
            case 1:
                en6Var.p0();
                return;
            case 2:
                ia1.k0(en6Var);
                return;
            case 3:
                en6Var.q0();
                return;
            case 4:
                new tp7(en6Var, en6Var.getParentActivity()).show();
                return;
            case 5:
                en6Var.presentFragment(new ia1(wt2.l("needFinishFragment", false)));
                return;
            case 6:
                en6Var.h0();
                return;
            case 7:
                en6Var.i0(false);
                return;
            case 8:
                if (en6Var.getParentActivity() != null && (d35VarArr = en6Var.O) != null) {
                    d35 d35Var = d35VarArr[5];
                    float width = ((d35Var.getWidth() / 2.0f) + (en6Var.b.getWidth() - ((d35Var.getX() + en6Var.J.getX()) + d35Var.getWidth()))) / ol.p;
                    ek5 ek5Var = new ek5(en6Var.getParentActivity(), 3);
                    en6Var.U = ek5Var;
                    ek5Var.setTranslationY(ol.M(4.0f) + (-en6Var.P));
                    en6Var.U.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
                    en6Var.U.q(false);
                    en6Var.U.j(true);
                    en6Var.U.u(of6.M0(2131743940, null));
                    en6Var.U.o(1.0f, (-width) + 7.33f);
                    en6Var.b.addView(en6Var.U, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ek5 ek5Var2 = en6Var.U;
                    ek5Var2.r0 = new zm6(en6Var, (byte) 9);
                    ek5Var2.d = 8000L;
                    ek5Var2.w();
                    gk5.r.b();
                    return;
                }
                return;
            default:
                ol.C2(en6Var.U);
                return;
        }
    }
}
