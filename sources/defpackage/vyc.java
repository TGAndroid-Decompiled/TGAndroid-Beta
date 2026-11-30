package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class vyc extends FrameLayout {
    public final xyc a;

    public vyc(xyc xycVar, Context context) {
        super(context);
        this.a = xycVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        myc mycVar = this.a.j;
        mycVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mycVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
