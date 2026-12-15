package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class wj4 implements tf9, uf9 {
    public final gk4 a;

    public wj4(gk4 gk4Var) {
        this.a = gk4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        gk4 gk4Var = this.a;
        if (gk4Var.K.b() && !gk4Var.n && gk4Var.K.f((ek4) view)) {
            gk4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        bk4 bk4Var;
        gk4 gk4Var = this.a;
        if (gk4Var.K.b()) {
            ek4 ek4Var = (ek4) view;
            if (gk4Var.n) {
                if (i != 0) {
                    int M = bm.M(6.0f);
                    RectF rectF = ek4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        gk4Var.K.v(ek4Var.b.a);
                    }
                }
            } else if (i == gk4Var.L && (bk4Var = gk4Var.K) != null) {
                bk4Var.d();
            } else {
                gk4Var.i(ek4Var.b, i);
            }
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
