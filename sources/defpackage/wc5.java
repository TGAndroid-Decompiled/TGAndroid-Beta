package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class wc5 extends uf5 {
    public final zc5 h0;

    public wc5(zc5 zc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = zc5Var;
    }

    @Override
    public final void d(uf5 uf5Var) {
        ed5 ed5Var = this.h0.N;
        ed5 ed5Var2 = ed5.o5;
        ed5Var.v1(uf5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (ol.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
