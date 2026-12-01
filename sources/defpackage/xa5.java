package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class xa5 extends LinearLayout {
    public boolean a;
    public final lu7 b;
    public final ta5 c;
    public final ua5 d;

    public xa5(LaunchActivity launchActivity, lu7 lu7Var, ta5 ta5Var, ua5 ua5Var) {
        super(launchActivity);
        this.b = lu7Var;
        this.c = ta5Var;
        this.d = ua5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        lu7 lu7Var = this.b;
        lu7Var.setItemCount(5);
        ta5 ta5Var = this.c;
        ta5Var.setItemCount(5);
        ua5 ua5Var = this.d;
        ua5Var.setItemCount(5);
        lu7Var.getLayoutParams().height = gl.M(54.0f) * 5;
        ta5Var.getLayoutParams().height = gl.M(54.0f) * 5;
        ua5Var.getLayoutParams().height = gl.M(54.0f) * 5;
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
