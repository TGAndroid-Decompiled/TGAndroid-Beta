package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class z95 extends xc5 {
    public final ca5 h0;

    public z95(ca5 ca5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = ca5Var;
    }

    @Override
    public final void d(xc5 xc5Var) {
        ha5 ha5Var = this.h0.N;
        ha5 ha5Var2 = ha5.s5;
        ha5Var.B1(xc5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (gl.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
