package defpackage;

import android.graphics.Canvas;
public final class ye9 extends bn9 {
    public q23 j3;
    public lf9 k3;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.k3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        q23 q23Var = this.j3;
        if (q23Var != null) {
            q23Var.accept(canvas2);
        }
        super.dispatchDraw(canvas2);
        lf9 lf9Var = this.k3;
        if (lf9Var != null) {
            lf9Var.accept(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
