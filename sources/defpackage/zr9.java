package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zr9 extends AnimatorListenerAdapter {
    public final byte a;
    public final as9 b;

    public zr9(as9 as9Var, byte b) {
        this.a = b;
        this.b = as9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        as9 as9Var = this.b;
        switch (b) {
            case 0:
                if (as9Var.h != null) {
                    as9Var.h = null;
                    as9Var.e = 0.0f;
                    as9Var.g();
                    as9Var.n.e();
                    qk3 qk3Var = as9Var.a;
                    if (qk3Var != null) {
                        qk3Var.onPause();
                        as9Var.a.onFragmentDestroy();
                        as9Var.removeAllViews();
                        as9Var.a = null;
                        ds7.e().k(272, new Object[0]);
                    }
                    as9Var.d(false);
                    return;
                }
                return;
            default:
                if (as9Var.h != null) {
                    as9Var.h = null;
                    as9Var.d(true);
                    return;
                }
                return;
        }
    }
}
