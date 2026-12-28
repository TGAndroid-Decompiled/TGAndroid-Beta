package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class yrf extends FrameLayout {
    public final asf a;

    public yrf(asf asfVar, Context context) {
        super(context);
        this.a = asfVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        prf prfVar = this.a.j;
        prfVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (prfVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
