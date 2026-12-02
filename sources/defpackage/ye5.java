package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ye5 extends FrameLayout {
    public final ac5 a;

    public ye5(ac5 ac5Var, Context context) {
        super(context);
        this.a = ac5Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        ac5 ac5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ac5Var.i1.getLayoutParams();
        if (z) {
            int M = ol.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = ol.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = op8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        ac5Var.h1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(370.0f), 1073741824));
        measureChildWithMargins(ac5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(ol.M(64.0f), 1073741824), 0);
    }
}
