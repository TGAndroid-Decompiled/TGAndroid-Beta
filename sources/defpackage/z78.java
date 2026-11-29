package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class z78 implements w69 {
    public final x88 a;

    public z78(x88 x88Var) {
        this.a = x88Var;
    }

    @Override
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        x88 x88Var = this.a;
        if (!z) {
            x88Var.d0(new pd7(this, view, l79Var, z, z2));
        } else {
            jk.X(x88Var.s2, x88Var.r1, 1, new xw1(this, z, l79Var, view));
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return this.a.G0();
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        x88 x88Var = this.a;
        Paint paint = x88Var.d2;
        eq eqVar = x88Var.F1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, x88Var.getMeasuredWidth() + f4, x88Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) eqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void m() {
        ((cfb) this.a.G1).b(false);
    }

    @Override
    public final boolean n() {
        return false;
    }
}
