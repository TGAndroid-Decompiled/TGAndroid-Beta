package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class y55 extends View {
    public final d65 a;

    public y55(d65 d65Var, Context context) {
        super(context);
        this.a = d65Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = d65.U1;
        d65 d65Var = this.a;
        ArrayList arrayList = d65Var.m1;
        cw cwVar = d65Var.q1;
        int measuredHeight = cwVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = an.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + d65Var.C1) - cwVar.getPaddingTop()) - M) - cwVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
