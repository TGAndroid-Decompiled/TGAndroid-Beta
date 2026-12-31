package defpackage;

import android.app.Activity;
public final class zj1 extends tb9 {
    public final dk1 g0;

    public zj1(dk1 dk1Var, Activity activity, wue wueVar, gk1 gk1Var) {
        super(activity, wueVar, gk1Var);
        this.g0 = dk1Var;
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.g0.y.T0 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }
}
