package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xxc extends AnimatorListenerAdapter {
    public final byte a;
    public final hyc b;

    public xxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hm hmVar;
        hm hmVar2;
        byte b = this.a;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                hycVar.i1 = null;
                hycVar.f1 = 1.0f;
                hycVar.Y0 = 0.0f;
                hycVar.Z0 = 0.0f;
                hycVar.s.invalidate();
                return;
            case 1:
                yyc.d().a.setAlpha(1.0f);
                bm.h3(new hsc(this, (byte) 13), 200L);
                return;
            case 2:
                hycVar.L0.e();
                hycVar.Z.setCornerRadius(-1.0f);
                hycVar.E0 = false;
                hycVar.Z.c0 = false;
                hycVar.q0 = hycVar.p0;
                hycVar.y();
                return;
            case 3:
                for (mf0 mf0Var : hycVar.W) {
                    qm qmVar = mf0Var.e;
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        hmVar.u0 = true;
                        hmVar.u0(false);
                    }
                }
                return;
            case 4:
                hycVar.s();
                for (mf0 mf0Var2 : hycVar.W) {
                    qm qmVar2 = mf0Var2.e;
                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                        hmVar2.u0 = false;
                        hmVar2.v0();
                    }
                }
                hycVar.S.setVisibility(8);
                return;
            case 5:
                hycVar.F.setText(wi6.M0(2131742963, null));
                hycVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                return;
            case 6:
                if (hycVar.a0.getTag() == null) {
                    hycVar.a0.setVisibility(8);
                    return;
                }
                return;
            case 7:
                hycVar.Z.setTranslationX(0.0f);
                hycVar.Z.setTranslationY(0.0f);
                hycVar.Z.setScaleY(1.0f);
                hycVar.Z.setScaleX(1.0f);
                hycVar.Z.setVisibility(8);
                return;
            case 8:
                hycVar.E.setVisibility(8);
                return;
            default:
                hycVar.f0.setVisibility(8);
                return;
        }
    }
}
