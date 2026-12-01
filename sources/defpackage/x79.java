package defpackage;

import android.content.Context;
import android.view.View;
public final class x79 extends tb9 {
    public final f89 f3;

    public x79(f89 f89Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.f3 = f89Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        f89 f89Var = this.f3;
        v67 v67Var = f89Var.K;
        if (v67Var != null) {
            v67Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        f89Var.f();
    }
}
