package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x24 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final a54 c;

    public x24(a54 a54Var, boolean z, byte b) {
        this.a = b;
        this.c = a54Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a54 a54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a54Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    a54Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
