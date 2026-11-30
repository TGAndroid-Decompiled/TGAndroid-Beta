package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class w85 extends LinearLayout {
    public boolean a;
    public final cs7 b;
    public final s85 c;
    public final t85 d;

    public w85(LaunchActivity launchActivity, cs7 cs7Var, s85 s85Var, t85 t85Var) {
        super(launchActivity);
        this.b = cs7Var;
        this.c = s85Var;
        this.d = t85Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        cs7 cs7Var = this.b;
        cs7Var.setItemCount(5);
        s85 s85Var = this.c;
        s85Var.setItemCount(5);
        t85 t85Var = this.d;
        t85Var.setItemCount(5);
        cs7Var.getLayoutParams().height = gl.M(54.0f) * 5;
        s85Var.getLayoutParams().height = gl.M(54.0f) * 5;
        t85Var.getLayoutParams().height = gl.M(54.0f) * 5;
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
