package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y4d extends AnimatorListenerAdapter {
    public final byte a;
    public final i5d b;

    public y4d(i5d i5dVar, byte b) {
        this.a = b;
        this.b = i5dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        im imVar;
        im imVar2;
        byte b = this.a;
        i5d i5dVar = this.b;
        switch (b) {
            case 0:
                i5dVar.l1 = null;
                i5dVar.i1 = 1.0f;
                i5dVar.b1 = 0.0f;
                i5dVar.c1 = 0.0f;
                i5dVar.s.invalidate();
                return;
            case 1:
                a6d.d().a.setAlpha(1.0f);
                cm.g3(new noc(this, (byte) 25), 200L);
                return;
            case 2:
                i5dVar.O0.e();
                i5dVar.c0.setCornerRadius(-1.0f);
                i5dVar.H0 = false;
                i5dVar.c0.f0 = false;
                i5dVar.t0 = i5dVar.s0;
                i5dVar.y();
                return;
            case 3:
                for (xf0 xf0Var : i5dVar.Z) {
                    rm rmVar = xf0Var.e;
                    if (rmVar != null && (imVar = rmVar.k) != null) {
                        imVar.x0 = true;
                        imVar.v0(false);
                    }
                }
                return;
            case 4:
                i5dVar.s();
                for (xf0 xf0Var2 : i5dVar.Z) {
                    rm rmVar2 = xf0Var2.e;
                    if (rmVar2 != null && (imVar2 = rmVar2.k) != null) {
                        imVar2.x0 = false;
                        imVar2.w0();
                    }
                }
                i5dVar.V.setVisibility(8);
                return;
            case 5:
                i5dVar.I.setText(on6.M0(2131743008, null));
                i5dVar.I.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (i5dVar.d0.getTag() == null) {
                    i5dVar.d0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                i5dVar.c0.setTranslationX(0.0f);
                i5dVar.c0.setTranslationY(0.0f);
                i5dVar.c0.setScaleY(1.0f);
                i5dVar.c0.setScaleX(1.0f);
                i5dVar.c0.setVisibility(8);
                return;
            case 8:
                i5dVar.H.setVisibility(8);
                return;
            default:
                i5dVar.i0.setVisibility(8);
                return;
        }
    }
}
