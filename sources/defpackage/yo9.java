package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yo9 extends AnimatorListenerAdapter {
    public final byte a;
    public final zo9 b;

    public yo9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                if (zo9Var.h != null) {
                    zo9Var.h = null;
                    zo9Var.e = 0.0f;
                    zo9Var.g();
                    zo9Var.n.e();
                    bj3 bj3Var = zo9Var.a;
                    if (bj3Var != null) {
                        bj3Var.onPause();
                        zo9Var.a.onFragmentDestroy();
                        zo9Var.removeAllViews();
                        zo9Var.a = null;
                        ep7.e().k(272, new Object[0]);
                    }
                    zo9Var.d(false);
                    return;
                }
                return;
            default:
                if (zo9Var.h != null) {
                    zo9Var.h = null;
                    zo9Var.d(true);
                    return;
                }
                return;
        }
    }
}
