package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class wi extends LinearLayout {
    public boolean a;
    public final ww7 b;
    public final ww7 c;
    public final ww7 d;

    public wi(Context context, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
        super(context);
        this.b = ww7Var;
        this.c = ww7Var2;
        this.d = ww7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = ul.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ww7 ww7Var = this.b;
        ww7Var.setItemCount(i3);
        ww7 ww7Var2 = this.c;
        ww7Var2.setItemCount(i3);
        ww7 ww7Var3 = this.d;
        ww7Var3.setItemCount(i3);
        ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
        ww7Var2.getLayoutParams().height = ul.M(42.0f) * i3;
        ww7Var3.getLayoutParams().height = ul.M(42.0f) * i3;
        this.a = false;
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
