package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class w78 extends qb9 {
    public final boolean f3;
    public final g88 g3;

    public w78(g88 g88Var, Context context, vsb vsbVar, int i) {
        super(context, vsbVar);
        this.g3 = g88Var;
        this.f3 = i;
    }

    @Override
    public final Integer a1(int i) {
        g88 g88Var = this.g3;
        if ((i >= g88Var.c0 && i < g88Var.d0) || (i >= g88Var.e0 && i < g88Var.f0)) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        g88 g88Var = this.g3;
        m88 m88Var = g88Var.F;
        if (g88Var.H && m88Var != null && g88Var.G != null) {
            int save = canvas.save();
            canvas.translate(m88Var.getLeft() + g88Var.G.getLeft(), g88Var.G.getTop());
            m88Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w1b w1bVar;
        super.onLayout(z, i, i2, i3, i4);
        g88 g88Var = this.g3;
        g88Var.h();
        if (g88Var.L != null) {
            if (g88Var.K != null && g88Var.b()) {
                g88Var.K.o(false);
                return;
            }
            return;
        }
        n88 n88Var = g88Var.q0;
        if (this.f3) {
            w1bVar = n88Var.c;
        } else {
            w1bVar = n88Var.b;
        }
        if (w1bVar != null && g88Var.b()) {
            w1bVar.a();
        }
    }
}
