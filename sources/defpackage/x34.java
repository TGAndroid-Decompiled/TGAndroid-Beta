package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x34 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final u54 c;

    public x34(u54 u54Var, boolean z, byte b) {
        this.a = b;
        this.c = u54Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u54 u54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u54Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    u54Var.H.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
