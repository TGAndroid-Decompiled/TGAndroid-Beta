package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class y20 extends n5a {
    public final g30 n0;

    public y20(g30 g30Var, Activity activity, hvb hvbVar) {
        super(hvbVar, activity, false);
        this.n0 = g30Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
