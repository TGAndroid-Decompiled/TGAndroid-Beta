package defpackage;

import android.app.Activity;
public final class yt1 extends in5 {
    public final zv1 l1;

    public yt1(zv1 zv1Var, Activity activity) {
        super(activity, 3);
        this.l1 = zv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - bm.M(120.0f)) + this.l1.S1);
    }
}
