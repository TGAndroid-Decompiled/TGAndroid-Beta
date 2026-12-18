package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class xs0 extends c0b {
    public final dt0 v3;

    public xs0(dt0 dt0Var, Context context) {
        super(context, null);
        this.v3 = dt0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        float f2;
        super.dispatchDraw(canvas);
        dt0 dt0Var = this.v3;
        zg5 zg5Var = dt0Var.h;
        at0 at0Var = dt0Var.I;
        int i3 = 0;
        if (dt0Var.n.b() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        at0Var.setVisibility(i);
        if (zg5Var != null && zg5Var.g()) {
            bh5 bh5Var = zg5Var.c;
            int c = bh5Var.c(0);
            if (c < 1) {
                i2 = 0;
            } else {
                i2 = ((((bh5Var.q(c) ? 1 : 0) + (((bh5Var.k ? 1 : 0) + bh5Var.l) + (bh5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = (i2 * bh5Var.F) + bh5Var.a(0);
            float f3 = 0.0f;
            if (i2 > 0) {
                f2 = bh5Var.D;
            } else {
                f2 = 0.0f;
            }
            float f4 = a - f2;
            int c2 = bh5Var.c(1);
            if (c2 >= 1) {
                i3 = ((((bh5Var.q(c2) ? 1 : 0) + (((bh5Var.k ? 1 : 0) + bh5Var.l) + (bh5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            float a2 = (i3 * bh5Var.F) + bh5Var.a(1);
            if (i3 > 0) {
                f3 = bh5Var.D;
            }
            f = ((((a2 - f3) - f4) * bh5Var.G) + f4) - getPaddingTop();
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
        at0Var.setTranslationY(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dt0 dt0Var = this.v3;
        zg5 zg5Var = dt0Var.h;
        if (zg5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            zg5Var.c();
        }
        dt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
