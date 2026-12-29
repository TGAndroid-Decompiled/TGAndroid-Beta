package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class wd8 extends ch9 {
    public final boolean i3;
    public final fe8 j3;

    public wd8(fe8 fe8Var, Context context, ule uleVar, int i) {
        super(context, uleVar);
        this.j3 = fe8Var;
        this.i3 = i;
    }

    @Override
    public final Integer d1(int i) {
        fe8 fe8Var = this.j3;
        if ((i >= fe8Var.f0 && i < fe8Var.g0) || (i >= fe8Var.h0 && i < fe8Var.i0)) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        fe8 fe8Var = this.j3;
        me8 me8Var = fe8Var.I;
        if (fe8Var.K && me8Var != null && fe8Var.J != null) {
            int save = canvas.save();
            canvas.translate(me8Var.getLeft() + fe8Var.J.getLeft(), fe8Var.J.getTop());
            me8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y6b y6bVar;
        super.onLayout(z, i, i2, i3, i4);
        fe8 fe8Var = this.j3;
        fe8Var.h();
        if (fe8Var.O != null) {
            if (fe8Var.N != null && fe8Var.b()) {
                fe8Var.N.r(false);
                return;
            }
            return;
        }
        ne8 ne8Var = fe8Var.t0;
        if (this.i3) {
            y6bVar = ne8Var.c;
        } else {
            y6bVar = ne8Var.b;
        }
        if (y6bVar != null && fe8Var.b()) {
            y6bVar.a();
        }
    }
}
