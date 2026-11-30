package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class yg4 implements ga9, ha9 {
    public final ih4 a;

    public yg4(ih4 ih4Var) {
        this.a = ih4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        ih4 ih4Var = this.a;
        if (ih4Var.K.b() && !ih4Var.n && ih4Var.K.f((gh4) view)) {
            ih4Var.G.h1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        dh4 dh4Var;
        ih4 ih4Var = this.a;
        if (ih4Var.K.b()) {
            gh4 gh4Var = (gh4) view;
            if (ih4Var.n) {
                if (i != 0) {
                    int M = hl.M(6.0f);
                    RectF rectF = gh4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        ih4Var.K.j(gh4Var.b.a);
                    }
                }
            } else if (i == ih4Var.L && (dh4Var = ih4Var.K) != null) {
                dh4Var.e();
            } else {
                ih4Var.i(gh4Var.b, i);
            }
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
