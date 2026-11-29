package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vz7 extends AnimatorListenerAdapter {
    public final byte a;
    public final wz7 b;

    public vz7(wz7 wz7Var, byte b) {
        this.a = b;
        this.b = wz7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.K = null;
                wz7Var.f.f(new c97(this, (byte) 20));
                return;
            default:
                wz7Var.f.f(new c97(this, (byte) 21));
                return;
        }
    }
}
