package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class yb8 implements vz7, vd {
    public final byte a;
    public final xc8 b;

    public yb8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 1:
                xc8Var.finishFragment();
                return;
            default:
                xc8Var.C0();
                return;
        }
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        xc8 xc8Var = this.b;
        xc8Var.c0 = I0;
        gc8 gc8Var = xc8Var.h.b;
        int i = I0.a;
        int paddingTop = gc8Var.getPaddingTop();
        uw5 uw5Var = xc8Var.c0;
        gc8Var.setPadding(i, paddingTop, uw5Var.c, bm.M(72.0f) + uw5Var.d);
        gc8 gc8Var2 = xc8Var.n.b;
        int i2 = xc8Var.c0.a;
        int paddingTop2 = gc8Var2.getPaddingTop();
        uw5 uw5Var2 = xc8Var.c0;
        gc8Var2.setPadding(i2, paddingTop2, uw5Var2.c, bm.M(72.0f) + uw5Var2.d);
        FrameLayout frameLayout = xc8Var.Q;
        uw5 uw5Var3 = xc8Var.c0;
        frameLayout.setPadding(uw5Var3.a, 0, uw5Var3.c, uw5Var3.d);
        return ndd.b;
    }
}
