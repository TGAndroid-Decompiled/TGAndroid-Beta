package defpackage;

import android.view.View;
import java.io.Serializable;
public final class z22 implements s22, b8f, c8f {
    public final f32 a;

    public z22(f32 f32Var) {
        this.a = f32Var;
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(d3fVar, view);
        return Boolean.TRUE;
    }

    @Override
    public final float get() {
        f32 f32Var = this.a;
        float bottom = f32Var.O.getBottom();
        cn3 cn3Var = f32Var.R;
        if (cn3Var == null) {
            return bottom;
        }
        return Math.max(bottom, nm.V1(bottom, ((cn3Var.getPaddingBottom() + (cn3Var.getPaddingTop() + cn3Var.getTop())) + cn3Var.getMetadata().g.a) - nm.M(14.0f), cn3Var.getMetadata().c.a));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.e0((d3f) obj, (View) obj2);
    }
}
