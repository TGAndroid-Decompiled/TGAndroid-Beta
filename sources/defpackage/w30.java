package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class w30 extends v2a {
    public final e40 q0;

    public w30(e40 e40Var, Activity activity, wue wueVar) {
        super(wueVar, activity, false);
        this.q0 = e40Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
