package defpackage;

import android.graphics.Canvas;
public final class y8c extends oua {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        sua.a(canvas, getLayout());
        canvas.restore();
    }
}
