package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zlb extends AnimatorListenerAdapter {
    public final byte a;
    public final plb b;

    public zlb(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        plb plbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gmb gmbVar = plbVar.b;
                jn9 jn9Var = gmbVar.u1;
                if (jn9Var != null) {
                    jn9Var.b();
                    gmbVar.w.removeView(gmbVar.u1);
                }
                gmbVar.u1 = null;
                gmbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                jn9 jn9Var2 = plbVar.b.u1;
                if (jn9Var2 != null) {
                    jn9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
