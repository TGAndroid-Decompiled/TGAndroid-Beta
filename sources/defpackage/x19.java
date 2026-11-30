package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class x19 extends k19 {
    public final z19 N;

    public x19(z19 z19Var, Activity activity, int i, w19 w19Var) {
        super(activity, i, w19Var);
        this.N = z19Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        z19 z19Var = this.N;
        float min = Math.min(getHeight(), z19Var.w - (getTranslationY() + getTop()));
        wy3 wy3Var = z19Var.y;
        if (wy3Var != null) {
            wy3Var.H = min;
        }
        z19Var.L = min;
        if (wy3Var != null) {
            wy3Var.V = z19Var.s - wy3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        z19 z19Var = this.N;
        n29 n29Var = z19Var.d;
        if (n29Var != null && (n29Var.m1 > 0.5f || n29Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                n29 n29Var2 = z19Var.d;
                n29Var2.m1 = 0.0f;
                n29Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
