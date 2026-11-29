package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class xc5 extends FrameLayout {
    public final z95 a;

    public xc5(z95 z95Var, Context context) {
        super(context);
        this.a = z95Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        z95 z95Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) z95Var.m1.getLayoutParams();
        if (z) {
            int L = hm.L(80.0f);
            marginLayoutParams.leftMargin = L;
            marginLayoutParams.rightMargin = L;
        } else {
            int L2 = hm.L(16.0f);
            marginLayoutParams.leftMargin = L2;
            marginLayoutParams.rightMargin = L2;
        }
        int D = um8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        z95Var.l1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(370.0f), 1073741824));
        measureChildWithMargins(z95Var.n1, 0, 0, View.MeasureSpec.makeMeasureSpec(hm.L(64.0f), 1073741824), 0);
    }
}
