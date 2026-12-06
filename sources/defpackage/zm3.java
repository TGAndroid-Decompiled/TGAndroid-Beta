package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ef9 b;
    public final sh3 c;
    public final wj3 d;

    public zm3(wj3 wj3Var, ef9 ef9Var, sh3 sh3Var, byte b) {
        this.a = b;
        this.d = wj3Var;
        this.b = ef9Var;
        this.c = sh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ef9 ef9Var = this.b;
        wj3 wj3Var = this.d;
        sh3 sh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                sh3Var.setClipProgress(0.0f);
                sh3Var.setElevation(0.0f);
                wj3Var.d(ef9Var);
                wj3Var.x.remove(ef9Var);
                wj3Var.A();
                return;
            default:
                animator.removeAllListeners();
                sh3Var.setClipProgress(0.0f);
                sh3Var.setElevation(0.0f);
                wj3Var.d(ef9Var);
                wj3Var.x.remove(ef9Var);
                wj3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        wj3 wj3Var = this.d;
        switch (b) {
            case 0:
                wj3Var.y();
                return;
            default:
                wj3Var.y();
                return;
        }
    }
}
