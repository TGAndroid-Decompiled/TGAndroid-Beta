package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class zq7 extends yc4 {
    public final int F;
    public final zn0 G;

    public zq7(zn0 zn0Var, Context context, gr7 gr7Var, hvb hvbVar, yi7 yi7Var, int i) {
        super(context, gr7Var, hvbVar, yi7Var);
        this.G = zn0Var;
        this.F = i;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!((lr7) this.G.c).T0(this.F) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
