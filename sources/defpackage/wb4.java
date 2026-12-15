package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class wb4 extends AnimatorListenerAdapter {
    public final yb4 a;

    public wb4(yb4 yb4Var) {
        this.a = yb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yb4 yb4Var = this.a;
        ft8 ft8Var = yb4Var.n;
        TextView textView = yb4Var.h;
        w49 w49Var = yb4Var.f;
        if (yb4Var.x) {
            w49Var.setVisibility(4);
            textView.setVisibility(4);
            ft8Var.setVisibility(0);
            return;
        }
        if (yb4Var.w) {
            w49Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        ft8Var.setVisibility(8);
    }
}
