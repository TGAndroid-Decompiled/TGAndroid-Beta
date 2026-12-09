package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class y79 extends m79 {
    public final a89 N;

    public y79(a89 a89Var, Activity activity, int i, x79 x79Var) {
        super(activity, i, x79Var);
        this.N = a89Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a89 a89Var = this.N;
        float min = Math.min(getHeight(), a89Var.w - (getTranslationY() + getTop()));
        a14 a14Var = a89Var.y;
        if (a14Var != null) {
            a14Var.H = min;
        }
        a89Var.L = min;
        if (a14Var != null) {
            a14Var.V = a89Var.s - a14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a89 a89Var = this.N;
        o89 o89Var = a89Var.d;
        if (o89Var != null && (o89Var.m1 > 0.5f || o89Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                o89 o89Var2 = a89Var.d;
                o89Var2.m1 = 0.0f;
                o89Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
