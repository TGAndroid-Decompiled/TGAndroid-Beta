package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class yzc extends FrameLayout {
    public final b0d a;

    public yzc(b0d b0dVar, Context context) {
        super(context);
        this.a = b0dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        r2d r2dVar = this.a.j;
        r2dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (r2dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
