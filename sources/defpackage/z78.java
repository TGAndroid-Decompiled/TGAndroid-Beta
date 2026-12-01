package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class z78 extends tb9 {
    public final boolean f3;
    public final j88 g3;

    public z78(j88 j88Var, Context context, ysb ysbVar, int i) {
        super(context, ysbVar);
        this.g3 = j88Var;
        this.f3 = i;
    }

    @Override
    public final Integer a1(int i) {
        j88 j88Var = this.g3;
        if ((i >= j88Var.c0 && i < j88Var.d0) || (i >= j88Var.e0 && i < j88Var.f0)) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        j88 j88Var = this.g3;
        p88 p88Var = j88Var.F;
        if (j88Var.H && p88Var != null && j88Var.G != null) {
            int save = canvas.save();
            canvas.translate(p88Var.getLeft() + j88Var.G.getLeft(), j88Var.G.getTop());
            p88Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z1b z1bVar;
        super.onLayout(z, i, i2, i3, i4);
        j88 j88Var = this.g3;
        j88Var.h();
        if (j88Var.L != null) {
            if (j88Var.K != null && j88Var.b()) {
                j88Var.K.o(false);
                return;
            }
            return;
        }
        q88 q88Var = j88Var.q0;
        if (this.f3) {
            z1bVar = q88Var.c;
        } else {
            z1bVar = q88Var.b;
        }
        if (z1bVar != null && j88Var.b()) {
            z1bVar.a();
        }
    }
}
