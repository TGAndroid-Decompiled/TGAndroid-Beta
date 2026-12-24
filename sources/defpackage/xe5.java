package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class xe5 extends qo8 {
    public final jg5 T;

    public xe5(jg5 jg5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = jg5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        jg5 jg5Var = this.T;
        fe5 fe5Var = jg5Var.h1;
        he5 he5Var = jg5Var.o4;
        if (f > 0.0f) {
            float x = jg5Var.b.getX() + he5Var.getX();
            float y = jg5Var.b.getY() + he5Var.getY();
            RectF rectF = bm.P;
            rectF.set(x, y, fe5Var.getMeasuredWidth() + x, fe5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            he5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        fe5 fe5Var = this.T.h1;
        super.f();
        for (int i = 0; i < fe5Var.getChildCount(); i++) {
            fe5Var.getChildAt(i).invalidate();
        }
    }
}
