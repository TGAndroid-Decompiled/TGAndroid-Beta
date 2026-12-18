package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class x45 extends View {
    public final c55 a;

    public x45(c55 c55Var, Context context) {
        super(context);
        this.a = c55Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = c55.Q1;
        c55 c55Var = this.a;
        ArrayList arrayList = c55Var.m1;
        ev evVar = c55Var.t1;
        int measuredHeight = evVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = cm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + c55Var.F1) - evVar.getPaddingTop()) - M) - evVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
