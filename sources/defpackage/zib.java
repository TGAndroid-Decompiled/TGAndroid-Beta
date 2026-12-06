package defpackage;

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;
public final class zib extends jt8 {
    public final kjb D0;

    public zib(kjb kjbVar, Activity activity, wm0 wm0Var, r10 r10Var) {
        super(activity, wm0Var, r10Var);
        this.D0 = kjbVar;
    }

    @Override
    public final void a() {
        ufb ufbVar = this.d;
        if (ufbVar != null && !ufbVar.u) {
            if (this.n != null) {
                Matrix matrix = ufbVar.n0;
                Matrix matrix2 = this.a0;
                matrix2.set(matrix);
                float width = 1.0f / getWidth();
                int i = this.d.k0;
                if (i < 0) {
                    i = this.f;
                }
                float f = width * i;
                float height = 1.0f / getHeight();
                int i2 = this.d.l0;
                if (i2 < 0) {
                    i2 = this.h;
                }
                matrix2.preScale(f, height * i2);
                matrix2.postScale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                Matrix matrix3 = this.k0;
                matrix3.reset();
                this.j0.invert(matrix3);
                this.n.setTransform(matrix2);
                this.n.invalidate();
            }
            invalidate();
        }
        this.D0.h();
    }

    @Override
    public final void h() {
        oib oibVar;
        kjb kjbVar = this.D0;
        ufb ufbVar = kjbVar.L1;
        if (ufbVar != null && ufbVar.u && ufbVar.K && (oibVar = kjbVar.w1) != null && oibVar.r0 != null) {
            for (int i = 0; i < kjbVar.w1.r0.getChildCount(); i++) {
                View childAt = kjbVar.w1.r0.getChildAt(i);
                if (childAt instanceof u87) {
                    ((u87) childAt).s();
                }
            }
        }
    }
}
