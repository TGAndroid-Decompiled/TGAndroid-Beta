package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class xkc extends hx {
    private final Path h;
    public final zkc n;

    public xkc(zkc zkcVar, Context context) {
        super(context);
        this.n = zkcVar;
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
        zkc zkcVar = this.n;
        if (zkcVar.d) {
            rectF = gl.P;
            rectF.set(0.0f, -zkcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = gl.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + zkcVar.N));
        }
        float M = zkcVar.N - gl.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
