package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class x85 extends fg8 {
    public final ha5 T;

    public x85(ha5 ha5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = ha5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        ha5 ha5Var = this.T;
        f85 f85Var = ha5Var.l1;
        h85 h85Var = ha5Var.s4;
        if (f > 0.0f) {
            float x = ha5Var.b.getX() + h85Var.getX();
            float y = ha5Var.b.getY() + h85Var.getY();
            RectF rectF = gl.P;
            rectF.set(x, y, f85Var.getMeasuredWidth() + x, f85Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            h85Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        f85 f85Var = this.T.l1;
        super.f();
        for (int i = 0; i < f85Var.getChildCount(); i++) {
            f85Var.getChildAt(i).invalidate();
        }
    }
}
