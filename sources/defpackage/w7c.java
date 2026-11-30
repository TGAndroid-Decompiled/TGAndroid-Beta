package defpackage;

import android.graphics.Canvas;
public final class w7c extends nta {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        rta.a(canvas, getLayout());
        canvas.restore();
    }
}
