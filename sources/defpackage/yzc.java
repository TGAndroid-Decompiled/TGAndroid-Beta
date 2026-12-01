package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class yzc extends FrameLayout {
    public final a0d a;

    public yzc(a0d a0dVar, Context context) {
        super(context);
        this.a = a0dVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        pzc pzcVar = this.a.j;
        pzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (pzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
