package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xb5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ge5 b;
    public final fd5 c;

    public xb5(fd5 fd5Var, ge5 ge5Var, byte b) {
        this.a = b;
        this.c = fd5Var;
        this.b = ge5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fd5 fd5Var = this.c;
        ge5 ge5Var = this.b;
        switch (b) {
            case 0:
                if (ge5Var.getParent() != null) {
                    fd5Var.b.removeView(ge5Var);
                    return;
                }
                return;
            default:
                if (ge5Var.getParent() != null) {
                    fd5Var.b.removeView(ge5Var);
                    return;
                }
                return;
        }
    }
}
