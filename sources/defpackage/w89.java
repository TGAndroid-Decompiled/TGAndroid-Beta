package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class w89 extends j89 {
    public final y89 N;

    public w89(y89 y89Var, Activity activity, int i, v89 v89Var) {
        super(activity, i, v89Var);
        this.N = y89Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        y89 y89Var = this.N;
        float min = Math.min(getHeight(), y89Var.w - (getTranslationY() + getTop()));
        o14 o14Var = y89Var.y;
        if (o14Var != null) {
            o14Var.H = min;
        }
        y89Var.L = min;
        if (o14Var != null) {
            o14Var.V = y89Var.s - o14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        y89 y89Var = this.N;
        m99 m99Var = y89Var.d;
        if (m99Var != null && (m99Var.m1 > 0.5f || m99Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                m99 m99Var2 = y89Var.d;
                m99Var2.m1 = 0.0f;
                m99Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
