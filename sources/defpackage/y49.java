package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class y49 extends LinearLayout {
    public boolean a;
    public final c59 b;

    public y49(c59 c59Var, Activity activity) {
        super(activity);
        this.b = c59Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        c59 c59Var = this.b;
        ox7 ox7Var = c59Var.I;
        ox7 ox7Var2 = c59Var.H;
        this.a = true;
        Point point = am.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ox7Var2.setItemCount(i3);
        ox7Var.setItemCount(i3);
        ox7Var2.getLayoutParams().height = am.M(54.0f) * i3;
        ox7Var.getLayoutParams().height = am.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        c59Var.O = size;
        if (size != 0) {
            c59Var.c(false);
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
