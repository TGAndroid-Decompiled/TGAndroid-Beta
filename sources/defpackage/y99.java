package defpackage;

import android.content.Context;
import android.view.View;
public final class y99 extends td9 {
    public final ga9 f3;

    public y99(ga9 ga9Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.f3 = ga9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ga9 ga9Var = this.f3;
        z77 z77Var = ga9Var.K;
        if (z77Var != null) {
            z77Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        ga9Var.f();
    }
}
