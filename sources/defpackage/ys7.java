package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ys7 extends td4 {
    public final int F;
    public final ko0 G;

    public ys7(ko0 ko0Var, Context context, et7 et7Var, rxb rxbVar, gi7 gi7Var, int i) {
        super(context, et7Var, rxbVar, gi7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((jt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
