package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class y98 extends td9 {
    public final boolean f3;
    public final ia8 g3;

    public y98(ia8 ia8Var, Context context, hvb hvbVar, int i) {
        super(context, hvbVar);
        this.g3 = ia8Var;
        this.f3 = i;
    }

    @Override
    public final Integer a1(int i) {
        ia8 ia8Var = this.g3;
        if ((i >= ia8Var.c0 && i < ia8Var.d0) || (i >= ia8Var.e0 && i < ia8Var.f0)) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ia8 ia8Var = this.g3;
        oa8 oa8Var = ia8Var.F;
        if (ia8Var.H && oa8Var != null && ia8Var.G != null) {
            int save = canvas.save();
            canvas.translate(oa8Var.getLeft() + ia8Var.G.getLeft(), ia8Var.G.getTop());
            oa8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f4b f4bVar;
        super.onLayout(z, i, i2, i3, i4);
        ia8 ia8Var = this.g3;
        ia8Var.h();
        if (ia8Var.L != null) {
            if (ia8Var.K != null && ia8Var.b()) {
                ia8Var.K.o(false);
                return;
            }
            return;
        }
        pa8 pa8Var = ia8Var.q0;
        if (this.f3) {
            f4bVar = pa8Var.c;
        } else {
            f4bVar = pa8Var.b;
        }
        if (f4bVar != null && ia8Var.b()) {
            f4bVar.a();
        }
    }
}
