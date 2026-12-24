package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class y68 implements gf9 {
    public en0 a;
    private final Path b = new Path();
    public final en0 c;
    public final Paint d;
    public final l78 e;

    public y68(l78 l78Var, en0 en0Var, Paint paint) {
        this.e = l78Var;
        this.c = en0Var;
        this.d = paint;
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        l78 l78Var = this.e;
        te9 te9Var = l78Var.D1;
        if (te9Var == null) {
            return;
        }
        te9Var.s(vf9Var, true);
        l78Var.I0(false);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        an0 an0Var;
        en0 en0Var = this.c;
        Paint paint2 = this.d;
        l78 l78Var = this.e;
        if (!z && (an0Var = l78Var.H1) != null && an0Var.c()) {
            if (z) {
                en0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            en0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            en0 en0Var2 = this.a;
            if (en0Var2 == null) {
                en0Var2 = new en0(l78Var.H1, l78Var.C1.getReactionsWindow().c, 0, false);
                this.a = en0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            en0Var2.e(f4, f5, l78Var.getMeasuredWidth() + f4, l78Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            en0Var.e(f6, f7, l78Var.getMeasuredWidth() + f6, l78Var.getMeasuredHeight() + f7);
            paint = en0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final void y() {
    }
}
