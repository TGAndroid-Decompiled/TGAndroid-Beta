package defpackage;

import android.app.Activity;
public final class yt1 extends ei5 {
    public final zv1 X0;

    public yt1(zv1 zv1Var, Activity activity) {
        super(activity, 3);
        this.X0 = zv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - hm.L(120.0f)) + this.X0.R1);
    }
}
