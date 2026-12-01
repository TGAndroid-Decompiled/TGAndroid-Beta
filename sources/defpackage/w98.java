package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class w98 implements v89 {
    public final ua8 a;

    public w98(ua8 ua8Var) {
        this.a = ua8Var;
    }

    @Override
    public final void j(View view, k99 k99Var, boolean z, boolean z2) {
        ua8 ua8Var = this.a;
        if (!z) {
            ua8Var.d0(new we7(this, view, k99Var, z, z2));
        } else {
            ij.X(ua8Var.s2, ua8Var.r1, 1, new lw1(this, z, k99Var, view));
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
        ua8 ua8Var = this.a;
        Paint paint = ua8Var.d2;
        dp dpVar = ua8Var.F1;
        float f4 = -f2;
        float f5 = -f3;
        dpVar.j(f4, f5, ua8Var.getMeasuredWidth() + f4, ua8Var.getMeasuredHeight() + f5);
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
        ((bhb) this.a.G1).b(false);
    }

    @Override
    public final boolean t() {
        return false;
    }
}
