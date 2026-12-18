package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class yc9 extends LinearLayout {
    public boolean a;
    public final bd9 b;

    public yc9(bd9 bd9Var, Activity activity) {
        super(activity);
        this.b = bd9Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        bd9 bd9Var = this.b;
        s48 s48Var = bd9Var.L;
        s48 s48Var2 = bd9Var.K;
        this.a = true;
        Point point = cm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        s48Var2.setItemCount(i3);
        s48Var.setItemCount(i3);
        s48Var2.getLayoutParams().height = cm.M(54.0f) * i3;
        s48Var.getLayoutParams().height = cm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        bd9Var.R = size;
        if (size != 0) {
            bd9Var.c(false);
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
