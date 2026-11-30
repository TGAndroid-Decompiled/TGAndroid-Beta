package defpackage;

import android.app.Activity;
public final class yp1 extends fl1 {
    public final cv1 z2;

    public yp1(cv1 cv1Var, kqb kqbVar, Activity activity) {
        super(kqbVar, activity, false);
        this.z2 = cv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cv1 cv1Var = this.z2;
        j0(cv1Var.g1.getY() + y, cv1Var.m1.getBackgroundSizeY());
    }
}
