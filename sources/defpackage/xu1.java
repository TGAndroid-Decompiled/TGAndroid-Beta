package defpackage;

import android.app.Activity;
public final class xu1 extends pr5 {
    public final zw1 o1;

    public xu1(zw1 zw1Var, Activity activity) {
        super(activity, 3);
        this.o1 = zw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - cm.M(120.0f)) + this.o1.U1);
    }
}
