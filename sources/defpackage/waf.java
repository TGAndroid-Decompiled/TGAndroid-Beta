package defpackage;

import android.graphics.Canvas;
public final class waf extends ysa {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        cta.a(canvas, getLayout());
        canvas.restore();
    }
}
