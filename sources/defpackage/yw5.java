package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class yw5 extends vhc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public xs9 s;
    public final gx5 w;

    public yw5(gx5 gx5Var, Context context) {
        super(gx5Var, context);
        this.w = gx5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gx5 gx5Var = this.w;
        gx5Var.L1.setTranslationY(ol.M(64.0f) + ol.M(6.0f) + (gx5Var.t1 - gx5Var.r0));
        float f = gx5Var.e2 + gx5Var.k2;
        s8b s8bVar = gx5Var.p1;
        if (s8bVar.getVisibility() != 0) {
            this.f = f;
            this.h = f;
        } else {
            float f2 = this.h;
            if (f2 != f) {
                this.h = f;
                this.r = (f - this.f) * 0.10666667f;
            } else {
                f = f2;
            }
        }
        float f3 = this.f;
        if (f3 != f) {
            float f4 = this.r;
            float f5 = f3 + f4;
            this.f = f5;
            if (f4 > 0.0f && f5 > f) {
                this.f = f;
            } else if (f4 < 0.0f && f5 < f) {
                this.f = f;
            } else {
                invalidate();
            }
        }
        s8bVar.setTranslationY(gx5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gx5 gx5Var = this.w;
        if (view == gx5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - ol.M(4.0f), getMeasuredWidth(), view.getY() + gx5Var.a2 + 1.0f);
            canvas.drawColor(lo2.o(wtb.w0(null, wtb.d6, false), (int) (gx5Var.X1 * 255.0f)));
            int o = lo2.o(wtb.w0(null, wtb.d7, false), (int) (gx5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + gx5Var.a2, getMeasuredWidth(), view.getY() + gx5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xs9 xs9Var = this.s;
        if (xs9Var != null) {
            ((bkc) xs9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new xs9(view);
        }
    }
}
