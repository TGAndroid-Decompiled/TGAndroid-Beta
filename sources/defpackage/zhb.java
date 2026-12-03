package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zhb extends AnimatorListenerAdapter {
    public final byte a;
    public final phb b;

    public zhb(phb phbVar, byte b) {
        this.a = b;
        this.b = phbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        phb phbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gib gibVar = phbVar.b;
                bk9 bk9Var = gibVar.u1;
                if (bk9Var != null) {
                    bk9Var.b();
                    gibVar.w.removeView(gibVar.u1);
                }
                gibVar.u1 = null;
                gibVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                bk9 bk9Var2 = phbVar.b.u1;
                if (bk9Var2 != null) {
                    bk9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
