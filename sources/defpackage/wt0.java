package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class wt0 extends q0b {
    public final cu0 u3;

    public wt0(cu0 cu0Var, Context context) {
        super(context, null);
        this.u3 = cu0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        float f2;
        super.dispatchDraw(canvas);
        cu0 cu0Var = this.u3;
        ci5 ci5Var = cu0Var.h;
        zt0 zt0Var = cu0Var.I;
        int i3 = 0;
        if (cu0Var.n.b() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        zt0Var.setVisibility(i);
        if (ci5Var != null && ci5Var.g()) {
            ei5 ei5Var = ci5Var.c;
            int c = ei5Var.c(0);
            if (c < 1) {
                i2 = 0;
            } else {
                i2 = ((((ei5Var.q(c) ? 1 : 0) + (((ei5Var.k ? 1 : 0) + ei5Var.l) + (ei5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = (i2 * ei5Var.F) + ei5Var.a(0);
            float f3 = 0.0f;
            if (i2 > 0) {
                f2 = ei5Var.D;
            } else {
                f2 = 0.0f;
            }
            float f4 = a - f2;
            int c2 = ei5Var.c(1);
            if (c2 >= 1) {
                i3 = ((((ei5Var.q(c2) ? 1 : 0) + (((ei5Var.k ? 1 : 0) + ei5Var.l) + (ei5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            float a2 = (i3 * ei5Var.F) + ei5Var.a(1);
            if (i3 > 0) {
                f3 = ei5Var.D;
            }
            f = ((((a2 - f3) - f4) * ei5Var.G) + f4) - getPaddingTop();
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
        zt0Var.setTranslationY(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cu0 cu0Var = this.u3;
        ci5 ci5Var = cu0Var.h;
        if (ci5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            ci5Var.c();
        }
        cu0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
