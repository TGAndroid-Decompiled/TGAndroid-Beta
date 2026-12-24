package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class yd8 extends bi9 {
    public final boolean f3;
    public final he8 g3;

    public yd8(he8 he8Var, Context context, k0c k0cVar, int i) {
        super(context, k0cVar);
        this.g3 = he8Var;
        this.f3 = i;
    }

    @Override
    public final Integer d1(int i) {
        he8 he8Var = this.g3;
        if ((i >= he8Var.c0 && i < he8Var.d0) || (i >= he8Var.e0 && i < he8Var.f0)) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        he8 he8Var = this.g3;
        ne8 ne8Var = he8Var.F;
        if (he8Var.H && ne8Var != null && he8Var.G != null) {
            int save = canvas.save();
            canvas.translate(ne8Var.getLeft() + he8Var.G.getLeft(), he8Var.G.getTop());
            ne8Var.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r8b r8bVar;
        super.onLayout(z, i, i2, i3, i4);
        he8 he8Var = this.g3;
        he8Var.h();
        if (he8Var.L != null) {
            if (he8Var.K != null && he8Var.b()) {
                he8Var.K.q(false);
                return;
            }
            return;
        }
        oe8 oe8Var = he8Var.q0;
        if (this.f3) {
            r8bVar = oe8Var.c;
        } else {
            r8bVar = oe8Var.b;
        }
        if (r8bVar != null && he8Var.b()) {
            r8bVar.a();
        }
    }
}
