package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class yb4 extends AnimatorListenerAdapter {
    public final ac4 a;

    public yb4(ac4 ac4Var) {
        this.a = ac4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ac4 ac4Var = this.a;
        it8 it8Var = ac4Var.n;
        TextView textView = ac4Var.h;
        z49 z49Var = ac4Var.f;
        if (ac4Var.x) {
            z49Var.setVisibility(4);
            textView.setVisibility(4);
            it8Var.setVisibility(0);
            return;
        }
        if (ac4Var.w) {
            z49Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        it8Var.setVisibility(8);
    }
}
