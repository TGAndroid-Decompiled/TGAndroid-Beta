package defpackage;

import android.graphics.Canvas;
public final class xgc extends j1b {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        n1b.a(canvas, getLayout());
        canvas.restore();
    }
}
