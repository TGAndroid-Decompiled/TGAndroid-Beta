package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class xlc extends ux {
    private final Path h;
    public final zlc n;

    public xlc(zlc zlcVar, Context context) {
        super(context);
        this.n = zlcVar;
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
        zlc zlcVar = this.n;
        if (zlcVar.d) {
            rectF = ol.P;
            rectF.set(0.0f, -zlcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = ol.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + zlcVar.N));
        }
        float M = zlcVar.N - ol.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
