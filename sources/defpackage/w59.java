package defpackage;

import android.content.Context;
import android.view.View;
public final class w59 extends u99 {
    public final e69 f3;

    public w59(e69 e69Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.f3 = e69Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        e69 e69Var = this.f3;
        o57 o57Var = e69Var.K;
        if (o57Var != null) {
            o57Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        e69Var.f();
    }
}
