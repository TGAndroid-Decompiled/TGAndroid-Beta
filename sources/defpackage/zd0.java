package defpackage;

import android.app.Activity;
public final class zd0 extends he0 {
    public final yd0 T;

    public zd0(ie0 ie0Var, Activity activity, yd0 yd0Var) {
        super(ie0Var, activity);
        this.T = yd0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
