package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x04 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final a34 c;

    public x04(a34 a34Var, boolean z, byte b) {
        this.a = b;
        this.c = a34Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a34 a34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a34Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    a34Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
