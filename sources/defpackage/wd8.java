package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ff8 b;

    public wd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ae8 ae8Var;
        Runnable runnable;
        byte b = this.a;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                ff8Var.U2 = 0.0f;
                ff8Var.S2.setAlpha(1.0f);
                ff8Var.S2.setVisibility(8);
                ff8Var.S2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                ff8Var.o2.e();
                ff8Var.i2 = ff8Var.P1;
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null && (runnable = yd8Var.x) != null) {
                    runnable.run();
                    yd8Var.x = null;
                }
                if (ff8Var.l1 && !ff8Var.W1) {
                    qmb qmbVar = ((hmb) ff8Var.r1).d;
                    if (qmbVar.y) {
                        qmbVar.y = false;
                        qmbVar.U();
                    }
                }
                if (!ff8Var.W1 && (ae8Var = ff8Var.E2) != null) {
                    ae8Var.setVisibility(8);
                }
                ff8Var.w2 = true;
                ff8Var.invalidate();
                return;
        }
    }
}
