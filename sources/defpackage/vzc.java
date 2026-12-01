package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class vzc extends FrameLayout {
    public final xzc a;

    public vzc(xzc xzcVar, Context context) {
        super(context);
        this.a = xzcVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        mzc mzcVar = this.a.j;
        mzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
