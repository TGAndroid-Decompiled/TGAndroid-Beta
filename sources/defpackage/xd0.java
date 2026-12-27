package defpackage;

import android.app.Activity;
public final class xd0 extends fe0 {
    public final wd0 T;

    public xd0(ge0 ge0Var, Activity activity, wd0 wd0Var) {
        super(ge0Var, activity);
        this.T = wd0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
