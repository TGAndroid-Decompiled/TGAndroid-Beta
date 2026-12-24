package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class xt0 extends q1b {
    public final du0 u3;

    public xt0(du0 du0Var, Context context) {
        super(context, null);
        this.u3 = du0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        float f2;
        super.dispatchDraw(canvas);
        du0 du0Var = this.u3;
        gi5 gi5Var = du0Var.h;
        au0 au0Var = du0Var.I;
        int i3 = 0;
        if (du0Var.n.b() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        au0Var.setVisibility(i);
        if (gi5Var != null && gi5Var.g()) {
            ii5 ii5Var = gi5Var.c;
            int c = ii5Var.c(0);
            if (c < 1) {
                i2 = 0;
            } else {
                i2 = ((((ii5Var.q(c) ? 1 : 0) + (((ii5Var.k ? 1 : 0) + ii5Var.l) + (ii5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = (i2 * ii5Var.F) + ii5Var.a(0);
            float f3 = 0.0f;
            if (i2 > 0) {
                f2 = ii5Var.D;
            } else {
                f2 = 0.0f;
            }
            float f4 = a - f2;
            int c2 = ii5Var.c(1);
            if (c2 >= 1) {
                i3 = ((((ii5Var.q(c2) ? 1 : 0) + (((ii5Var.k ? 1 : 0) + ii5Var.l) + (ii5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            float a2 = (i3 * ii5Var.F) + ii5Var.a(1);
            if (i3 > 0) {
                f3 = ii5Var.D;
            }
            f = ((((a2 - f3) - f4) * ii5Var.G) + f4) - getPaddingTop();
        } else {
            int i4 = 0;
            while (i3 < getChildCount()) {
                int bottom = getChildAt(i3).getBottom() - getPaddingTop();
                if (bottom > i4) {
                    i4 = bottom;
                }
                i3++;
            }
            f = i4;
        }
        au0Var.setTranslationY(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        du0 du0Var = this.u3;
        gi5 gi5Var = du0Var.h;
        if (gi5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            gi5Var.c();
        }
        du0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
