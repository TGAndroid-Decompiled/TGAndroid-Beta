package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zs8 extends AnimatorListenerAdapter {
    public final byte a;
    public final at8 b;

    public zs8(at8 at8Var, byte b) {
        this.a = b;
        this.b = at8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        at8 at8Var = this.b;
        switch (b) {
            case 0:
                at8Var.a.n.setVisibility(8);
                return;
            default:
                at8Var.a.h.setVisibility(8);
                return;
        }
    }
}
