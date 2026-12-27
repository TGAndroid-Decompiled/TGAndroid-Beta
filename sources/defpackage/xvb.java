package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xvb extends AnimatorListenerAdapter {
    public final byte a;
    public final nvb b;

    public xvb(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nvb nvbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ewb ewbVar = nvbVar.b;
                zv9 zv9Var = ewbVar.x1;
                if (zv9Var != null) {
                    zv9Var.b();
                    ewbVar.w.removeView(ewbVar.x1);
                }
                ewbVar.x1 = null;
                ewbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                zv9 zv9Var2 = nvbVar.b.x1;
                if (zv9Var2 != null) {
                    zv9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
