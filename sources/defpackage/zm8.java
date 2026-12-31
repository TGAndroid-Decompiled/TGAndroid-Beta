package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final fn8 b;

    public zm8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                fn8Var.V.setTranslationY(0.0f);
                return;
            case 1:
                fn8Var.V.setTranslationY(0.0f);
                return;
            default:
                fn8Var.V.setTranslationY(0.0f);
                fn8Var.u0();
                return;
        }
    }
}
