package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class z49 extends l49 {
    public final b59 N;

    public z49(b59 b59Var, Activity activity, int i, y49 y49Var) {
        super(activity, i, y49Var);
        this.N = b59Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        b59 b59Var = this.N;
        float min = Math.min(getHeight(), b59Var.w - (getTranslationY() + getTop()));
        q04 q04Var = b59Var.y;
        if (q04Var != null) {
            q04Var.H = min;
        }
        b59Var.L = min;
        if (q04Var != null) {
            q04Var.V = b59Var.s - q04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b59 b59Var = this.N;
        p59 p59Var = b59Var.d;
        if (p59Var != null && (p59Var.m1 > 0.5f || p59Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                p59 p59Var2 = b59Var.d;
                p59Var2.m1 = 0.0f;
                p59Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
