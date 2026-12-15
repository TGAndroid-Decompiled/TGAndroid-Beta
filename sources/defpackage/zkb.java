package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class zkb extends AnimatorListenerAdapter {
    public final byte a;
    public final xlb b;

    public zkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.k2 = null;
                xlbVar.r.setTranslationY(0.0f);
                xlbVar.r.b(0.0f);
                return;
            case 1:
                xlbVar.n.removeView(xlbVar.N0);
                xlbVar.N0 = null;
                xlbVar.o2 = null;
                xlbVar.q2 = null;
                e46 e46Var = xlbVar.d1.M;
                boolean z = true;
                if (xlbVar.g0 == 1) {
                    z = false;
                }
                e46Var.b(z);
                return;
            default:
                hlb hlbVar = xlbVar.E2;
                if (hlbVar != null) {
                    if (hlbVar.getParent() != null) {
                        ((ViewGroup) xlbVar.E2.getParent()).removeView(xlbVar.E2);
                    }
                    xlbVar.E2 = null;
                }
                xlbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
