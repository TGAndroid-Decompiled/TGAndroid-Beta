package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class za5 extends ri8 {
    public final jc5 T;

    public za5(jc5 jc5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = jc5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        jc5 jc5Var = this.T;
        ha5 ha5Var = jc5Var.h1;
        ja5 ja5Var = jc5Var.o4;
        if (f > 0.0f) {
            float x = jc5Var.b.getX() + ja5Var.getX();
            float y = jc5Var.b.getY() + ja5Var.getY();
            RectF rectF = gl.P;
            rectF.set(x, y, ha5Var.getMeasuredWidth() + x, ha5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            ja5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        ha5 ha5Var = this.T.h1;
        super.f();
        for (int i = 0; i < ha5Var.getChildCount(); i++) {
            ha5Var.getChildAt(i).invalidate();
        }
    }
}
