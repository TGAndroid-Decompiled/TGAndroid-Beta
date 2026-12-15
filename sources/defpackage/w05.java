package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class w05 extends View {
    public final b15 a;

    public w05(b15 b15Var, Context context) {
        super(context);
        this.a = b15Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = b15.N1;
        b15 b15Var = this.a;
        ArrayList arrayList = b15Var.j1;
        cv cvVar = b15Var.q1;
        int measuredHeight = cvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = bm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + b15Var.C1) - cvVar.getPaddingTop()) - M) - cvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
