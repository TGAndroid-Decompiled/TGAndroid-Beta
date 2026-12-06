package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wjb extends AnimatorListenerAdapter {
    public final byte a;
    public final mjb b;

    public wjb(mjb mjbVar, byte b) {
        this.a = b;
        this.b = mjbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mjb mjbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dkb dkbVar = mjbVar.b;
                tl9 tl9Var = dkbVar.u1;
                if (tl9Var != null) {
                    tl9Var.b();
                    dkbVar.w.removeView(dkbVar.u1);
                }
                dkbVar.u1 = null;
                dkbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                tl9 tl9Var2 = mjbVar.b.u1;
                if (tl9Var2 != null) {
                    tl9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
