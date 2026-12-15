package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class zb4 extends AnimatorListenerAdapter {
    public final bc4 a;

    public zb4(bc4 bc4Var) {
        this.a = bc4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bc4 bc4Var = this.a;
        jt8 jt8Var = bc4Var.n;
        TextView textView = bc4Var.h;
        a59 a59Var = bc4Var.f;
        if (bc4Var.x) {
            a59Var.setVisibility(4);
            textView.setVisibility(4);
            jt8Var.setVisibility(0);
            return;
        }
        if (bc4Var.w) {
            a59Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        jt8Var.setVisibility(8);
    }
}
