package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class w28 implements ya9 {
    public vm0 a;
    private final Path b = new Path();
    public final vm0 c;
    public final Paint d;
    public final j38 e;

    public w28(j38 j38Var, vm0 vm0Var, Paint paint) {
        this.e = j38Var;
        this.c = vm0Var;
        this.d = paint;
    }

    @Override
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        j38 j38Var = this.e;
        ka9 ka9Var = j38Var.U1;
        if (ka9Var == null) {
            return;
        }
        ka9Var.s(nb9Var, true);
        j38Var.P0(false);
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        rm0 rm0Var;
        vm0 vm0Var = this.c;
        Paint paint2 = this.d;
        j38 j38Var = this.e;
        if (!z && (rm0Var = j38Var.Y1) != null && rm0Var.c()) {
            if (z) {
                vm0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            vm0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            vm0 vm0Var2 = this.a;
            if (vm0Var2 == null) {
                vm0Var2 = new vm0(j38Var.Y1, j38Var.T1.getReactionsWindow().c, 0, false);
                this.a = vm0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            vm0Var2.e(f4, f5, j38Var.getMeasuredWidth() + f4, j38Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            vm0Var.e(f6, f7, j38Var.getMeasuredWidth() + f6, j38Var.getMeasuredHeight() + f7);
            paint = vm0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void s() {
    }
}
