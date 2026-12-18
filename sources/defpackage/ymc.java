package defpackage;

import android.graphics.Canvas;
public final class ymc extends h7b {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        l7b.a(canvas, getLayout());
        canvas.restore();
    }
}
