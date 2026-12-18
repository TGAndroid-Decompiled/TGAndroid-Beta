package defpackage;

import android.view.View;
public final class yca extends pg3 {
    @Override
    public final boolean r(co9 co9Var, mg9 mg9Var, int i, int i2, int i3, int i4) {
        eda edaVar;
        dda ddaVar;
        View view = co9Var.a;
        if ((view instanceof eda) && (ddaVar = (edaVar = (eda) view).a) != null) {
            ddaVar.h = ddaVar.M;
            ddaVar.f = ddaVar.N;
            ddaVar.g = ddaVar.O;
            edaVar.b.e(true, 0.0f);
            edaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(co9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(co9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new og3(co9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(co9 co9Var) {
        return true;
    }
}
