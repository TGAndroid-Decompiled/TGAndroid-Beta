package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class ypc extends gy {
    private final Path h;
    public final aqc n;

    public ypc(aqc aqcVar, Context context) {
        super(context);
        this.n = aqcVar;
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
        aqc aqcVar = this.n;
        if (aqcVar.d) {
            rectF = bm.P;
            rectF.set(0.0f, -aqcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + aqcVar.N));
        }
        float M = aqcVar.N - bm.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
