package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class z1d extends FrameLayout {
    public final c2d a;

    public z1d(c2d c2dVar, Context context) {
        super(context);
        this.a = c2dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        v4d v4dVar = this.a.j;
        v4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (v4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
