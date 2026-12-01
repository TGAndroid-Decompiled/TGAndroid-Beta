package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class xub extends AnimatorListenerAdapter {
    public final byte a;
    public final svb b;

    public xub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                svbVar.z0.invalidate();
                svbVar.y0[1].setVisibility(8);
                svbVar.e2 = null;
                return;
            case 1:
                svbVar.D0 = null;
                return;
            case 2:
                if (svbVar.F0.getTag() == null) {
                    svbVar.F0.setVisibility(4);
                }
                svbVar.J0 = null;
                return;
            case 3:
                if (svbVar.G0.getTag() == null) {
                    svbVar.G0.setVisibility(4);
                }
                svbVar.K0 = null;
                return;
            case 4:
                uh1 uh1Var = svbVar.j2;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) svbVar.j2.getParent()).removeView(svbVar.j2);
                    }
                    svbVar.j2 = null;
                }
                svbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!svbVar.r1.b()) {
                    svbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
