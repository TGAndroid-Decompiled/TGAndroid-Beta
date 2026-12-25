package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w5d extends AnimatorListenerAdapter {
    public final byte a;
    public final h6d b;

    public w5d(h6d h6dVar, byte b) {
        this.a = b;
        this.b = h6dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        in inVar;
        in inVar2;
        byte b = this.a;
        h6d h6dVar = this.b;
        switch (b) {
            case 0:
                h6dVar.l1 = null;
                h6dVar.i1 = 1.0f;
                h6dVar.b1 = 0.0f;
                h6dVar.c1 = 0.0f;
                h6dVar.s.invalidate();
                return;
            case 1:
                z6d.d().a.setAlpha(1.0f);
                cn.h3(new z5d(this, (byte) 0), 200L);
                return;
            case 2:
                h6dVar.O0.e();
                h6dVar.c0.setCornerRadius(-1.0f);
                h6dVar.H0 = false;
                h6dVar.c0.f0 = false;
                h6dVar.t0 = h6dVar.s0;
                h6dVar.y();
                return;
            case 3:
                for (yg0 yg0Var : h6dVar.Z) {
                    rn rnVar = yg0Var.e;
                    if (rnVar != null && (inVar = rnVar.k) != null) {
                        inVar.x0 = true;
                        inVar.v0(false);
                    }
                }
                return;
            case 4:
                h6dVar.s();
                for (yg0 yg0Var2 : h6dVar.Z) {
                    rn rnVar2 = yg0Var2.e;
                    if (rnVar2 != null && (inVar2 = rnVar2.k) != null) {
                        inVar2.x0 = false;
                        inVar2.w0();
                    }
                }
                h6dVar.V.setVisibility(8);
                return;
            case 5:
                h6dVar.I.setText(uo6.M0(2131742935, null));
                h6dVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (h6dVar.d0.getTag() == null) {
                    h6dVar.d0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                h6dVar.c0.setTranslationX(0.0f);
                h6dVar.c0.setTranslationY(0.0f);
                h6dVar.c0.setScaleY(1.0f);
                h6dVar.c0.setScaleX(1.0f);
                h6dVar.c0.setVisibility(8);
                return;
            case 8:
                h6dVar.H.setVisibility(8);
                return;
            default:
                h6dVar.i0.setVisibility(8);
                return;
        }
    }
}
