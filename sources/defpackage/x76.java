package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x76 extends AnimatorListenerAdapter {
    public final byte a;
    public final y76 b;
    public final z76 c;

    public x76(z76 z76Var, y76 y76Var, byte b) {
        this.a = b;
        this.c = z76Var;
        this.b = y76Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z76 z76Var = this.c;
        y76 y76Var = this.b;
        switch (b) {
            case 0:
                y76Var.f = null;
                z76Var.a();
                return;
            default:
                y76Var.f = null;
                z76Var.a();
                return;
        }
    }
}
