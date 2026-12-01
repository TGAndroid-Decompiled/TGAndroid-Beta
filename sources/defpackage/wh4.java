package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class wh4 implements ib9, jb9 {
    public final gi4 a;

    public wh4(gi4 gi4Var) {
        this.a = gi4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        gi4 gi4Var = this.a;
        if (gi4Var.K.b() && !gi4Var.n && gi4Var.K.k((ei4) view)) {
            gi4Var.G.i1(true);
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        bi4 bi4Var;
        gi4 gi4Var = this.a;
        if (gi4Var.K.b()) {
            ei4 ei4Var = (ei4) view;
            if (gi4Var.n) {
                if (i != 0) {
                    int M = gl.M(6.0f);
                    RectF rectF = ei4Var.f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        gi4Var.K.r(ei4Var.b.a);
                    }
                }
            } else if (i == gi4Var.L && (bi4Var = gi4Var.K) != null) {
                bi4Var.e();
            } else {
                gi4Var.i(ei4Var.b, i);
            }
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
