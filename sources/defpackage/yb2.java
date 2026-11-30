package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final fc2 b;

    public yb2(fc2 fc2Var, byte b) {
        this.a = b;
        this.b = fc2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fc2 fc2Var = this.b;
        switch (b) {
            case 0:
                fc2Var.Q5.O0 = true;
                fc2Var.invalidate();
                return;
            default:
                fc2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
