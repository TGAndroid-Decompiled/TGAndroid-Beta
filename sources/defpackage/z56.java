package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class z56 extends hwc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public xg8 s;
    public final h66 w;

    public z56(h66 h66Var, Context context) {
        super(h66Var, context);
        this.w = h66Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        h66 h66Var = this.w;
        h66Var.O1.setTranslationY(cn.M(64.0f) + cn.M(6.0f) + (h66Var.w1 - h66Var.u0));
        float f = h66Var.h2 + h66Var.n2;
        plb plbVar = h66Var.s1;
        if (plbVar.getVisibility() != 0) {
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
        plbVar.setTranslationY(h66Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h66 h66Var = this.w;
        if (view == h66Var.O1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - cn.M(4.0f), getMeasuredWidth(), view.getY() + h66Var.d2 + 1.0f);
            canvas.drawColor(mr2.p(d7c.v0(null, d7c.X5, false), (int) (h66Var.a2 * 255.0f)));
            int p = mr2.p(d7c.v0(null, d7c.X6, false), (int) (h66Var.a2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + h66Var.d2, getMeasuredWidth(), view.getY() + h66Var.d2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xg8 xg8Var = this.s;
        if (xg8Var != null) {
            ((oyc) xg8Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new xg8(view);
        }
    }
}
