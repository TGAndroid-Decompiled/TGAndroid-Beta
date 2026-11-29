package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class xsb extends AnimatorListenerAdapter {
    public final byte a;
    public final stb b;

    public xsb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        stb stbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                stbVar.z0.invalidate();
                stbVar.y0[1].setVisibility(8);
                stbVar.e2 = null;
                return;
            case 1:
                stbVar.D0 = null;
                return;
            case 2:
                if (stbVar.F0.getTag() == null) {
                    stbVar.F0.setVisibility(4);
                }
                stbVar.J0 = null;
                return;
            case 3:
                if (stbVar.G0.getTag() == null) {
                    stbVar.G0.setVisibility(4);
                }
                stbVar.K0 = null;
                return;
            case 4:
                gi1 gi1Var = stbVar.j2;
                if (gi1Var != null) {
                    if (gi1Var.getParent() != null) {
                        ((ViewGroup) stbVar.j2.getParent()).removeView(stbVar.j2);
                    }
                    stbVar.j2 = null;
                }
                stbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!stbVar.r1.a()) {
                    stbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
