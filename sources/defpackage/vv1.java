package defpackage;

import android.app.Activity;
public final class vv1 extends ws5 {
    public final yx1 o1;

    public vv1(yx1 yx1Var, Activity activity) {
        super(activity, 3);
        this.o1 = yx1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - cn.M(120.0f)) + this.o1.V1);
    }
}
