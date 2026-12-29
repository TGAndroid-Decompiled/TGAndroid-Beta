package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class xf8 implements me9 {
    public final tg8 a;

    public xf8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        tg8 tg8Var = this.a;
        if (!z) {
            tg8Var.X(new pj7(this, view, af9Var, z, z2));
        } else {
            qk.X(tg8Var.g2, tg8Var.f1, 1, new xw1(this, z, af9Var, view));
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return this.a.A0();
    }

    @Override
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        tg8 tg8Var = this.a;
        Paint paint = tg8Var.R1;
        qq qqVar = tg8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        qqVar.l(f4, f5, tg8Var.getMeasuredWidth() + f4, tg8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) qqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) qqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void b0() {
        ((cmb) this.a.u1).b(false);
    }

    @Override
    public final boolean n0() {
        return false;
    }
}
