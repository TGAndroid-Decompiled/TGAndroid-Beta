package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w34 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final t54 c;

    public w34(t54 t54Var, boolean z, byte b) {
        this.a = b;
        this.c = t54Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t54 t54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    t54Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    t54Var.H.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
