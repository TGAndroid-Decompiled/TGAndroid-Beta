package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class w68 extends ra9 {
    public final boolean f3;
    public final g78 g3;

    public w68(g78 g78Var, Context context, trb trbVar, int i) {
        super(context, trbVar);
        this.g3 = g78Var;
        this.f3 = i;
    }

    @Override
    public final Integer Z0(int i) {
        g78 g78Var = this.g3;
        if ((i >= g78Var.c0 && i < g78Var.d0) || (i >= g78Var.e0 && i < g78Var.f0)) {
            return 0;
        }
        return super.Z0(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        g78 g78Var = this.g3;
        m78 m78Var = g78Var.F;
        if (g78Var.H && m78Var != null && g78Var.G != null) {
            int save = canvas.save();
            canvas.translate(m78Var.getLeft() + g78Var.G.getLeft(), g78Var.G.getTop());
            m78Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v0b v0bVar;
        super.onLayout(z, i, i2, i3, i4);
        g78 g78Var = this.g3;
        g78Var.h();
        if (g78Var.L != null) {
            if (g78Var.K != null && g78Var.b()) {
                g78Var.K.o(false);
                return;
            }
            return;
        }
        n78 n78Var = g78Var.q0;
        if (this.f3) {
            v0bVar = n78Var.c;
        } else {
            v0bVar = n78Var.b;
        }
        if (v0bVar != null && g78Var.b()) {
            v0bVar.a();
        }
    }
}
