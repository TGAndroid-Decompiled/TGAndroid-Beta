package defpackage;

import android.graphics.Canvas;
public final class z6c extends osa {
    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        ssa.a(canvas, getLayout());
        canvas.restore();
    }
}
