package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zh4 extends AnimatorListenerAdapter {
    public final byte a;
    public final fi4 b;

    public zh4(fi4 fi4Var, byte b) {
        this.a = b;
        this.b = fi4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fi4 fi4Var = this.b;
        switch (b) {
            case 0:
                if (fi4Var.D0 == animator) {
                    fi4Var.D0 = null;
                    return;
                }
                return;
            default:
                fi4Var.W = fi4Var.e0;
                fi4Var.d0 = fi4Var.h0;
                fi4Var.a0 = fi4Var.f0;
                fi4Var.b0 = fi4Var.g0;
                fi4Var.e0 = -1;
                fi4Var.f0 = -1;
                fi4Var.g0 = -1;
                fi4Var.h0 = -1;
                return;
        }
    }
}
