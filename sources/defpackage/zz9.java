package defpackage;

import android.view.View;
public final class zz9 extends lc3 {
    @Override
    public final boolean r(ub9 ub9Var, a49 a49Var, int i, int i2, int i3, int i4) {
        f0a f0aVar;
        e0a e0aVar;
        View view = ub9Var.a;
        if ((view instanceof f0a) && (e0aVar = (f0aVar = (f0a) view).a) != null) {
            e0aVar.h = e0aVar.M;
            e0aVar.f = e0aVar.N;
            e0aVar.g = e0aVar.O;
            f0aVar.b.e(true, 0.0f);
            f0aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ub9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(ub9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new kc3(ub9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(ub9 ub9Var) {
        return true;
    }
}
