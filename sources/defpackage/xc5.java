package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class xc5 extends vf5 {
    public final ad5 h0;

    public xc5(ad5 ad5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = ad5Var;
    }

    @Override
    public final void d(vf5 vf5Var) {
        fd5 fd5Var = this.h0.N;
        fd5 fd5Var2 = fd5.o5;
        fd5Var.v1(vf5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (pl.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
