package defpackage;

import android.graphics.Canvas;
public final class y79 extends ag9 {
    public l13 g3;
    public l89 h3;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.h3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        l13 l13Var = this.g3;
        if (l13Var != null) {
            l13Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        l89 l89Var = this.h3;
        if (l89Var != null) {
            l89Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
