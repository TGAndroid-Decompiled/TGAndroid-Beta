package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class wp7 extends tb4 {
    public final int F;
    public final mn0 G;

    public wp7(mn0 mn0Var, Context context, dq7 dq7Var, atb atbVar, xh7 xh7Var, int i) {
        super(context, dq7Var, atbVar, xh7Var);
        this.G = mn0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((hq7) this.G.c).D0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
