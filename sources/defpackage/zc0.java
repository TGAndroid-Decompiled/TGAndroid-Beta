package defpackage;

import android.app.Activity;
public final class zc0 extends hd0 {
    public final yc0 T;

    public zc0(id0 id0Var, Activity activity, yc0 yc0Var) {
        super(id0Var, activity);
        this.T = yc0Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
