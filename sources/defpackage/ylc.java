package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class ylc extends ux {
    private final Path h;
    public final amc n;

    public ylc(amc amcVar, Context context) {
        super(context);
        this.n = amcVar;
        this.h = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        amc amcVar = this.n;
        if (amcVar.d) {
            rectF = ol.P;
            rectF.set(0.0f, -amcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = ol.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + amcVar.N));
        }
        float M = amcVar.N - ol.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
