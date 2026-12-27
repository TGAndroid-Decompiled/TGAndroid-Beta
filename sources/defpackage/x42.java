package defpackage;

import android.view.View;
import java.io.Serializable;
public final class x42 implements q42, ohe, phe {
    public final d52 a;

    public x42(d52 d52Var) {
        this.a = d52Var;
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(lceVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final float get() {
        d52 d52Var = this.a;
        float bottom = d52Var.O.getBottom();
        cq3 cq3Var = d52Var.R;
        if (cq3Var == null) {
            return bottom;
        }
        return Math.max(bottom, an.V1(bottom, ((cq3Var.getPaddingBottom() + (cq3Var.getPaddingTop() + cq3Var.getTop())) + cq3Var.getMetadata().g.a) - an.M(14.0f), cq3Var.getMetadata().c.a));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.d0((lce) obj, (View) obj2);
    }
}
