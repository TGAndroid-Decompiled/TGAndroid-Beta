package defpackage;

import android.view.View;
public final class w3a extends he3 {
    @Override
    public final boolean r(zf9 zf9Var, k89 k89Var, int i, int i2, int i3, int i4) {
        c4a c4aVar;
        b4a b4aVar;
        View view = zf9Var.a;
        if ((view instanceof c4a) && (b4aVar = (c4aVar = (c4a) view).a) != null) {
            b4aVar.h = b4aVar.M;
            b4aVar.f = b4aVar.N;
            b4aVar.g = b4aVar.O;
            c4aVar.b.e(true, 0.0f);
            c4aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(zf9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0) {
            if (i6 == 0) {
                v(zf9Var);
                return false;
            }
        } else {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.r.add(new ge3(zf9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override
    public final boolean t(zf9 zf9Var) {
        return true;
    }
}
