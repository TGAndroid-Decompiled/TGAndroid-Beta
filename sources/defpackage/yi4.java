package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yi4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final v32 b;

    public yi4(v32 v32Var) {
        this.b = v32Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v32 v32Var = this.b;
        switch (b) {
            case 0:
                ((hj4) v32Var.d).p0.e();
                return;
            default:
                zm4 zm4Var = v32Var.b;
                zm4Var.setAlpha(1.0f);
                cc9.w0(zm4Var);
                ((hj4) v32Var.d).b.removeView(zm4Var);
                return;
        }
    }

    public yi4(v32 v32Var, cc9 cc9Var) {
        this.b = v32Var;
    }
}
