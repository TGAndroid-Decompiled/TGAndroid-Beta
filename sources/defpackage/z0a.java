package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
public final class z0a extends in0 {
    public final RectF m0;

    public z0a(a1a a1aVar) {
        super(a1aVar, a1aVar, a1aVar);
        this.m0 = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.V.m;
        if (!rect.isEmpty() && this.c != 0) {
            RectF rectF = this.m0;
            rectF.set(rect);
            canvas.save();
            canvas.clipPath(m());
            p99.c(canvas, rectF, 0.0f, this.c / 255.0f);
            canvas.restore();
        }
    }
}
