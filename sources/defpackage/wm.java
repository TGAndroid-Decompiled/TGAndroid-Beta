package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class wm extends AnimatorListenerAdapter {
    public final byte a;
    public final cn b;

    public wm(cn cnVar, byte b) {
        this.a = b;
        this.b = cnVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cn.e(cnVar);
                cn.f();
                return;
            case 1:
                cn.e(cnVar);
                if (cn.a(cnVar) != null) {
                    cn.a(cnVar).run();
                    cn.d(cnVar);
                    return;
                }
                return;
            default:
                cn.b(cnVar);
                return;
        }
    }
}
