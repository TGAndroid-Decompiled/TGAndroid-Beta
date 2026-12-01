package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class ya5 extends LinearLayout {
    public boolean a;
    public final ou7 b;
    public final ua5 c;
    public final va5 d;

    public ya5(LaunchActivity launchActivity, ou7 ou7Var, ua5 ua5Var, va5 va5Var) {
        super(launchActivity);
        this.b = ou7Var;
        this.c = ua5Var;
        this.d = va5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ou7 ou7Var = this.b;
        ou7Var.setItemCount(5);
        ua5 ua5Var = this.c;
        ua5Var.setItemCount(5);
        va5 va5Var = this.d;
        va5Var.setItemCount(5);
        ou7Var.getLayoutParams().height = gl.M(54.0f) * 5;
        ua5Var.getLayoutParams().height = gl.M(54.0f) * 5;
        va5Var.getLayoutParams().height = gl.M(54.0f) * 5;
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
