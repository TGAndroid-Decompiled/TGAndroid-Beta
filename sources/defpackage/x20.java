package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
public final class x20 extends f4a {
    public final f30 n0;

    public x20(f30 f30Var, Activity activity, stb stbVar) {
        super(stbVar, activity, false);
        this.n0 = f30Var;
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
