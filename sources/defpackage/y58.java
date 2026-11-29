package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class y58 extends u99 {
    public final boolean f3;
    public final i68 g3;

    public y58(i68 i68Var, Context context, wqb wqbVar, int i) {
        super(context, wqbVar);
        this.g3 = i68Var;
        this.f3 = i;
    }

    @Override
    public final Integer Y0(int i) {
        i68 i68Var = this.g3;
        if ((i >= i68Var.c0 && i < i68Var.d0) || (i >= i68Var.e0 && i < i68Var.f0)) {
            return 0;
        }
        return super.Y0(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        i68 i68Var = this.g3;
        o68 o68Var = i68Var.F;
        if (i68Var.H && o68Var != null && i68Var.G != null) {
            int save = canvas.save();
            canvas.translate(o68Var.getLeft() + i68Var.G.getLeft(), i68Var.G.getTop());
            o68Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vza vzaVar;
        super.onLayout(z, i, i2, i3, i4);
        i68 i68Var = this.g3;
        i68Var.h();
        if (i68Var.L != null) {
            if (i68Var.K != null && i68Var.b()) {
                i68Var.K.o(false);
                return;
            }
            return;
        }
        p68 p68Var = i68Var.q0;
        if (this.f3) {
            vzaVar = p68Var.c;
        } else {
            vzaVar = p68Var.b;
        }
        if (vzaVar != null && i68Var.b()) {
            vzaVar.a();
        }
    }
}
