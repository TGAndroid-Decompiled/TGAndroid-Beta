package defpackage;

import android.content.Context;
import android.view.View;
public final class y79 extends ub9 {
    public final g89 f3;

    public y79(g89 g89Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.f3 = g89Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        g89 g89Var = this.f3;
        u67 u67Var = g89Var.K;
        if (u67Var != null) {
            u67Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        g89Var.f();
    }
}
