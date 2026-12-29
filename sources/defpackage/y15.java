package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class y15 extends View {
    public final c25 a;

    public y15(c25 c25Var, Context context) {
        super(context);
        this.a = c25Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = c25.U1;
        c25 c25Var = this.a;
        ArrayList arrayList = c25Var.m1;
        ov ovVar = c25Var.q1;
        int measuredHeight = ovVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = nm.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + c25Var.C1) - ovVar.getPaddingTop()) - M) - ovVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
