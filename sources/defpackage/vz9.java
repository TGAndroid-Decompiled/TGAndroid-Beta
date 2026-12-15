package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class vz9 extends rm0 {
    public final RectF l0;

    public vz9(wz9 wz9Var) {
        super(wz9Var, wz9Var, wz9Var);
        this.l0 = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.T.m;
        if (!rect.isEmpty() && this.c != 0) {
            RectF rectF = this.l0;
            rectF.set(rect);
            canvas.save();
            canvas.clipPath(m());
            f89.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
