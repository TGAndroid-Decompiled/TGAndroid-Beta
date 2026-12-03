package defpackage;

import android.graphics.Canvas;
public final class w9c extends lva {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        pva.a(canvas, getLayout());
        canvas.restore();
    }
}
