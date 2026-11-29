package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class yu5 extends xec {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public gq9 s;
    public final gv5 w;

    public yu5(gv5 gv5Var, Context context) {
        super(gv5Var, context);
        this.w = gv5Var;
        this.n = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gv5 gv5Var = this.w;
        gv5Var.P1.setTranslationY(hm.L(64.0f) + hm.L(6.0f) + (gv5Var.x1 - gv5Var.t0));
        float f = gv5Var.i2 + gv5Var.o2;
        v5b v5bVar = gv5Var.t1;
        if (v5bVar.getVisibility() != 0) {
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
        v5bVar.setTranslationY(gv5Var.x1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gv5 gv5Var = this.w;
        if (view == gv5Var.P1) {
            canvas.save();
            canvas.clipRect(0.0f, view.getY() - hm.L(4.0f), getMeasuredWidth(), view.getY() + gv5Var.e2 + 1.0f);
            canvas.drawColor(co2.p(brb.w0(null, brb.d6, false), (int) (gv5Var.b2 * 255.0f)));
            int p = co2.p(brb.w0(null, brb.d7, false), (int) (gv5Var.b2 * 255.0f));
            Paint paint = this.n;
            paint.setColor(p);
            canvas.drawRect(0.0f, view.getY() + gv5Var.e2, getMeasuredWidth(), view.getY() + gv5Var.e2 + 1.0f, paint);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq9 gq9Var = this.s;
        if (gq9Var != null) {
            ((dhc) gq9Var.b).b = true;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        if (view == this.w.n2 && this.s == null) {
            this.s = new gq9(view);
        }
    }
}
