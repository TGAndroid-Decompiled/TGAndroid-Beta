package defpackage;

import android.view.View;
public final class z2a extends yd3 {
    @Override
    public final boolean r(ue9 ue9Var, e79 e79Var, int i, int i2, int i3, int i4) {
        f3a f3aVar;
        e3a e3aVar;
        View view = ue9Var.a;
        if ((view instanceof f3a) && (e3aVar = (f3aVar = (f3a) view).a) != null) {
            e3aVar.h = e3aVar.M;
            e3aVar.f = e3aVar.N;
            e3aVar.g = e3aVar.O;
            f3aVar.b.e(true, 0.0f);
            f3aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ue9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(ue9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new xd3(ue9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(ue9 ue9Var) {
        return true;
    }
}
