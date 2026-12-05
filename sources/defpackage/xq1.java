package defpackage;

import android.app.Activity;
public final class xq1 extends em1 {
    public final bw1 z2;

    public xq1(bw1 bw1Var, hvb hvbVar, Activity activity) {
        super(hvbVar, activity, false);
        this.z2 = bw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        bw1 bw1Var = this.z2;
        j0(bw1Var.g1.getY() + y, bw1Var.m1.getBackgroundSizeY());
    }
}
