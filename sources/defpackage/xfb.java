package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class xfb extends AnimatorListenerAdapter {
    public final byte a;
    public final vgb b;

    public xfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.k2 = null;
                vgbVar.r.setTranslationY(0.0f);
                vgbVar.r.b(0.0f);
                return;
            case 1:
                vgbVar.n.removeView(vgbVar.N0);
                vgbVar.N0 = null;
                vgbVar.o2 = null;
                vgbVar.q2 = null;
                s06 s06Var = vgbVar.d1.M;
                boolean z = true;
                if (vgbVar.g0 == 1) {
                    z = false;
                }
                s06Var.b(z);
                return;
            default:
                fgb fgbVar = vgbVar.E2;
                if (fgbVar != null) {
                    if (fgbVar.getParent() != null) {
                        ((ViewGroup) vgbVar.E2.getParent()).removeView(vgbVar.E2);
                    }
                    vgbVar.E2 = null;
                }
                vgbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
