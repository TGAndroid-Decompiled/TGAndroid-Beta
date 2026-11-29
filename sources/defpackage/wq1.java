package defpackage;

import android.app.Activity;
public final class wq1 extends dm1 {
    public final zv1 z2;

    public wq1(zv1 zv1Var, wqb wqbVar, Activity activity) {
        super(wqbVar, activity, false);
        this.z2 = zv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        zv1 zv1Var = this.z2;
        k0(zv1Var.g1.getY() + y, zv1Var.m1.getBackgroundSizeY());
    }
}
