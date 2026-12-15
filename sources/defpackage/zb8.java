package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class zb8 implements wz7, vd {
    public final byte a;
    public final yc8 b;

    public zb8(yc8 yc8Var, byte b) {
        this.a = b;
        this.b = yc8Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        yc8 yc8Var = this.b;
        switch (b) {
            case 1:
                yc8Var.finishFragment();
                return;
            default:
                yc8Var.C0();
                return;
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        yc8 yc8Var = this.b;
        yc8Var.c0 = I0;
        hc8 hc8Var = yc8Var.h.b;
        int i = I0.a;
        int paddingTop = hc8Var.getPaddingTop();
        vw5 vw5Var = yc8Var.c0;
        hc8Var.setPadding(i, paddingTop, vw5Var.c, bm.M(72.0f) + vw5Var.d);
        hc8 hc8Var2 = yc8Var.n.b;
        int i2 = yc8Var.c0.a;
        int paddingTop2 = hc8Var2.getPaddingTop();
        vw5 vw5Var2 = yc8Var.c0;
        hc8Var2.setPadding(i2, paddingTop2, vw5Var2.c, bm.M(72.0f) + vw5Var2.d);
        FrameLayout frameLayout = yc8Var.Q;
        vw5 vw5Var3 = yc8Var.c0;
        frameLayout.setPadding(vw5Var3.a, 0, vw5Var3.c, vw5Var3.d);
        return pdd.b;
    }
}
