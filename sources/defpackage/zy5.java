package defpackage;

import android.content.Context;
import android.view.View;
public final class zy5 extends eg9 {
    public int g3;
    public final mz5 h3;

    public zy5(mz5 mz5Var, Context context) {
        super(context, null);
        this.h3 = mz5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mz5 mz5Var = this.h3;
        zy5 zy5Var = mz5Var.L1;
        if (this.g3 != View.MeasureSpec.getSize(i2)) {
            this.g3 = View.MeasureSpec.getSize(i2);
            mz5Var.Q1 = true;
            zy5Var.setPadding(0, 0, 0, 0);
            mz5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.g3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < bm.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.g3 - measuredHeight;
            }
            mz5Var.Q1 = true;
            zy5Var.setPadding(0, i4, 0, 0);
            mz5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.h3.Q1) {
            return;
        }
        super.requestLayout();
    }
}
