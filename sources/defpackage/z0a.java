package defpackage;

import android.view.View;
public final class z0a extends fd3 {
    @Override
    public final boolean r(vc9 vc9Var, z49 z49Var, int i, int i2, int i3, int i4) {
        f1a f1aVar;
        e1a e1aVar;
        View view = vc9Var.a;
        if ((view instanceof f1a) && (e1aVar = (f1aVar = (f1a) view).a) != null) {
            e1aVar.h = e1aVar.M;
            e1aVar.f = e1aVar.N;
            e1aVar.g = e1aVar.O;
            f1aVar.b.e(true, 0.0f);
            f1aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(vc9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(vc9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new ed3(vc9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(vc9 vc9Var) {
        return true;
    }
}
