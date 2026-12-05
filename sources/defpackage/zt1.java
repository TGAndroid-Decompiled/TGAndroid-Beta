package defpackage;

import android.app.Activity;
public final class zt1 extends ok5 {
    public final bw1 l1;

    public zt1(bw1 bw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = bw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - pl.M(120.0f)) + this.l1.R1);
    }
}
