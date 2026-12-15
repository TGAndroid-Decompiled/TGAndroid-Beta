package defpackage;

import android.content.Context;
import android.view.View;
public final class yy5 extends dg9 {
    public int g3;
    public final lz5 h3;

    public yy5(lz5 lz5Var, Context context) {
        super(context, null);
        this.h3 = lz5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lz5 lz5Var = this.h3;
        yy5 yy5Var = lz5Var.L1;
        if (this.g3 != View.MeasureSpec.getSize(i2)) {
            this.g3 = View.MeasureSpec.getSize(i2);
            lz5Var.Q1 = true;
            yy5Var.setPadding(0, 0, 0, 0);
            lz5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.g3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < bm.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.g3 - measuredHeight;
            }
            lz5Var.Q1 = true;
            yy5Var.setPadding(0, i4, 0, 0);
            lz5Var.Q1 = false;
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
