package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class wfa extends yf9 {
    public final uy1 a;

    public wfa(uy1 uy1Var) {
        this.a = uy1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        uy1 uy1Var = this.a;
        View view = uy1Var.v;
        if (uy1Var.x.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = uy1Var.y;
        if (bool != null && z == bool.booleanValue()) {
            return;
        }
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setDuration(150L).start();
        uy1Var.y = Boolean.valueOf(z);
    }
}
