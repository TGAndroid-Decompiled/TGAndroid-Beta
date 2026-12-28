package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class zib extends AnimatorListenerAdapter {
    public final byte a;
    public final xjb b;

    public zib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.n2 = null;
                xjbVar.r.setTranslationY(0.0f);
                xjbVar.r.b(0.0f);
                return;
            case 1:
                xjbVar.n.removeView(xjbVar.Q0);
                xjbVar.Q0 = null;
                xjbVar.r2 = null;
                xjbVar.t2 = null;
                n46 n46Var = xjbVar.g1.P;
                boolean z = true;
                if (xjbVar.j0 == 1) {
                    z = false;
                }
                n46Var.b(z);
                return;
            default:
                hjb hjbVar = xjbVar.H2;
                if (hjbVar != null) {
                    if (hjbVar.getParent() != null) {
                        ((ViewGroup) xjbVar.H2.getParent()).removeView(xjbVar.H2);
                    }
                    xjbVar.H2 = null;
                }
                xjbVar.J2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
