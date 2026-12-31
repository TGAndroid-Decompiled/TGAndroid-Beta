package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xeb extends AnimatorListenerAdapter {
    public final byte a;
    public final peb b;

    public xeb(peb pebVar, byte b) {
        this.a = b;
        this.b = pebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                efb efbVar = pebVar.b;
                zi9 zi9Var = efbVar.x1;
                if (zi9Var != null) {
                    zi9Var.b();
                    efbVar.w.removeView(efbVar.x1);
                }
                efbVar.x1 = null;
                efbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                zi9 zi9Var2 = pebVar.b.x1;
                if (zi9Var2 != null) {
                    zi9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
