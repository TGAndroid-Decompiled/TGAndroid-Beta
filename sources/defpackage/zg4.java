package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class zg4 implements j99, k99 {
    public final kh4 a;

    public zg4(kh4 kh4Var) {
        this.a = kh4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        kh4 kh4Var = this.a;
        if (kh4Var.K.b() && !kh4Var.n && kh4Var.K.f((ih4) view)) {
            kh4Var.G.g1(true);
            return true;
        }
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        fh4 fh4Var;
        kh4 kh4Var = this.a;
        if (kh4Var.K.b()) {
            ih4 ih4Var = (ih4) view;
            if (kh4Var.n) {
                if (i != 0) {
                    int L = hm.L(6.0f);
                    RectF rectF = ih4Var.f;
                    float f3 = L;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        kh4Var.K.j(ih4Var.b.a);
                    }
                }
            } else if (i == kh4Var.L && (fh4Var = kh4Var.K) != null) {
                fh4Var.e();
            } else {
                kh4Var.i(ih4Var.b, i);
            }
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
