package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class yd0 extends FrameLayout {
    private Path a;
    public final Paint b;
    public final ge0 c;

    public yd0(ge0 ge0Var, Activity activity) {
        super(activity);
        this.c = ge0Var;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint = this.b;
        ord.m(paint);
        paint.setColor(ord.u0(ord.A8, this.c.getResourceProvider()));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.a.rewind();
        this.a.addRoundRect(rectF, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }
}
