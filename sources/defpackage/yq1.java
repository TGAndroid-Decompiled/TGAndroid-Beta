package defpackage;

import android.app.Activity;
public final class yq1 extends fm1 {
    public final cw1 z2;

    public yq1(cw1 cw1Var, stb stbVar, Activity activity) {
        super(stbVar, activity, false);
        this.z2 = cw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cw1 cw1Var = this.z2;
        k0(cw1Var.g1.getY() + y, cw1Var.m1.getBackgroundSizeY());
    }
}
