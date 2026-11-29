package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class yy7 implements w69 {
    public xm0 a;
    private final Path b = new Path();
    public final xm0 c;
    public final Paint d;
    public final mz7 e;

    public yy7(mz7 mz7Var, xm0 xm0Var, Paint paint) {
        this.e = mz7Var;
        this.c = xm0Var;
        this.d = paint;
    }

    @Override
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        mz7 mz7Var = this.e;
        i69 i69Var = mz7Var.Q1;
        if (i69Var == null) {
            return;
        }
        i69Var.s(l79Var, true);
        mz7Var.N0(false);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        tm0 tm0Var;
        xm0 xm0Var = this.c;
        Paint paint2 = this.d;
        mz7 mz7Var = this.e;
        if (!z && (tm0Var = mz7Var.U1) != null && tm0Var.c()) {
            if (z) {
                xm0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            xm0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            xm0 xm0Var2 = this.a;
            if (xm0Var2 == null) {
                xm0Var2 = new xm0(mz7Var.U1, mz7Var.P1.getReactionsWindow().c, 0, false);
                this.a = xm0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            xm0Var2.e(f4, f5, mz7Var.getMeasuredWidth() + f4, mz7Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            xm0Var.e(f6, f7, mz7Var.getMeasuredWidth() + f6, mz7Var.getMeasuredHeight() + f7);
            paint = xm0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final void m() {
    }
}
