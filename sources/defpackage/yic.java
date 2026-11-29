package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class yic extends jy {
    private final Path h;
    public final ajc n;

    public yic(ajc ajcVar, Context context) {
        super(context);
        this.n = ajcVar;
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
        ajc ajcVar = this.n;
        if (ajcVar.d) {
            rectF = hm.P;
            rectF.set(0.0f, -ajcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = hm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + ajcVar.N));
        }
        float L = ajcVar.N - hm.L(3.0f);
        this.h.addRoundRect(rectF, L, L, Path.Direction.CW);
    }
}
