package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class y08 implements x89 {
    public im0 a;
    private final Path b = new Path();
    public final im0 c;
    public final Paint d;
    public final l18 e;

    public y08(l18 l18Var, im0 im0Var, Paint paint) {
        this.e = l18Var;
        this.c = im0Var;
        this.d = paint;
    }

    @Override
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        l18 l18Var = this.e;
        j89 j89Var = l18Var.Q1;
        if (j89Var == null) {
            return;
        }
        j89Var.s(m99Var, true);
        l18Var.N0(false);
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
        l18 l18Var = this.e;
        if (!z && (em0Var = l18Var.U1) != null && em0Var.c()) {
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
                im0Var2 = new im0(l18Var.U1, l18Var.P1.getReactionsWindow().c, 0, false);
                this.a = im0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            im0Var2.e(f4, f5, l18Var.getMeasuredWidth() + f4, l18Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            im0Var.e(f6, f7, l18Var.getMeasuredWidth() + f6, l18Var.getMeasuredHeight() + f7);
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
