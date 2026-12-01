package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class z98 implements x89 {
    public final xa8 a;

    public z98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        xa8 xa8Var = this.a;
        if (!z) {
            xa8Var.d0(new we7(this, view, m99Var, z, z2));
        } else {
            ij.X(xa8Var.s2, xa8Var.r1, 1, new lw1(this, z, m99Var, view));
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        return this.a.G0();
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        xa8 xa8Var = this.a;
        Paint paint = xa8Var.d2;
        dp dpVar = xa8Var.F1;
        float f4 = -f2;
        float f5 = -f3;
        dpVar.j(f4, f5, xa8Var.getMeasuredWidth() + f4, xa8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) dpVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) dpVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void r() {
        ((ehb) this.a.G1).b(false);
    }

    @Override
    public final boolean t() {
        return false;
    }
}
