package defpackage;

import android.graphics.Canvas;
public final class xdc extends hza {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        lza.a(canvas, getLayout());
        canvas.restore();
    }
}
