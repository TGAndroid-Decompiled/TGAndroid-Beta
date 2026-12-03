package defpackage;

import android.app.Activity;
public final class zt1 extends ek5 {
    public final bw1 X0;

    public zt1(bw1 bw1Var, Activity activity) {
        super(activity, 3);
        this.X0 = bw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - ol.M(120.0f)) + this.X0.R1);
    }
}
