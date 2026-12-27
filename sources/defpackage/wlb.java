package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wlb extends AnimatorListenerAdapter {
    public final byte a;
    public final xlb b;

    public wlb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.H = 1.0f;
                xlbVar.invalidate();
                xlbVar.K = null;
                return;
            case 1:
                xlbVar.m(((Float) xlbVar.w.getAnimatedValue()).floatValue());
                xlbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                xlbVar.J = null;
                return;
        }
    }
}
