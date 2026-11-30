package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ec2 b;

    public xb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                ec2Var.Q5.O0 = true;
                ec2Var.invalidate();
                return;
            default:
                ec2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
