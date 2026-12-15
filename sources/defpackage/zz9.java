package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class zz9 extends rm0 {
    public final RectF l0;

    public zz9(a0a a0aVar) {
        super(a0aVar, a0aVar, a0aVar);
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
            j89.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
