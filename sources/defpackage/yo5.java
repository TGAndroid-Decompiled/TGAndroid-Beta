package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yo5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ap5 b;

    public yo5(ap5 ap5Var, byte b) {
        this.a = b;
        this.b = ap5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ap5 ap5Var = this.b;
        switch (b) {
            case 0:
                if (ap5Var.f0 == animator) {
                    ap5Var.f0 = null;
                    ap5Var.b();
                    return;
                }
                return;
            default:
                if (ap5Var.e0 == animator) {
                    ap5Var.e0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                zo5 zo5Var = this.b.d0;
                if (zo5Var != null) {
                    ((sq8) zo5Var).a.i0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
