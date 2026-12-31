package defpackage;

import android.graphics.Canvas;
public final class y39 extends rb9 {
    public cz2 i3;
    public n49 j3;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.j3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        cz2 cz2Var = this.i3;
        if (cz2Var != null) {
            cz2Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        n49 n49Var = this.j3;
        if (n49Var != null) {
            n49Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
