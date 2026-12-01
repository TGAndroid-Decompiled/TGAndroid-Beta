package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class zub extends AnimatorListenerAdapter {
    public final byte a;
    public final uvb b;

    public zub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                uvbVar.z0.invalidate();
                uvbVar.y0[1].setVisibility(8);
                uvbVar.e2 = null;
                return;
            case 1:
                uvbVar.D0 = null;
                return;
            case 2:
                if (uvbVar.F0.getTag() == null) {
                    uvbVar.F0.setVisibility(4);
                }
                uvbVar.J0 = null;
                return;
            case 3:
                if (uvbVar.G0.getTag() == null) {
                    uvbVar.G0.setVisibility(4);
                }
                uvbVar.K0 = null;
                return;
            case 4:
                uh1 uh1Var = uvbVar.j2;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) uvbVar.j2.getParent()).removeView(uvbVar.j2);
                    }
                    uvbVar.j2 = null;
                }
                uvbVar.l2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!uvbVar.r1.b()) {
                    uvbVar.T1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
