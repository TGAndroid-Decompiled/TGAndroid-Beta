package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class zw5 extends whc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public ys9 s;
    public final hx5 w;

    public zw5(hx5 hx5Var, Context context) {
        super(hx5Var, context);
        this.w = hx5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hx5 hx5Var = this.w;
        hx5Var.L1.setTranslationY(ol.M(64.0f) + ol.M(6.0f) + (hx5Var.t1 - hx5Var.r0));
        float f = hx5Var.e2 + hx5Var.k2;
        t8b t8bVar = hx5Var.p1;
        if (t8bVar.getVisibility() != 0) {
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
        t8bVar.setTranslationY(hx5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hx5 hx5Var = this.w;
        if (view == hx5Var.L1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - ol.M(4.0f), getMeasuredWidth(), view.getY() + hx5Var.a2 + 1.0f);
            canvas.drawColor(lo2.o(xtb.w0(null, xtb.d6, false), (int) (hx5Var.X1 * 255.0f)));
            int o = lo2.o(xtb.w0(null, xtb.d7, false), (int) (hx5Var.X1 * 255.0f));
            Paint paint = this.n;
            paint.setColor(o);
            canvas.drawRect(0.0f, view.getY() + hx5Var.a2, getMeasuredWidth(), view.getY() + hx5Var.a2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ys9 ys9Var = this.s;
        if (ys9Var != null) {
            ((ckc) ys9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new ys9(view);
        }
    }
}
