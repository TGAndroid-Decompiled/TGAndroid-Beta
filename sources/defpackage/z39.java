package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class z39 extends LinearLayout {
    public boolean a;
    public final c49 b;

    public z39(c49 c49Var, Activity activity) {
        super(activity);
        this.b = c49Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        c49 c49Var = this.b;
        ww7 ww7Var = c49Var.I;
        ww7 ww7Var2 = c49Var.H;
        this.a = true;
        Point point = ul.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ww7Var2.setItemCount(i3);
        ww7Var.setItemCount(i3);
        ww7Var2.getLayoutParams().height = ul.M(54.0f) * i3;
        ww7Var.getLayoutParams().height = ul.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        c49Var.O = size;
        if (size != 0) {
            c49Var.c(false);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
