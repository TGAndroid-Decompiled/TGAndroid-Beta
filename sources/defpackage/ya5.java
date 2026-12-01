package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ya5 extends oi8 {
    public final jc5 T;

    public ya5(jc5 jc5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = jc5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        jc5 jc5Var = this.T;
        ga5 ga5Var = jc5Var.h1;
        ia5 ia5Var = jc5Var.o4;
        if (f > 0.0f) {
            float x = jc5Var.b.getX() + ia5Var.getX();
            float y = jc5Var.b.getY() + ia5Var.getY();
            RectF rectF = gl.P;
            rectF.set(x, y, ga5Var.getMeasuredWidth() + x, ga5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            ia5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        ga5 ga5Var = this.T.h1;
        super.f();
        for (int i = 0; i < ga5Var.getChildCount(); i++) {
            ga5Var.getChildAt(i).invalidate();
        }
    }
}
