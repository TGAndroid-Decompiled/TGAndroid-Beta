package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class z08 implements z89 {
    public im0 a;
    private final Path b = new Path();
    public final im0 c;
    public final Paint d;
    public final m18 e;

    public z08(m18 m18Var, im0 im0Var, Paint paint) {
        this.e = m18Var;
        this.c = im0Var;
        this.d = paint;
    }

    @Override
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        m18 m18Var = this.e;
        k89 k89Var = m18Var.Q1;
        if (k89Var == null) {
            return;
        }
        k89Var.s(o99Var, true);
        m18Var.N0(false);
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        em0 em0Var;
        im0 im0Var = this.c;
        Paint paint2 = this.d;
        m18 m18Var = this.e;
        if (!z && (em0Var = m18Var.U1) != null && em0Var.c()) {
            if (z) {
                im0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            im0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            im0 im0Var2 = this.a;
            if (im0Var2 == null) {
                im0Var2 = new im0(m18Var.U1, m18Var.P1.getReactionsWindow().c, 0, false);
                this.a = im0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            im0Var2.e(f4, f5, m18Var.getMeasuredWidth() + f4, m18Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            im0Var.e(f6, f7, m18Var.getMeasuredWidth() + f6, m18Var.getMeasuredHeight() + f7);
            paint = im0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void r() {
    }
}
