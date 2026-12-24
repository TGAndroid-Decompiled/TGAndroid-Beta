package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class we5 extends LinearLayout {
    public boolean a;
    public final uz7 b;
    public final se5 c;
    public final te5 d;

    public we5(LaunchActivity launchActivity, uz7 uz7Var, se5 se5Var, te5 te5Var) {
        super(launchActivity);
        this.b = uz7Var;
        this.c = se5Var;
        this.d = te5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        uz7 uz7Var = this.b;
        uz7Var.setItemCount(5);
        se5 se5Var = this.c;
        se5Var.setItemCount(5);
        te5 te5Var = this.d;
        te5Var.setItemCount(5);
        uz7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        se5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        te5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
